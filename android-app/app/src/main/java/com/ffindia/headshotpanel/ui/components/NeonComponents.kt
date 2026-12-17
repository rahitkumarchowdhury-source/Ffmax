package com.ffindia.headshotpanel.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ffindia.headshotpanel.data.CrosshairStyle
import com.ffindia.headshotpanel.data.RamPreset
import com.ffindia.headshotpanel.ui.theme.NeonCyan
import com.ffindia.headshotpanel.ui.theme.NeonLime
import com.ffindia.headshotpanel.ui.theme.NeonOrange
import com.ffindia.headshotpanel.ui.theme.ObsidianBg
import com.ffindia.headshotpanel.ui.theme.SurfaceBorder
import com.ffindia.headshotpanel.ui.theme.SurfaceDark
import com.ffindia.headshotpanel.ui.theme.SurfaceElevated
import com.ffindia.headshotpanel.ui.theme.TextMuted
import com.ffindia.headshotpanel.ui.theme.TextPrimary
import com.ffindia.headshotpanel.ui.theme.TextSecondary
import kotlin.math.abs
import kotlin.math.atan2
import kotlin.math.roundToInt

@Composable
fun NeonPanelCard(
    modifier: Modifier = Modifier,
    accentBorder: Color = SurfaceBorder,
    content: @Composable ColumnScope.() -> Unit
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        color = SurfaceDark,
        border = BorderStroke(1.dp, accentBorder)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            content = content
        )
    }
}

@Composable
fun SensitivitySliderRow(
    title: String,
    subtitle: String,
    value: Int,
    range: IntRange = 0..200,
    unit: String = "",
    accentColor: Color = NeonCyan,
    onValueChange: (Int) -> Unit
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    color = TextPrimary,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 15.sp
                )
                Text(
                    text = subtitle,
                    color = TextSecondary,
                    fontSize = 12.sp
                )
            }
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                text = if (unit.isEmpty()) "$value / ${range.last}" else "$value$unit",
                color = accentColor,
                fontFamily = FontFamily.Monospace,
                fontWeight = FontWeight.Bold,
                fontSize = 15.sp
            )
        }

        Spacer(modifier = Modifier.height(6.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = { if (value > range.first) onValueChange(value - 1) },
                modifier = Modifier
                    .size(40.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(SurfaceElevated)
            ) {
                Icon(
                    imageVector = Icons.Default.Remove,
                    contentDescription = "Decrease $title",
                    tint = TextPrimary,
                    modifier = Modifier.size(18.dp)
                )
            }

            Slider(
                value = value.toFloat(),
                onValueChange = { onValueChange(it.roundToInt().coerceIn(range.first, range.last)) },
                valueRange = range.first.toFloat()..range.last.toFloat(),
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 8.dp),
                colors = SliderDefaults.colors(
                    thumbColor = accentColor,
                    activeTrackColor = accentColor,
                    inactiveTrackColor = SurfaceElevated
                )
            )

            IconButton(
                onClick = { if (value < range.last) onValueChange(value + 1) },
                modifier = Modifier
                    .size(40.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(SurfaceElevated)
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Increase $title",
                    tint = TextPrimary,
                    modifier = Modifier.size(18.dp)
                )
            }
        }
    }
}

@Composable
fun RamPresetSelector(
    selectedPreset: RamPreset,
    onSelectPreset: (RamPreset) -> Unit
) {
    val presets = listOf(RamPreset.RAM_4GB, RamPreset.RAM_6GB, RamPreset.RAM_8GB)
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            presets.forEach { preset ->
                val isSelected = selectedPreset == preset
                Surface(
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .clickable { onSelectPreset(preset) },
                    shape = RoundedCornerShape(12.dp),
                    color = if (isSelected) NeonCyan.copy(alpha = 0.14f) else SurfaceElevated,
                    border = BorderStroke(
                        width = if (isSelected) 1.5.dp else 1.dp,
                        color = if (isSelected) NeonCyan else SurfaceBorder
                    )
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            text = preset.label,
                            color = if (isSelected) NeonCyan else TextSecondary,
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp
                        )
                    }
                }
            }
        }
        Text(
            text = selectedPreset.description,
            color = TextSecondary,
            fontSize = 12.sp
        )
    }
}

