package com.example.classicguide.ui.components

import android.annotation.SuppressLint
import android.os.Handler
import android.os.Looper
import android.webkit.CookieManager
import android.webkit.JavascriptInterface
import android.webkit.WebChromeClient
import android.webkit.WebResourceError
import android.webkit.WebResourceRequest
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView

/**
 * 16:9 비율의 유튜브 임베드 플레이어 (앱 내부 전용).
 * Android WebView에서 YouTube Error 152/153을 방지하기 위해
 * 비-YouTube HTTPS Origin/Referer(https://adotoperation.github.io)를 사용합니다.
 */
@SuppressLint("SetJavaScriptEnabled")
@Composable
fun YouTubePlayerView(
    youtubeId: String,
    embeddable: Boolean,
    modifier: Modifier = Modifier,
    onVideoEnded: () -> Unit = {}
) {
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
                    text = "이 영상은 현재 앱 내에서 재생할 수 없습니다.\n다른 곡을 선택해 주세요.",
                    color = Color.White,
                    style = MaterialTheme.typography.bodyMedium,
                    textAlign = TextAlign.Center
                )
            }
        } else {
            AndroidView(
                modifier = Modifier.fillMaxSize(),
                factory = { ctx ->
                    WebView(ctx).apply {
                        settings.javaScriptEnabled = true
                        settings.domStorageEnabled = true
                        settings.mediaPlaybackRequiresUserGesture = false
                        settings.mixedContentMode = WebSettings.MIXED_CONTENT_ALWAYS_ALLOW
                        CookieManager.getInstance().setAcceptCookie(true)
                        CookieManager.getInstance().setAcceptThirdPartyCookies(this, true)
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
                            override fun shouldOverrideUrlLoading(
                                view: WebView?,
                                request: WebResourceRequest?
                            ): Boolean {
                                // 외부 유튜브 앱/브라우저로 나가지 않고 앱 내부에서만 재생 유지
                                return true
                            }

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
                    if (webView.tag == youtubeId) return@AndroidView
                    webView.tag = youtubeId
                    val appOrigin = "https://adotoperation.github.io"
                    val html = """
                        <!DOCTYPE html>
                        <html>
                        <head>
                          <meta name="viewport" content="width=device-width, initial-scale=1.0, maximum-scale=1.0, user-scalable=no">
                          <meta name="referrer" content="strict-origin-when-cross-origin">
                        </head>
                        <body style="margin:0;padding:0;background:#000;overflow:hidden;">
                          <div id="player" style="position:fixed;inset:0;width:100%;height:100%;"></div>
                          <script src="https://www.youtube.com/iframe_api"></script>
                          <script>
                            function onYouTubeIframeAPIReady() {
                              new YT.Player('player', {
                                width: '100%',
                                height: '100%',
                                videoId: '$youtubeId',
                                playerVars: {
                                  autoplay: 1,
                                  playsinline: 1,
                                  rel: 0,
                                  enablejsapi: 1,
                                  origin: '$appOrigin'
                                },
                                events: {
                                  onReady: function(ev) {
                                    ev.target.playVideo();
                                  },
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
                        appOrigin,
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
