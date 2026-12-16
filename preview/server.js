const http = require("http");
const fs = require("fs");
const path = require("path");

const PORT = 4173;
const INDEX_PATH = path.join(__dirname, "index.html");
const ICON_PATH = path.join(__dirname, "icon.svg");
const COMPOSERS_JSON_PATH = path.join(__dirname, "composers.json");
const PORTRAITS_DIR = path.join(__dirname, "portraits");

const server = http.createServer((req, res) => {
  const urlPath = (req.url || "/").split("?")[0];

  if (urlPath === "/icon.svg") {
    fs.readFile(ICON_PATH, "utf8", (err, data) => {
      if (err) {
        res.writeHead(404);
        res.end("Icon not found");
        return;
      }
      res.writeHead(200, { "Content-Type": "image/svg+xml; charset=utf-8" });
      res.end(data);
    });
    return;
  }

  if (urlPath === "/composers.json") {
    fs.readFile(COMPOSERS_JSON_PATH, "utf8", (err, data) => {
      if (err) {
        res.writeHead(500, { "Content-Type": "text/plain; charset=utf-8" });
        res.end("Failed to load composers.json");
        return;
      }
      res.writeHead(200, { "Content-Type": "application/json; charset=utf-8" });
      res.end(data);
    });
    return;
  }

  if (urlPath === "/" || urlPath === "/index.html") {
    fs.readFile(INDEX_PATH, "utf8", (err, data) => {
      if (err) {
        res.writeHead(500, { "Content-Type": "text/plain; charset=utf-8" });
        res.end("Failed to load preview");
        return;
      }
      res.writeHead(200, { "Content-Type": "text/html; charset=utf-8" });
      res.end(data);
    });
    return;
  }

  if (urlPath.startsWith("/portraits/")) {
    const baseName = path.basename(urlPath).replace(/\.(jpg|jpeg|png|svg)$/i, "");
    const jpgPath = path.join(PORTRAITS_DIR, `${baseName}.jpg`);
    const svgPath = path.join(PORTRAITS_DIR, `${baseName}.svg`);

    if (fs.existsSync(jpgPath)) {
      fs.readFile(jpgPath, (err, data) => {
        if (err) {
          res.writeHead(500);
          res.end("Error reading portrait");
          return;
        }
        res.writeHead(200, { "Content-Type": "image/jpeg" });
        res.end(data);
      });
      return;
    }

    if (fs.existsSync(svgPath)) {
      fs.readFile(svgPath, "utf8", (err, data) => {
        if (err) {
          res.writeHead(500);
          res.end("Error reading portrait");
          return;
        }
        res.writeHead(200, { "Content-Type": "image/svg+xml; charset=utf-8" });
        res.end(data);
      });
      return;
    }

    res.writeHead(404);
    res.end("Portrait not found");
    return;
  }

  res.writeHead(404);
  res.end("Not found");
});

server.listen(PORT, "127.0.0.1", () => {
  console.log(`ClassicMusicGuide preview running at http://127.0.0.1:${PORT}`);
});
