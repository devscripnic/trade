package com.example.trade.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.example.trade.presentation.app.AppContent
import com.example.trade.presentation.app.AppContextProvider
import com.example.trade.presentation.app.vm.AppVm
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    private val appVm: AppVm by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        val splash = installSplashScreen()
        super.onCreate(savedInstanceState)


        enableEdgeToEdge()

        splash.setKeepOnScreenCondition {
            !appVm.state.value.isAppReady
        }

        setContent {
            AppContextProvider(appVm) {
                AppContent()
            }
        }
    }
}