@Composable
fun CrosshairPreviewCanvas(
    style: CrosshairStyle,
    colorHex: Long,
    sizeDp: Int,
    thicknessDp: Int,
    gapDp: Int,
    opacity: Float,
    modifier: Modifier = Modifier
) {
    val tint = Color(colorHex).copy(alpha = opacity.coerceIn(0.25f, 1f))

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(210.dp)
            .clip(RoundedCornerShape(14.dp))
            .background(ObsidianBg)
            .border(1.dp, SurfaceBorder, RoundedCornerShape(14.dp))
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val gridStep = 28.dp.toPx()
            var x = gridStep
            while (x < size.width) {
                drawLine(
                    color = SurfaceBorder.copy(alpha = 0.45f),
                    start = Offset(x, 0f),
                    end = Offset(x, size.height),
                    strokeWidth = 1f
                )
                x += gridStep
            }
            var y = gridStep
            while (y < size.height) {
                drawLine(
                    color = SurfaceBorder.copy(alpha = 0.45f),
                    start = Offset(0f, y),
                    end = Offset(size.width, y),
                    strokeWidth = 1f
                )
                y += gridStep
            }

            val cx = size.width / 2f
            val cy = size.height / 2f

            // Subtle target silhouette ring for training contrast
            drawCircle(
                color = TextMuted.copy(alpha = 0.25f),
                radius = 44.dp.toPx(),
                center = Offset(cx, cy),
                style = Stroke(width = 1.5.dp.toPx())
            )

            val arm = sizeDp.dp.toPx()
            val stroke = thicknessDp.dp.toPx()
            val gap = gapDp.dp.toPx()

            when (style) {
                CrosshairStyle.CLASSIC_PLUS -> {
                    drawLine(tint, Offset(cx - gap - arm, cy), Offset(cx - gap, cy), stroke, StrokeCap.Round)
                    drawLine(tint, Offset(cx + gap, cy), Offset(cx + gap + arm, cy), stroke, StrokeCap.Round)
                    drawLine(tint, Offset(cx, cy - gap - arm), Offset(cx, cy - gap), stroke, StrokeCap.Round)
                    drawLine(tint, Offset(cx, cy + gap), Offset(cx, cy + gap + arm), stroke, StrokeCap.Round)
                    drawCircle(tint, radius = (stroke * 0.65f).coerceAtLeast(2f), center = Offset(cx, cy))
                }

                CrosshairStyle.TACTICAL_DOT -> {
                    drawCircle(tint.copy(alpha = opacity * 0.35f), radius = (arm * 0.6f), center = Offset(cx, cy), style = Stroke(stroke))
                    drawCircle(tint, radius = (stroke * 1.4f).coerceAtLeast(4f), center = Offset(cx, cy))
                }

                CrosshairStyle.CIRCLE_RETICLE -> {
                    drawCircle(tint, radius = arm * 0.85f, center = Offset(cx, cy), style = Stroke(stroke))
                    drawCircle(tint, radius = stroke, center = Offset(cx, cy))
                    drawLine(tint, Offset(cx - arm - gap * 0.5f, cy), Offset(cx - arm * 0.6f, cy), stroke, StrokeCap.Round)
                    drawLine(tint, Offset(cx + arm * 0.6f, cy), Offset(cx + arm + gap * 0.5f, cy), stroke, StrokeCap.Round)
                }

                CrosshairStyle.DIAMOND -> {
                    val r = arm * 0.85f + gap * 0.4f
                    val path = Path().apply {
                        moveTo(cx, cy - r)
                        lineTo(cx + r, cy)
                        lineTo(cx, cy + r)
                        lineTo(cx - r, cy)
                        close()
                    }
                    drawPath(path, tint, style = Stroke(width = stroke))
                    drawCircle(tint, radius = (stroke * 1.1f).coerceAtLeast(3f), center = Offset(cx, cy))
                }
            }
        }
    }
}

