package com.ffindia.headshotpanel.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.RadioButtonUnchecked
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ffindia.headshotpanel.data.DragZoneMode
import com.ffindia.headshotpanel.data.PanelSettings
import com.ffindia.headshotpanel.ui.components.DragPracticePad
import com.ffindia.headshotpanel.ui.components.NeonPanelCard
import com.ffindia.headshotpanel.ui.components.SensitivitySliderRow
import com.ffindia.headshotpanel.ui.theme.NeonCyan
import com.ffindia.headshotpanel.ui.theme.NeonLime
import com.ffindia.headshotpanel.ui.theme.NeonOrange
import com.ffindia.headshotpanel.ui.theme.ObsidianBg
import com.ffindia.headshotpanel.ui.theme.SurfaceBorder
import com.ffindia.headshotpanel.ui.theme.SurfaceElevated
import com.ffindia.headshotpanel.ui.theme.TextMuted
import com.ffindia.headshotpanel.ui.theme.TextPrimary
import com.ffindia.headshotpanel.ui.theme.TextSecondary

private data class PracticeTip(
    val id: String,
    val title: String,
    val detail: String
)

private val HEADSHOT_TIPS = listOf(
    PracticeTip(
        id = "tip_white_aim",
        title = "Keep Default Aim Slightly Below Chin",
        detail = "Start with a white crosshair at upper-chest height before firing so your upward drag lands squarely on the head hitbox."
    ),
    PracticeTip(
        id = "tip_j_drag",
        title = "Use J-Shape Drag for Close Shotgun Fights",
        detail = "For M1887 and M1014 within 8 meters, pull the fire button slightly down-right then whip straight up."
    ),
    PracticeTip(
        id = "tip_no_spray",
        title = "Fire 3–5 Round Bursts Instead of Full Spray",
        detail = "Stopping after 4 bullets resets recoil bloom and keeps your crosshair from drifting above the enemy."
    ),
    PracticeTip(
        id = "tip_stand_still",
        title = "Brief Micro-Stop Before One-Tap Shots",
        detail = "Release movement joystick for 80ms while dragging with Desert Eagle or Woodpecker for maximum first-shot accuracy."
    )
)

