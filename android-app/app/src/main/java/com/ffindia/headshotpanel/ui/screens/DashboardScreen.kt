package com.ffindia.headshotpanel.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.RestartAlt
import androidx.compose.material.icons.filled.Save
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ffindia.headshotpanel.data.PanelSettings
import com.ffindia.headshotpanel.data.RamPreset
import com.ffindia.headshotpanel.ui.components.NeonPanelCard
import com.ffindia.headshotpanel.ui.components.RamPresetSelector
import com.ffindia.headshotpanel.ui.components.SensitivitySliderRow
import com.ffindia.headshotpanel.ui.theme.NeonCyan
import com.ffindia.headshotpanel.ui.theme.NeonLime
import com.ffindia.headshotpanel.ui.theme.NeonOrange
import com.ffindia.headshotpanel.ui.theme.ObsidianBg
import com.ffindia.headshotpanel.ui.theme.SurfaceBorder
import com.ffindia.headshotpanel.ui.theme.TextPrimary
import com.ffindia.headshotpanel.ui.theme.TextSecondary

@Composable
fun DashboardScreen(
    settings: PanelSettings,
    isWideLayout: Boolean,
    onUpdateSettings: (PanelSettings) -> Unit,
    onSelectPreset: (RamPreset) -> Unit,
    onSaveClick: () -> Unit,
    onResetClick: () -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = "Sensitivity Calibration Panel",
                    color = TextPrimary,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Tune 0–200 optic sensitivity values and RAM-matched touch presets stored locally on your phone.",
                    color = TextSecondary,
                    fontSize = 13.sp
                )
            }
        }

        item {
            NeonPanelCard(accentBorder = NeonCyan.copy(alpha = 0.35f)) {
                Text(
                    text = "Device RAM Presets",
                    color = TextPrimary,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(modifier = Modifier.height(10.dp))
                RamPresetSelector(
                    selectedPreset = settings.selectedPreset,
                    onSelectPreset = onSelectPreset
                )
            }
        }

        item {
            if (isWideLayout) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    NeonPanelCard(modifier = Modifier.weight(1f)) {
                        PrimarySensitivitiesContent(settings, onUpdateSettings)
                    }
                    NeonPanelCard(modifier = Modifier.weight(1f)) {
                        ScopeSensitivitiesContent(settings, onUpdateSettings)
                    }
                }
            } else {
                Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                    NeonPanelCard {
                        PrimarySensitivitiesContent(settings, onUpdateSettings)
                    }
                    NeonPanelCard {
                        ScopeSensitivitiesContent(settings, onUpdateSettings)
                    }
                }
            }
        }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedButton(
                    onClick = onResetClick,
                    modifier = Modifier
                        .weight(1f)
                        .height(50.dp),
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, SurfaceBorder),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = TextPrimary)
                ) {
                    Icon(Icons.Default.RestartAlt, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Reset", fontWeight = FontWeight.SemiBold)
                }

                Button(
                    onClick = onSaveClick,
                    modifier = Modifier
                        .weight(1.4f)
                        .height(50.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = NeonCyan,
                        contentColor = ObsidianBg
                    )
                ) {
                    Icon(Icons.Default.Save, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Save Settings", fontWeight = FontWeight.Bold)
                }
            }
        }

        item {
            NeonPanelCard {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.VerifiedUser,
                        contentDescription = null,
                        tint = NeonLime
                    )
                    Column {
                        Text(
                            text = "Fair-Play Safe Companion",
                            color = TextPrimary,
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 14.sp
                        )
                        Text(
                            text = "Does not modify Free Fire files, inject code, or provide cheats/aimbots. Copy your calibrated numbers into Free Fire Settings → Sensitivity.",
                            color = TextSecondary,
                            fontSize = 12.sp
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun PrimarySensitivitiesContent(
    settings: PanelSettings,
    onUpdateSettings: (PanelSettings) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text(
            text = "Core & Close-Range Optics",
            color = TextPrimary,
            fontSize = 16.sp,
            fontWeight = FontWeight.SemiBold
        )
        SensitivitySliderRow(
            title = "General Sensitivity",
            subtitle = "Camera turn speed & un-scoped drag sweep",
            value = settings.general,
            range = 0..200,
            accentColor = NeonCyan,
            onValueChange = {
                onUpdateSettings(settings.copy(general = it, selectedPreset = RamPreset.CUSTOM))
            }
        )
        SensitivitySliderRow(
            title = "Red Dot Sensitivity",
            subtitle = "Close-mid AR & SMG iron-sight tracking",
            value = settings.redDot,
            range = 0..200,
            accentColor = NeonCyan,
            onValueChange = {
                onUpdateSettings(settings.copy(redDot = it, selectedPreset = RamPreset.CUSTOM))
            }
        )
        SensitivitySliderRow(
            title = "2X Scope Sensitivity",
            subtitle = "Mid-range burst & head-level correction",
            value = settings.scope2x,
            range = 0..200,
            accentColor = NeonLime,
            onValueChange = {
                onUpdateSettings(settings.copy(scope2x = it, selectedPreset = RamPreset.CUSTOM))
            }
        )
    }
}

@Composable
private fun ScopeSensitivitiesContent(
    settings: PanelSettings,
    onUpdateSettings: (PanelSettings) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text(
            text = "Long-Range & Marksman Optics",
            color = TextPrimary,
            fontSize = 16.sp,
            fontWeight = FontWeight.SemiBold
        )
        SensitivitySliderRow(
            title = "4X Scope Sensitivity",
            subtitle = "Long-range AR tap & marksman recoil control",
            value = settings.scope4x,
            range = 0..200,
            accentColor = NeonOrange,
            onValueChange = {
                onUpdateSettings(settings.copy(scope4x = it, selectedPreset = RamPreset.CUSTOM))
            }
        )
        SensitivitySliderRow(
            title = "Sniper Scope Sensitivity",
            subtitle = "AWM / M82B / Kar98K flick precision",
            value = settings.sniperScope,
            range = 0..200,
            accentColor = NeonOrange,
            onValueChange = {
                onUpdateSettings(settings.copy(sniperScope = it, selectedPreset = RamPreset.CUSTOM))
            }
        )
    }
}
