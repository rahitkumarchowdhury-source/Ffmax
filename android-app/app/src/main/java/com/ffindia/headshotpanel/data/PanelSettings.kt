package com.ffindia.headshotpanel.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "ff_headshot_panel_prefs")

enum class RamPreset(
    val label: String,
    val description: String,
    val general: Int,
    val redDot: Int,
    val scope2x: Int,
    val scope4x: Int,
    val sniperScope: Int,
    val dragSpeed: Int,
    val fireButtonSize: Int
) {
    RAM_4GB(
        label = "4GB RAM",
        description = "Higher base sensitivity to compensate for 60Hz touch sampling & frame drops.",
        general = 188,
        redDot = 176,
        scope2x = 164,
        scope4x = 148,
        sniperScope = 112,
        dragSpeed = 84,
        fireButtonSize = 52
    ),
    RAM_6GB(
        label = "6GB RAM",
        description = "Balanced mid-range calibration for stable 60–90Hz touch response.",
        general = 172,
        redDot = 162,
        scope2x = 152,
        scope4x = 136,
        sniperScope = 104,
        dragSpeed = 72,
        fireButtonSize = 46
    ),
    RAM_8GB(
        label = "8GB RAM",
        description = "Precision control for high refresh displays (90–120Hz) & fast touch polling.",
        general = 156,
        redDot = 148,
        scope2x = 140,
        scope4x = 128,
        sniperScope = 96,
        dragSpeed = 64,
        fireButtonSize = 42
    ),
    CUSTOM(
        label = "Custom",
        description = "Manual user-tuned sensitivity profile stored locally.",
        general = 165,
        redDot = 155,
        scope2x = 145,
        scope4x = 130,
        sniperScope = 100,
        dragSpeed = 70,
        fireButtonSize = 46
    )
}

enum class CrosshairStyle(val label: String) {
    CLASSIC_PLUS("Classic Plus"),
    TACTICAL_DOT("Tactical Dot"),
    CIRCLE_RETICLE("Circle Reticle"),
    DIAMOND("Diamond")
}

enum class DragZoneMode(val label: String, val tip: String) {
    CHEST_TO_HEAD("Chest-to-Head", "Place crosshair on upper chest, then swipe straight up."),
    NECK_LOCK("Neck Lock", "Hold reticle near collarbone height for short-range SMG drags."),
    ONE_TAP_FLICK("One-Tap J-Drag", "Swipe slightly down-then-up in a J curve with shotguns & Desert Eagle.")
}

data class PanelSettings(
    val general: Int = 172,
    val redDot: Int = 162,
    val scope2x: Int = 152,
    val scope4x: Int = 136,
    val sniperScope: Int = 104,
    val dragSpeed: Int = 72,
    val fireButtonSize: Int = 46,
    val dragAngle: Int = 45,
    val pullTimingMs: Int = 140,
    val dragZoneMode: DragZoneMode = DragZoneMode.CHEST_TO_HEAD,
    val selectedPreset: RamPreset = RamPreset.RAM_6GB,
    val crosshairStyle: CrosshairStyle = CrosshairStyle.CLASSIC_PLUS,
    val crosshairColorHex: Long = 0xFF00E5FF,
    val crosshairSize: Int = 26,
    val crosshairThickness: Int = 3,
    val crosshairGap: Int = 6,
    val crosshairOpacity: Float = 0.92f,
    val completedTips: Set<String> = emptySet(),
    val practiceHits: Int = 0
)

class SettingsRepository(private val context: Context) {

    private object Keys {
        val GENERAL = intPreferencesKey("general_sens")
        val RED_DOT = intPreferencesKey("red_dot_sens")
        val SCOPE_2X = intPreferencesKey("scope_2x_sens")
        val SCOPE_4X = intPreferencesKey("scope_4x_sens")
        val SNIPER_SCOPE = intPreferencesKey("sniper_scope_sens")
        val DRAG_SPEED = intPreferencesKey("drag_speed")
        val FIRE_BUTTON_SIZE = intPreferencesKey("fire_button_size")
        val DRAG_ANGLE = intPreferencesKey("drag_angle")
        val PULL_TIMING_MS = intPreferencesKey("pull_timing_ms")
        val DRAG_ZONE_MODE = stringPreferencesKey("drag_zone_mode")
        val SELECTED_PRESET = stringPreferencesKey("selected_preset")
        val CROSSHAIR_STYLE = stringPreferencesKey("crosshair_style")
        val CROSSHAIR_COLOR = stringPreferencesKey("crosshair_color_hex")
        val CROSSHAIR_SIZE = intPreferencesKey("crosshair_size")
        val CROSSHAIR_THICKNESS = intPreferencesKey("crosshair_thickness")
        val CROSSHAIR_GAP = intPreferencesKey("crosshair_gap")
        val CROSSHAIR_OPACITY = floatPreferencesKey("crosshair_opacity")
        val COMPLETED_TIPS = stringSetPreferencesKey("completed_tips")
        val PRACTICE_HITS = intPreferencesKey("practice_hits")
    }

