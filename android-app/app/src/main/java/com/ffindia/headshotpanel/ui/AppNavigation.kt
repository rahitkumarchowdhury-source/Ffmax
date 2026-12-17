package com.ffindia.headshotpanel.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CenterFocusStrong
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.ffindia.headshotpanel.data.PanelSettings
import com.ffindia.headshotpanel.data.RamPreset
import com.ffindia.headshotpanel.data.SettingsRepository
import com.ffindia.headshotpanel.ui.screens.CrosshairScreen
import com.ffindia.headshotpanel.ui.screens.DashboardScreen
import com.ffindia.headshotpanel.ui.screens.TrainingScreen
import com.ffindia.headshotpanel.ui.theme.NeonCyan
import com.ffindia.headshotpanel.ui.theme.ObsidianBg
import com.ffindia.headshotpanel.ui.theme.SurfaceDark
import com.ffindia.headshotpanel.ui.theme.SurfaceElevated
import com.ffindia.headshotpanel.ui.theme.TextPrimary
import com.ffindia.headshotpanel.ui.theme.TextSecondary
import kotlinx.coroutines.launch

enum class PanelTab(val label: String, val icon: ImageVector) {
    SENSITIVITY("Sensitivity", Icons.Default.Tune),
    TRAINING("Drag & Aim", Icons.Default.FitnessCenter),
    CROSSHAIR("Crosshair", Icons.Default.CenterFocusStrong)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FFHeadshotApp(repository: SettingsRepository) {
    val savedSettings by repository.settingsFlow.collectAsStateWithLifecycle(initialValue = PanelSettings())
    var draftSettings by remember { mutableStateOf(PanelSettings()) }
    var activeTab by remember { mutableStateOf(PanelTab.SENSITIVITY) }

    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    LaunchedEffect(savedSettings) {
        draftSettings = savedSettings
    }

    val saveCurrent: (String) -> Unit = { message ->
        scope.launch {
            repository.saveSettings(draftSettings)
            snackbarHostState.showSnackbar(message)
        }
    }

    val resetAll: () -> Unit = {
        scope.launch {
            val defaults = repository.resetToDefaults()
            draftSettings = defaults
            snackbarHostState.showSnackbar("Settings reset to 6GB RAM defaults")
        }
    }

    val applyRamPreset: (RamPreset) -> Unit = { preset ->
        draftSettings = draftSettings.copy(
            selectedPreset = preset,
            general = preset.general,
            redDot = preset.redDot,
            scope2x = preset.scope2x,
            scope4x = preset.scope4x,
            sniperScope = preset.sniperScope,
            dragSpeed = preset.dragSpeed,
            fireButtonSize = preset.fireButtonSize
        )
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val isWide = maxWidth >= 600.dp

        Scaffold(
            containerColor = ObsidianBg,
            snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
            topBar = {
                TopAppBar(
                    title = {
                        Text(
                            text = "FF India Headshot Assistant",
                            color = TextPrimary,
                            fontWeight = FontWeight.Bold
                        )
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = SurfaceDark
                    )
                )
            },
            bottomBar = {
                if (!isWide) {
                    NavigationBar(containerColor = SurfaceDark) {
                        PanelTab.entries.forEach { tab ->
                            NavigationBarItem(
                                selected = activeTab == tab,
                                onClick = { activeTab = tab },
                                icon = { Icon(tab.icon, contentDescription = tab.label) },
                                label = { Text(tab.label) },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = NeonCyan,
                                    selectedTextColor = NeonCyan,
                                    indicatorColor = SurfaceElevated,
                                    unselectedIconColor = TextSecondary,
                                    unselectedTextColor = TextSecondary
                                )
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (isWide) {
                    NavigationRail(containerColor = SurfaceDark) {
                        PanelTab.entries.forEach { tab ->
                            NavigationRailItem(
                                selected = activeTab == tab,
                                onClick = { activeTab = tab },
                                icon = { Icon(tab.icon, contentDescription = tab.label) },
                                label = { Text(tab.label) },
                                colors = NavigationRailItemDefaults.colors(
                                    selectedIconColor = NeonCyan,
                                    selectedTextColor = NeonCyan,
                                    indicatorColor = SurfaceElevated,
                                    unselectedIconColor = TextSecondary,
                                    unselectedTextColor = TextSecondary
                                )
                            )
                        }
                    }
                }

                Box(modifier = Modifier.weight(1f)) {
                    when (activeTab) {
                        PanelTab.SENSITIVITY -> DashboardScreen(
                            settings = draftSettings,
                            isWideLayout = isWide,
                            onUpdateSettings = { draftSettings = it },
                            onSelectPreset = applyRamPreset,
                            onSaveClick = { saveCurrent("Sensitivity & preset saved locally") },
                            onResetClick = resetAll
                        )

                        PanelTab.TRAINING -> TrainingScreen(
                            settings = draftSettings,
                            onUpdateSettings = { draftSettings = it },
                            onSaveClick = { saveCurrent("Drag training settings saved locally") }
                        )

                        PanelTab.CROSSHAIR -> CrosshairScreen(
                            settings = draftSettings,
                            onUpdateSettings = { draftSettings = it },
                            onSaveClick = { saveCurrent("Crosshair profile saved locally") },
                            onResetClick = resetAll
                        )
                    }
                }
            }
        }
    }
}