@Composable
fun DragPracticePad(
    dragSpeedSetting: Int,
    fireButtonSizePercent: Int,
    targetAngleDeg: Int,
    onHeadshotHit: () -> Unit,
    modifier: Modifier = Modifier
) {
    val trailPoints = remember { mutableStateListOf<Offset>() }
    var feedbackText by remember { mutableStateOf("Swipe upward from the Fire Button to the Head Zone") }
    var feedbackColor by remember { mutableStateOf(TextSecondary) }
    var startTimeMs by remember { mutableStateOf(0L) }

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(250.dp)
                .clip(RoundedCornerShape(14.dp))
                .background(ObsidianBg)
                .border(1.dp, SurfaceBorder, RoundedCornerShape(14.dp))
                .pointerInput(dragSpeedSetting, targetAngleDeg) {
                    detectDragGestures(
                        onDragStart = { offset ->
                            trailPoints.clear()
                            trailPoints.add(offset)
                            startTimeMs = System.currentTimeMillis()
                            feedbackText = "Dragging..."
                            feedbackColor = NeonCyan
                        },
                        onDrag = { change, _ ->
                            change.consume()
                            trailPoints.add(change.position)
                        },
                        onDragEnd = {
                            if (trailPoints.size >= 2) {
                                val first = trailPoints.first()
                                val last = trailPoints.last()
                                val dy = first.y - last.y // Positive when dragging up
                                val dx = abs(last.x - first.x)
                                val elapsed = (System.currentTimeMillis() - startTimeMs).coerceAtLeast(1L)
                                val angle = Math.toDegrees(atan2(dy.toDouble(), dx.toDouble())).toFloat()

                                when {
                                    dy < 80f -> {
                                        feedbackText = "Drag too short — pull higher toward the upper target."
                                        feedbackColor = NeonOrange
                                    }
                                    angle < (targetAngleDeg - 22) -> {
                                        feedbackText = "Too sideways (${angle.roundToInt()}°). Keep swipe closer to vertical."
                                        feedbackColor = NeonOrange
                                    }
                                    elapsed > 420L -> {
                                        feedbackText = "Swipe faster (${elapsed}ms). Aim for snappy 110–220ms drags."
                                        feedbackColor = NeonOrange
                                    }
                                    else -> {
                                        feedbackText = "Clean Headshot Drag! (${elapsed}ms · ${angle.roundToInt()}°)"
                                        feedbackColor = NeonLime
                                        onHeadshotHit()
                                    }
                                }
                            }
                        }
                    )
                }
        ) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val cx = size.width / 2f
                val headCenter = Offset(cx, size.height * 0.22f)
                val bodyCenter = Offset(cx, size.height * 0.50f)
                val fireCenter = Offset(cx, size.height * 0.80f)

                // Head target zone
                drawCircle(
                    color = NeonOrange.copy(alpha = 0.16f),
                    radius = 28.dp.toPx(),
                    center = headCenter
                )
                drawCircle(
                    color = NeonOrange,
                    radius = 28.dp.toPx(),
                    center = headCenter,
                    style = Stroke(width = 2.dp.toPx())
                )

                // Upper chest reference marker
                drawCircle(
                    color = TextMuted.copy(alpha = 0.35f),
                    radius = 14.dp.toPx(),
                    center = bodyCenter,
                    style = Stroke(width = 1.5.dp.toPx())
                )

                // Guide line
                drawLine(
                    color = NeonCyan.copy(alpha = 0.20f),
                    start = fireCenter,
                    end = headCenter,
                    strokeWidth = 2.dp.toPx()
                )

                // Fire button simulated circle scaled by fireButtonSizePercent
                val fireRadius = (fireButtonSizePercent * 0.48f).dp.toPx()
                drawCircle(
                    color = NeonCyan.copy(alpha = 0.18f),
                    radius = fireRadius,
                    center = fireCenter
                )
                drawCircle(
                    color = NeonCyan,
                    radius = fireRadius,
                    center = fireCenter,
                    style = Stroke(width = 2.dp.toPx())
                )

                // Player swipe trail
                for (i in 1 until trailPoints.size) {
                    drawLine(
                        color = NeonLime,
                        start = trailPoints[i - 1],
                        end = trailPoints[i],
                        strokeWidth = 4.dp.toPx(),
                        cap = StrokeCap.Round
                    )
                }
            }

            Text(
                text = "HEAD ZONE",
                color = NeonOrange,
                fontSize = 11.sp,
                fontFamily = FontFamily.Monospace,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .padding(top = 10.dp)
            )
            Text(
                text = "FIRE (${fireButtonSizePercent}%)",
                color = NeonCyan,
                fontSize = 11.sp,
                fontFamily = FontFamily.Monospace,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 10.dp)
            )
        }

        Text(
            text = feedbackText,
            color = feedbackColor,
            fontSize = 13.sp,
            fontWeight = FontWeight.Medium
        )
    }
}
