export type RamPresetKey = 'RAM_4GB' | 'RAM_6GB' | 'RAM_8GB' | 'CUSTOM';
export type CrosshairStyleKey = 'CLASSIC_PLUS' | 'TACTICAL_DOT' | 'CIRCLE_RETICLE' | 'DIAMOND';
export type DragZoneModeKey = 'CHEST_TO_HEAD' | 'NECK_LOCK' | 'ONE_TAP_FLICK';

export interface RamPresetConfig {
  key: RamPresetKey;
  label: string;
  description: string;
  general: number;
  redDot: number;
  scope2x: number;
  scope4x: number;
  sniperScope: number;
  dragSpeed: number;
  fireButtonSize: number;
}

export const RAM_PRESETS: Record<RamPresetKey, RamPresetConfig> = {
  RAM_4GB: {
    key: 'RAM_4GB',
    label: '4GB RAM',
    description: 'Higher base sensitivity to compensate for 60Hz touch sampling and frame dips.',
    general: 188,
    redDot: 176,
    scope2x: 164,
    scope4x: 148,
    sniperScope: 112,
    dragSpeed: 84,
    fireButtonSize: 52,
  },
  RAM_6GB: {
    key: 'RAM_6GB',
    label: '6GB RAM',
    description: 'Balanced mid-range calibration for stable 60–90Hz touch response.',
    general: 172,
    redDot: 162,
    scope2x: 152,
    scope4x: 136,
    sniperScope: 104,
    dragSpeed: 72,
    fireButtonSize: 46,
  },
  RAM_8GB: {
    key: 'RAM_8GB',
    label: '8GB RAM',
    description: 'Precision control for high refresh displays (90–120Hz) and fast touch polling.',
    general: 156,
    redDot: 148,
    scope2x: 140,
    scope4x: 128,
    sniperScope: 96,
    dragSpeed: 64,
    fireButtonSize: 42,
  },
  CUSTOM: {
    key: 'CUSTOM',
    label: 'Custom',
    description: 'Manual user-tuned sensitivity profile saved locally.',
    general: 165,
    redDot: 155,
    scope2x: 145,
    scope4x: 130,
    sniperScope: 100,
    dragSpeed: 70,
    fireButtonSize: 46,
  },
};

export interface PanelSettingsState {
  general: number;
  redDot: number;
  scope2x: number;
  scope4x: number;
  sniperScope: number;
  dragSpeed: number;
  fireButtonSize: number;
  dragAngle: number;
  pullTimingMs: number;
  dragZoneMode: DragZoneModeKey;
  selectedPreset: RamPresetKey;
  crosshairStyle: CrosshairStyleKey;
  crosshairColor: string;
  crosshairSize: number;
  crosshairThickness: number;
  crosshairGap: number;
  crosshairOpacity: number;
  completedTips: string[];
  practiceHits: number;
}

export const DEFAULT_SETTINGS: PanelSettingsState = {
  general: 172,
  redDot: 162,
  scope2x: 152,
  scope4x: 136,
  sniperScope: 104,
  dragSpeed: 72,
  fireButtonSize: 46,
  dragAngle: 45,
  pullTimingMs: 140,
  dragZoneMode: 'CHEST_TO_HEAD',
  selectedPreset: 'RAM_6GB',
  crosshairStyle: 'CLASSIC_PLUS',
  crosshairColor: '#00E5FF',
  crosshairSize: 26,
  crosshairThickness: 3,
  crosshairGap: 6,
  crosshairOpacity: 0.92,
  completedTips: [],
  practiceHits: 0,
};

export const DRAG_ZONE_MODES: Record<DragZoneModeKey, { label: string; tip: string }> = {
  CHEST_TO_HEAD: {
    label: 'Chest-to-Head',
    tip: 'Place crosshair on upper chest, then swipe straight up.',
  },
  NECK_LOCK: {
    label: 'Neck Lock',
    tip: 'Hold reticle near collarbone height for short-range SMG drags.',
  },
  ONE_TAP_FLICK: {
    label: 'One-Tap J-Drag',
    tip: 'Swipe slightly down-then-up in a J curve with shotguns and Desert Eagle.',
  },
};

export const CROSSHAIR_STYLES: { key: CrosshairStyleKey; label: string }[] = [
  { key: 'CLASSIC_PLUS', label: 'Classic Plus' },
  { key: 'TACTICAL_DOT', label: 'Tactical Dot' },
  { key: 'CIRCLE_RETICLE', label: 'Circle Reticle' },
  { key: 'DIAMOND', label: 'Diamond' },
];

export const CROSSHAIR_COLORS = [
  { hex: '#00E5FF', label: 'Cyan' },
  { hex: '#FF5A1F', label: 'Ember' },
  { hex: '#00E676', label: 'Lime' },
  { hex: '#FFC400', label: 'Gold' },
  { hex: '#FF2E93', label: 'Magenta' },
  { hex: '#F1F5F9', label: 'White' },
];

export const AIM_GUIDE_ROWS = [
  {
    weapon: 'SMG (MP40 / UMP)',
    technique: 'Upper-chest lock with fast vertical drag',
    range: '0–18m',
  },
  {
    weapon: 'Shotgun (M1887 / M1014)',
    technique: 'J-curve flick and release at apex',
    range: '0–10m',
  },
  {
    weapon: 'Marksman (Woodpecker / AC80)',
    technique: 'Micro-stop movement then single-tap neck pull',
    range: '20–55m',
  },
  {
    weapon: 'Sniper (AWM / M82B)',
    technique: 'Pre-aim crouch and quick-switch reset',
    range: '45m+',
  },
];

export const HEADSHOT_TIPS = [
  {
    id: 'tip_white_aim',
    title: 'Keep Default Aim Slightly Below Chin',
    detail: 'Start with a white crosshair at upper-chest height before firing so your upward drag lands squarely on the head hitbox.',
  },
  {
    id: 'tip_j_drag',
    title: 'Use J-Shape Drag for Close Shotgun Fights',
    detail: 'For M1887 and M1014 within 8 meters, pull the fire button slightly down-right then whip straight up.',
  },
  {
    id: 'tip_no_spray',
    title: 'Fire 3–5 Round Bursts Instead of Full Spray',
    detail: 'Stopping after 4 bullets resets recoil bloom and keeps your crosshair from drifting above the enemy.',
  },
  {
    id: 'tip_stand_still',
    title: 'Brief Micro-Stop Before One-Tap Shots',
    detail: 'Release movement joystick for 80ms while dragging with Desert Eagle or Woodpecker for maximum first-shot accuracy.',
  },
];

const STORAGE_KEY = 'ff_india_headshot_panel_v1';

export function loadPanelSettings(): PanelSettingsState {
  try {
    const raw = localStorage.getItem(STORAGE_KEY);
    if (!raw) return DEFAULT_SETTINGS;
    const parsed = JSON.parse(raw) as Partial<PanelSettingsState>;
    return {
      ...DEFAULT_SETTINGS,
      ...parsed,
      completedTips: Array.isArray(parsed.completedTips) ? parsed.completedTips : [],
    };
  } catch {
    return DEFAULT_SETTINGS;
  }
}

export function savePanelSettings(settings: PanelSettingsState): void {
  localStorage.setItem(STORAGE_KEY, JSON.stringify(settings));
}

export function resetPanelSettings(): PanelSettingsState {
  localStorage.setItem(STORAGE_KEY, JSON.stringify(DEFAULT_SETTINGS));
  return DEFAULT_SETTINGS;
}