@Composable
fun TrainingScreen(
    settings: PanelSettings,
    onUpdateSettings: (PanelSettings) -> Unit,
    onSaveClick: () -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = "Headshot Drag Training & Aim Guide",
                    color = TextPrimary,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Calibrate your drag speed, fire button size, and practice upward swipe timing.",
                    color = TextSecondary,
                    fontSize = 13.sp
                )
            }
        }

        item {
            NeonPanelCard(accentBorder = NeonOrange.copy(alpha = 0.35f)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Interactive Drag Practice Pad",
                        color = TextPrimary,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        text = "Hits: ${settings.practiceHits}",
                        color = NeonLime,
                        fontFamily = FontFamily.Monospace,
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp
                    )
                }
                Spacer(modifier = Modifier.height(10.dp))
                DragPracticePad(
                    dragSpeedSetting = settings.dragSpeed,
                    fireButtonSizePercent = settings.fireButtonSize,
                    targetAngleDeg = settings.dragAngle,
                    onHeadshotHit = {
                        onUpdateSettings(settings.copy(practiceHits = settings.practiceHits + 1))
                    }
                )
            }
        }

        item {
            NeonPanelCard {
                Text(
                    text = "Headshot Drag Training Settings",
                    color = TextPrimary,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    DragZoneMode.entries.forEach { mode ->
                        val active = settings.dragZoneMode == mode
                        Surface(
                            modifier = Modifier
                                .weight(1f)
                                .height(44.dp)
                                .clickable { onUpdateSettings(settings.copy(dragZoneMode = mode)) },
                            shape = RoundedCornerShape(10.dp),
                            color = if (active) NeonOrange.copy(alpha = 0.16f) else SurfaceElevated,
                            border = BorderStroke(1.dp, if (active) NeonOrange else SurfaceBorder)
                        ) {
                            Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(horizontal = 4.dp)) {
                                Text(
                                    text = mode.label,
                                    color = if (active) NeonOrange else TextSecondary,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    maxLines = 1
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = settings.dragZoneMode.tip,
                    color = TextSecondary,
                    fontSize = 12.sp
                )
                Spacer(modifier = Modifier.height(16.dp))

                SensitivitySliderRow(
                    title = "Drag Speed Target",
                    subtitle = "Swipe velocity for close-to-mid range drags",
                    value = settings.dragSpeed,
                    range = 10..100,
                    unit = "%",
                    accentColor = NeonOrange,
                    onValueChange = { onUpdateSettings(settings.copy(dragSpeed = it)) }
                )
                Spacer(modifier = Modifier.height(12.dp))
                SensitivitySliderRow(
                    title = "Fire Button Size",
                    subtitle = "Recommended HUD fire button scale",
                    value = settings.fireButtonSize,
                    range = 30..80,
                    unit = "%",
                    accentColor = NeonCyan,
                    onValueChange = { onUpdateSettings(settings.copy(fireButtonSize = it)) }
                )
                Spacer(modifier = Modifier.height(12.dp))
                SensitivitySliderRow(
                    title = "Drag Angle Window",
                    subtitle = "Vertical pull angle discipline",
                    value = settings.dragAngle,
                    range = 15..75,
                    unit = "°",
                    accentColor = NeonLime,
                    onValueChange = { onUpdateSettings(settings.copy(dragAngle = it)) }
                )
                Spacer(modifier = Modifier.height(12.dp))
                SensitivitySliderRow(
                    title = "Pull Timing Window",
                    subtitle = "Target duration from press to release",
                    value = settings.pullTimingMs,
                    range = 80..250,
                    unit = "ms",
                    accentColor = NeonCyan,
                    onValueChange = { onUpdateSettings(settings.copy(pullTimingMs = it)) }
                )

                Spacer(modifier = Modifier.height(16.dp))
                Button(
                    onClick = onSaveClick,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = NeonCyan,
                        contentColor = ObsidianBg
                    )
                ) {
                    Icon(Icons.Default.Save, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Save Drag Settings", fontWeight = FontWeight.Bold)
                }
            }
        }

        item {
            NeonPanelCard {
                Text(
                    text = "Aim Practice Guide by Weapon Class",
                    color = TextPrimary,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(modifier = Modifier.height(10.dp))

                AimGuideRow("SMG (MP40 / UMP)", "Upper-chest lock · Fast straight drag", "0–18m")
                HorizontalDivider(color = SurfaceBorder, modifier = Modifier.padding(vertical = 8.dp))
                AimGuideRow("Shotgun (M1887 / M1014)", "J-curve flick · Release on apex", "0–10m")
                HorizontalDivider(color = SurfaceBorder, modifier = Modifier.padding(vertical = 8.dp))
                AimGuideRow("Marksman (Woodpecker / AC80)", "Micro-stop · Single-tap neck pull", "20–55m")
                HorizontalDivider(color = SurfaceBorder, modifier = Modifier.padding(vertical = 8.dp))
                AimGuideRow("Sniper (AWM / M82B)", "Pre-aim crouch · Quick-switch reset", "45m+")
            }
        }

        item {
            NeonPanelCard {
                Text(
                    text = "Headshot Training Checklist & Tips",
                    color = TextPrimary,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(modifier = Modifier.height(10.dp))

                HEADSHOT_TIPS.forEachIndexed { index, tip ->
                    val checked = settings.completedTips.contains(tip.id)
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                val updated = if (checked) {
                                    settings.completedTips - tip.id
                                } else {
                                    settings.completedTips + tip.id
                                }
                                onUpdateSettings(settings.copy(completedTips = updated))
                            }
                            .padding(vertical = 8.dp),
                        verticalAlignment = Alignment.Top,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Icon(
                            imageVector = if (checked) Icons.Default.CheckCircle else Icons.Default.RadioButtonUnchecked,
                            contentDescription = null,
                            tint = if (checked) NeonLime else TextMuted
                        )
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = tip.title,
                                color = if (checked) NeonLime else TextPrimary,
                                fontWeight = FontWeight.SemiBold,
                                fontSize = 14.sp
                            )
                            Text(
                                text = tip.detail,
                                color = TextSecondary,
                                fontSize = 12.sp
                            )
                        }
                    }
                    if (index < HEADSHOT_TIPS.lastIndex) {
                        HorizontalDivider(color = SurfaceBorder.copy(alpha = 0.6f))
                    }
                }
            }
        }
    }
}

@Composable
private fun AimGuideRow(weapon: String, technique: String, range: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(text = weapon, color = TextPrimary, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
            Text(text = technique, color = TextSecondary, fontSize = 12.sp)
        }
        Text(
            text = range,
            color = NeonCyan,
            fontFamily = FontFamily.Monospace,
            fontWeight = FontWeight.Bold,
            fontSize = 12.sp
        )
    }
}