    val settingsFlow: Flow<PanelSettings> = context.dataStore.data.map { prefs ->
        val presetName = prefs[Keys.SELECTED_PRESET] ?: RamPreset.RAM_6GB.name
        val styleName = prefs[Keys.CROSSHAIR_STYLE] ?: CrosshairStyle.CLASSIC_PLUS.name
        val zoneName = prefs[Keys.DRAG_ZONE_MODE] ?: DragZoneMode.CHEST_TO_HEAD.name

        PanelSettings(
            general = (prefs[Keys.GENERAL] ?: 172).coerceIn(0, 200),
            redDot = (prefs[Keys.RED_DOT] ?: 162).coerceIn(0, 200),
            scope2x = (prefs[Keys.SCOPE_2X] ?: 152).coerceIn(0, 200),
            scope4x = (prefs[Keys.SCOPE_4X] ?: 136).coerceIn(0, 200),
            sniperScope = (prefs[Keys.SNIPER_SCOPE] ?: 104).coerceIn(0, 200),
            dragSpeed = (prefs[Keys.DRAG_SPEED] ?: 72).coerceIn(10, 100),
            fireButtonSize = (prefs[Keys.FIRE_BUTTON_SIZE] ?: 46).coerceIn(30, 80),
            dragAngle = (prefs[Keys.DRAG_ANGLE] ?: 45).coerceIn(15, 75),
            pullTimingMs = (prefs[Keys.PULL_TIMING_MS] ?: 140).coerceIn(80, 250),
            dragZoneMode = DragZoneMode.entries.firstOrNull { it.name == zoneName }
                ?: DragZoneMode.CHEST_TO_HEAD,
            selectedPreset = RamPreset.entries.firstOrNull { it.name == presetName }
                ?: RamPreset.RAM_6GB,
            crosshairStyle = CrosshairStyle.entries.firstOrNull { it.name == styleName }
                ?: CrosshairStyle.CLASSIC_PLUS,
            crosshairColorHex = prefs[Keys.CROSSHAIR_COLOR]?.toLongOrNull() ?: 0xFF00E5FF,
            crosshairSize = (prefs[Keys.CROSSHAIR_SIZE] ?: 26).coerceIn(12, 48),
            crosshairThickness = (prefs[Keys.CROSSHAIR_THICKNESS] ?: 3).coerceIn(1, 6),
            crosshairGap = (prefs[Keys.CROSSHAIR_GAP] ?: 6).coerceIn(2, 18),
            crosshairOpacity = (prefs[Keys.CROSSHAIR_OPACITY] ?: 0.92f).coerceIn(0.3f, 1.0f),
            completedTips = prefs[Keys.COMPLETED_TIPS] ?: emptySet(),
            practiceHits = prefs[Keys.PRACTICE_HITS] ?: 0
        )
    }

    suspend fun saveSettings(settings: PanelSettings) {
        context.dataStore.edit { prefs ->
            prefs[Keys.GENERAL] = settings.general.coerceIn(0, 200)
            prefs[Keys.RED_DOT] = settings.redDot.coerceIn(0, 200)
            prefs[Keys.SCOPE_2X] = settings.scope2x.coerceIn(0, 200)
            prefs[Keys.SCOPE_4X] = settings.scope4x.coerceIn(0, 200)
            prefs[Keys.SNIPER_SCOPE] = settings.sniperScope.coerceIn(0, 200)
            prefs[Keys.DRAG_SPEED] = settings.dragSpeed.coerceIn(10, 100)
            prefs[Keys.FIRE_BUTTON_SIZE] = settings.fireButtonSize.coerceIn(30, 80)
            prefs[Keys.DRAG_ANGLE] = settings.dragAngle.coerceIn(15, 75)
            prefs[Keys.PULL_TIMING_MS] = settings.pullTimingMs.coerceIn(80, 250)
            prefs[Keys.DRAG_ZONE_MODE] = settings.dragZoneMode.name
            prefs[Keys.SELECTED_PRESET] = settings.selectedPreset.name
            prefs[Keys.CROSSHAIR_STYLE] = settings.crosshairStyle.name
            prefs[Keys.CROSSHAIR_COLOR] = settings.crosshairColorHex.toString()
            prefs[Keys.CROSSHAIR_SIZE] = settings.crosshairSize.coerceIn(12, 48)
            prefs[Keys.CROSSHAIR_THICKNESS] = settings.crosshairThickness.coerceIn(1, 6)
            prefs[Keys.CROSSHAIR_GAP] = settings.crosshairGap.coerceIn(2, 18)
            prefs[Keys.CROSSHAIR_OPACITY] = settings.crosshairOpacity.coerceIn(0.3f, 1.0f)
            prefs[Keys.COMPLETED_TIPS] = settings.completedTips
            prefs[Keys.PRACTICE_HITS] = settings.practiceHits
        }
    }

    suspend fun resetToDefaults(): PanelSettings {
        val defaults = PanelSettings()
        saveSettings(defaults)
        return defaults
    }
}
