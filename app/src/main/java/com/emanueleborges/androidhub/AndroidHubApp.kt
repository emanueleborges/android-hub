package com.emanueleborges.androidhub

import android.app.Application
import com.google.android.gms.ads.MobileAds
import dagger.hilt.android.HiltAndroidApp
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch

@HiltAndroidApp
class AndroidHubApp : Application() {

    private val appScope = CoroutineScope(SupervisorJob() + Dispatchers.Default)

    override fun onCreate() {
        super.onCreate()
        // A inicialização do SDK de anúncios é pesada: fora da main thread para não atrasar a abertura do app.
        appScope.launch { MobileAds.initialize(this@AndroidHubApp) }
    }
}
