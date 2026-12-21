package com.example.classicguide.ui.components

import android.app.Activity
import android.content.Context
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.FullScreenContentCallback
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.interstitial.InterstitialAd
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback

/**
 * 작곡가 상세 진입 시 빈도 제한(기본 3회당 1회)을 두고 전면 광고를 노출하는 헬퍼.
 * TODO: 출시 전 실제 AdMob 전면 광고 단위 ID로 교체하세요.
 */
object InterstitialAdHelper {
    private const val TEST_INTERSTITIAL_AD_UNIT_ID = "ca-app-pub-3940256099942544/1033173712"
    private var interstitialAd: InterstitialAd? = null
    private var isLoading = false
    private var detailVisitCount = 0

    fun preload(context: Context, adUnitId: String = TEST_INTERSTITIAL_AD_UNIT_ID) {
        if (interstitialAd != null || isLoading) return
        isLoading = true
        InterstitialAd.load(
            context,
            adUnitId,
            AdRequest.Builder().build(),
            object : InterstitialAdLoadCallback() {
                override fun onAdLoaded(ad: InterstitialAd) {
                    interstitialAd = ad
                    isLoading = false
                }

                override fun onAdFailedToLoad(error: LoadAdError) {
                    interstitialAd = null
                    isLoading = false
                }
            }
        )
    }

    fun onDetailNavigation(activity: Activity, frequency: Int = 3) {
        detailVisitCount += 1
        if (detailVisitCount % frequency != 0) {
            preload(activity)
            return
        }
        val ad = interstitialAd
        if (ad != null) {
            ad.fullScreenContentCallback = object : FullScreenContentCallback() {
                override fun onAdDismissedFullScreenContent() {
                    interstitialAd = null
                    preload(activity)
                }
            }
            ad.show(activity)
        } else {
            preload(activity)
        }
    }
}
