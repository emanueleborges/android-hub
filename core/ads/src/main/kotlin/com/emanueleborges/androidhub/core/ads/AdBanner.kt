package com.emanueleborges.androidhub.core.ads

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import com.emanueleborges.androidhub.core.ads.BuildConfig
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdSize
import com.google.android.gms.ads.AdView

/**
 * Banner adaptativo do AdMob embutido em Compose via [AndroidView].
 * O AdView é criado uma vez por composição e destruído quando sai da tela (evita vazamento).
 */
@Composable
fun AdBanner(
    modifier: Modifier = Modifier,
    adUnitId: String = BuildConfig.ADMOB_BANNER_ID,
) {
    // No Preview do Android Studio o SDK de anúncios não roda: mostra um placeholder.
    if (LocalInspectionMode.current) {
        Box(modifier.fillMaxWidth().height(50.dp), contentAlignment = Alignment.Center) {
            Text("Ad banner", style = MaterialTheme.typography.labelSmall)
        }
        return
    }

    // Mede a largura realmente disponível (não a da tela), para o banner adaptativo caber no layout.
    BoxWithConstraints(modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
        val context = LocalContext.current
        val widthDp = maxWidth.value.toInt()

        val adSize = remember(widthDp) {
            AdSize.getCurrentOrientationAnchoredAdaptiveBannerAdSize(context, widthDp)
        }
        val adView = remember(adUnitId, adSize) {
            AdView(context).apply {
                setAdSize(adSize)
                this.adUnitId = adUnitId
                loadAd(AdRequest.Builder().build())
            }
        }

        DisposableEffect(adView) {
            onDispose { adView.destroy() }
        }

        // Reserva a altura do banner antes de o anúncio chegar: evita o layout "pular".
        AndroidView(factory = { adView }, modifier = Modifier.height(adSize.height.dp))
    }
}
