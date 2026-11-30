package com.emanueleborges.androidhub.core.ads

import android.content.Context
import com.google.android.gms.ads.MobileAds
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch

object AdsInitializer {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)

    /** A inicialização do SDK é pesada: roda fora da main thread para não atrasar a abertura do app. */
    fun initialize(context: Context) {
        val appContext = context.applicationContext
        scope.launch { MobileAds.initialize(appContext) }
    }
}
