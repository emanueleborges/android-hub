package com.emanueleborges.androidhub

import android.app.Application
import com.emanueleborges.androidhub.core.ads.AdsInitializer
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class AndroidHubApp : Application() {
    override fun onCreate() {
        super.onCreate()
        AdsInitializer.initialize(this)
    }
}
