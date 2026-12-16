package com.example.classicguide.ui.components

import android.annotation.SuppressLint
import android.content.Intent
import android.net.Uri
import android.os.Handler
import android.os.Looper
import android.webkit.JavascriptInterface
import android.webkit.WebChromeClient
import android.webkit.WebResourceError
import android.webkit.WebResourceRequest
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView

/**
 * 16:9 비율의 유튜브 임베드 플레이어.
 * embeddable=false이거나 WebView 로드 오류 시 유튜브 앱/브라우저 열기 폴백을 제공합니다.
 */
@SuppressLint("SetJavaScriptEnabled")
@Composable
fun YouTubePlayerView(
    youtubeId: String,
    embeddable: Boolean,
    modifier: Modifier = Modifier,
    onVideoEnded: () -> Unit = {}
) {
    val context = LocalContext.current
    var hasEmbedError by remember(youtubeId) { mutableStateOf(!embeddable) }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .aspectRatio(16f / 9f)
            .background(Color.Black),
        contentAlignment = Alignment.Center
    ) {
        if (hasEmbedError) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "이 영상은 외부 임베드 재생이 제한되어 있습니다.",
                    color = Color.White,
                    style = MaterialTheme.typography.bodyMedium,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(10.dp))
                OutlinedButton(
                    onClick = {
                        val intent = Intent(
                            Intent.ACTION_VIEW,
                            Uri.parse("https://www.youtube.com/watch?v=$youtubeId")
                        )
                        context.startActivity(intent)
                    },
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White)
                ) {
                    Text("유튜브에서 바로 듣기")
                }
            }
        } else {
            AndroidView(
                modifier = Modifier.fillMaxSize(),
                factory = { ctx ->
                    WebView(ctx).apply {
                        settings.javaScriptEnabled = true
                        settings.domStorageEnabled = true
                        settings.mediaPlaybackRequiresUserGesture = false
                        addJavascriptInterface(
                            object {
                                @JavascriptInterface
                                fun onEnded() {
                                    Handler(Looper.getMainLooper()).post {
                                        onVideoEnded()
                                    }
                                }
                            },
                            "AndroidBridge"
                        )
                        webChromeClient = WebChromeClient()
                        webViewClient = object : WebViewClient() {
                            override fun onReceivedError(
                                view: WebView?,
                                request: WebResourceRequest?,
                                error: WebResourceError?
                            ) {
                                if (request?.isForMainFrame == true) {
                                    hasEmbedError = true
                                }
                            }
                        }
                    }
                },
                update = { webView ->
                    val html = """
                        <!DOCTYPE html>
                        <html>
                        <body style="margin:0;padding:0;background:#000;">
                          <div id="player" style="position:fixed;inset:0;width:100%;height:100%;"></div>
                          <script src="https://www.youtube.com/iframe_api"></script>
                          <script>
                            function onYouTubeIframeAPIReady() {
                              new YT.Player('player', {
                                width: '100%',
                                height: '100%',
                                videoId: '$youtubeId',
                                host: 'https://www.youtube-nocookie.com',
                                playerVars: { autoplay: 1, playsinline: 1, rel: 0 },
                                events: {
                                  onStateChange: function(ev) {
                                    if (ev.data === 0 && window.AndroidBridge) {
                                      window.AndroidBridge.onEnded();
                                    }
                                  }
                                }
                              });
                            }
                          </script>
                        </body>
                        </html>
                    """.trimIndent()
                    webView.loadDataWithBaseURL(
                        "https://www.youtube.com",
                        html,
                        "text/html",
                        "utf-8",
                        null
                    )
                }
            )
        }
    }
}
