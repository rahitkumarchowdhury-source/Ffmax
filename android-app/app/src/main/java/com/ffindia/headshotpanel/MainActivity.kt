package com.ffindia.headshotpanel

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.ffindia.headshotpanel.data.SettingsRepository
import com.ffindia.headshotpanel.ui.FFHeadshotApp
import com.ffindia.headshotpanel.ui.theme.FFHeadshotPanelTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val repository = SettingsRepository(applicationContext)
        setContent {
            FFHeadshotPanelTheme {
                FFHeadshotApp(repository = repository)
            }
        }
    }
}
