package com.emanueleborges.androidhub

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.emanueleborges.androidhub.feature.users.UsersScreen
import com.emanueleborges.androidhub.core.designsystem.theme.AndroidHubTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AndroidHubTheme {
                UsersScreen()
            }
        }
    }
}
