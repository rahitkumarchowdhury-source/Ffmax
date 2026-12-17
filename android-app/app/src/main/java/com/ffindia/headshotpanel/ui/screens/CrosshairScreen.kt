package com.ffindia.headshotpanel.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.RestartAlt
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ffindia.headshotpanel.data.CrosshairStyle
import com.ffindia.headshotpanel.data.PanelSettings
import com.ffindia.headshotpanel.ui.components.CrosshairPreviewCanvas
import com.ffindia.headshotpanel.ui.components.NeonPanelCard
import com.ffindia.headshotpanel.ui.components.SensitivitySliderRow
import com.ffindia.headshotpanel.ui.theme.NeonCyan
import com.ffindia.headshotpanel.ui.theme.ObsidianBg
import com.ffindia.headshotpanel.ui.theme.SurfaceBorder
import com.ffindia.headshotpanel.ui.theme.SurfaceElevated
import com.ffindia.headshotpanel.ui.theme.TextPrimary
import com.ffindia.headshotpanel.ui.theme.TextSecondary
import kotlin.math.roundToInt

private val CROSSHAIR_COLORS = listOf(
    0xFF00E5FFL to "Cyan",
    0xFFFF5A1FL to "Ember",
    0xFF00E676L to "Lime",
    0xFFFFC400L to "Gold",
    0xFFFF2E93L to "Magenta",
    0xFFF1F5F9L to "White"
)

@Composable
fun CrosshairScreen(
    settings: PanelSettings,
    onUpdateSettings: (PanelSettings) -> Unit,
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
                    text = "Crosshair Customization",
                    color = TextPrimary,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Design and preview your reticle geometry, color, and opacity for clear head-level alignment.",
                    color = TextSecondary,
                    fontSize = 13.sp
                )
            }
        }

        item {
            CrosshairPreviewCanvas(
                style = settings.crosshairStyle,
                colorHex = settings.crosshairColorHex,
                sizeDp = settings.crosshairSize,
                thicknessDp = settings.crosshairThickness,
                gapDp = settings.crosshairGap,
                opacity = settings.crosshairOpacity
            )
        }

        item {
            NeonPanelCard {
                Text(
                    text = "Reticle Style",
                    color = TextPrimary,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(modifier = Modifier.height(10.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    CrosshairStyle.entries.forEach { style ->
                        val active = settings.crosshairStyle == style
                        Surface(
                            modifier = Modifier
                                .weight(1f)
                                .height(46.dp)
                                .clickable { onUpdateSettings(settings.copy(crosshairStyle = style)) },
                            shape = RoundedCornerShape(10.dp),
                            color = if (active) NeonCyan.copy(alpha = 0.14f) else SurfaceElevated,
                            border = BorderStroke(1.dp, if (active) NeonCyan else SurfaceBorder)
                        ) {
                            Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(horizontal = 4.dp)) {
                                Text(
                                    text = style.label,
                                    color = if (active) NeonCyan else TextSecondary,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    maxLines = 1
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "Reticle Neon Color",
                    color = TextPrimary,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(modifier = Modifier.height(10.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    CROSSHAIR_COLORS.forEach { (hex, label) ->
                        val selected = settings.crosshairColorHex == hex
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .clip(CircleShape)
                                .background(Color(hex))
                                .border(
                                    width = if (selected) 3.dp else 1.dp,
                                    color = if (selected) TextPrimary else SurfaceBorder,
                                    shape = CircleShape
                                )
                                .clickable {
                                    onUpdateSettings(settings.copy(crosshairColorHex = hex))
                                }
                        )
                    }
                }
            }
        }

        item {
            NeonPanelCard {
                SensitivitySliderRow(
                    title = "Crosshair Size",
                    subtitle = "Arm length or ring radius",
                    value = settings.crosshairSize,
                    range = 12..48,
                    unit = "dp",
                    accentColor = Color(settings.crosshairColorHex),
                    onValueChange = { onUpdateSettings(settings.copy(crosshairSize = it)) }
                )
                Spacer(modifier = Modifier.height(12.dp))
                SensitivitySliderRow(
                    title = "Line Thickness",
                    subtitle = "Stroke width for visibility",
                    value = settings.crosshairThickness,
                    range = 1..6,
                    unit = "dp",
                    accentColor = Color(settings.crosshairColorHex),
                    onValueChange = { onUpdateSettings(settings.copy(crosshairThickness = it)) }
                )
                Spacer(modifier = Modifier.height(12.dp))
                SensitivitySliderRow(
                    title = "Center Gap",
                    subtitle = "Inner spacing around head target",
                    value = settings.crosshairGap,
                    range = 2..18,
                    unit = "dp",
                    accentColor = Color(settings.crosshairColorHex),
                    onValueChange = { onUpdateSettings(settings.copy(crosshairGap = it)) }
                )
                Spacer(modifier = Modifier.height(12.dp))
                SensitivitySliderRow(
                    title = "Reticle Opacity",
                    subtitle = "Transparency against bright backgrounds",
                    value = (settings.crosshairOpacity * 100).roundToInt(),
                    range = 30..100,
                    unit = "%",
                    accentColor = Color(settings.crosshairColorHex),
                    onValueChange = { onUpdateSettings(settings.copy(crosshairOpacity = it / 100f)) }
                )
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
                    Text("Save Crosshair", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}
