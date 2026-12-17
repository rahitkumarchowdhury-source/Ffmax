import React, { useEffect, useState } from 'react';
import {
  CheckCircle2,
  Circle,
  Code2,
  Crosshair,
  Dumbbell,
  RotateCcw,
  Save,
  ShieldCheck,
  Sliders,
} from 'lucide-react';
import {
  AIM_GUIDE_ROWS,
  CROSSHAIR_COLORS,
  CROSSHAIR_STYLES,
  DRAG_ZONE_MODES,
  DragZoneModeKey,
  HEADSHOT_TIPS,
  PanelSettingsState,
  RAM_PRESETS,
  RamPresetKey,
  loadPanelSettings,
  resetPanelSettings,
  savePanelSettings,
} from './data/panelModel';
import { SliderControl } from './components/SliderControl';
import { DragPracticePad } from './components/DragPracticePad';
import { CrosshairPreview } from './components/CrosshairPreview';
import { AndroidSourceViewer } from './components/AndroidSourceViewer';

type ActiveSection = 'sensitivity' | 'training' | 'crosshair' | 'android';

export default function App() {
  const [settings, setSettings] = useState<PanelSettingsState>(() => loadPanelSettings());
  const [activeSection, setActiveSection] = useState<ActiveSection>('sensitivity');
  const [toastMessage, setToastMessage] = useState<string | null>(null);

  useEffect(() => {
    if (!toastMessage) return;
    const timer = window.setTimeout(() => setToastMessage(null), 2600);
    return () => window.clearTimeout(timer);
  }, [toastMessage]);

  const showToast = (msg: string) => setToastMessage(msg);

  const handleSave = () => {
    savePanelSettings(settings);
    showToast('Settings saved locally on device');
  };

  const handleReset = () => {
    const defaults = resetPanelSettings();
    setSettings(defaults);
    showToast('Reset to balanced 6GB RAM defaults');
  };

  const handleSelectPreset = (key: RamPresetKey) => {
    const preset = RAM_PRESETS[key];
    setSettings((prev) => ({
      ...prev,
      selectedPreset: key,
      general: preset.general,
      redDot: preset.redDot,
      scope2x: preset.scope2x,
      scope4x: preset.scope4x,
      sniperScope: preset.sniperScope,
      dragSpeed: preset.dragSpeed,
      fireButtonSize: preset.fireButtonSize,
    }));
  };

  const toggleTip = (tipId: string) => {
    setSettings((prev) => {
      const exists = prev.completedTips.includes(tipId);
      const completedTips = exists
        ? prev.completedTips.filter((id) => id !== tipId)
        : [...prev.completedTips, tipId];
      const next = { ...prev, completedTips };
      savePanelSettings(next);
      return next;
    });
  };

  const navItems: { id: ActiveSection; label: string; icon: React.ReactNode }[] = [
    { id: 'sensitivity', label: 'Sensitivity', icon: <Sliders className="h-4 w-4" /> },
    { id: 'training', label: 'Drag & Aim', icon: <Dumbbell className="h-4 w-4" /> },
    { id: 'crosshair', label: 'Crosshair', icon: <Crosshair className="h-4 w-4" /> },
    { id: 'android', label: 'Android APK', icon: <Code2 className="h-4 w-4" /> },
  ];

  const activePresetInfo = RAM_PRESETS[settings.selectedPreset];

  return (
    <div className="min-h-screen bg-[#07090F] pb-20 text-slate-100 md:pb-10">
      {/* Top Bar Contract: 3 zones (wordmark, 4 concise links, 1 primary CTA) */}
      <header className="sticky top-0 z-30 border-b border-[#1D263A] bg-[#07090F]/95 backdrop-blur-md">
        <div className="mx-auto flex h-14 max-w-6xl items-center justify-between gap-8 px-4 sm:px-6">
          <a
            href="#top"
            onClick={(e) => {
              e.preventDefault();
              setActiveSection('sensitivity');
            }}
            className="shrink-0 whitespace-nowrap font-display text-base font-bold tracking-tight text-slate-100 sm:text-lg"
          >
            FF India Headshot Panel
          </a>

          <nav className="hidden items-center gap-6 md:flex">
            {navItems.map((item) => {
              const active = activeSection === item.id;
              return (
                <button
                  key={item.id}
                  type="button"
                  onClick={() => setActiveSection(item.id)}
                  className={`shrink-0 whitespace-nowrap border-b-2 py-1 text-sm font-medium transition-colors ${
                    active
                      ? 'border-[#00E5FF] text-[#00E5FF]'
                      : 'border-transparent text-slate-400 hover:text-slate-100'
                  }`}
                >
                  {item.label}
                </button>
              );
            })}
          </nav>

          <div className="shrink-0">
            <button
              type="button"
              onClick={handleSave}
              className="inline-flex h-9 items-center gap-1.5 whitespace-nowrap rounded-lg bg-[#00E5FF] px-3.5 text-xs font-bold text-[#07090F] transition-transform hover:brightness-110 active:scale-[0.98] sm:h-10 sm:px-4 sm:text-sm"
            >
              <Save className="h-4 w-4" />
              Save Settings
            </button>
          </div>
        </div>
      </header>

      <main id="top" className="mx-auto max-w-6xl px-4 py-6 sm:px-6 lg:py-8">
        {/* Section Header */}
        <div className="mb-6 flex flex-col gap-2 sm:flex-row sm:items-end sm:justify-between">
          <div>
            <h1 className="text-balance text-2xl font-bold tracking-tight text-slate-100 sm:text-3xl">
              Free Fire India Headshot Assistant Panel
            </h1>
            <p className="mt-1 text-sm text-slate-400">
              {activePresetInfo.label} Profile · Local Storage Synced · Fair-Play Calibration & Android Kotlin Source
            </p>
          </div>
        </div>

        {/* SENSITIVITY TAB */}
        {activeSection === 'sensitivity' && (
          <div className="space-y-6">
            {/* Device Presets (4GB, 6GB, 8GB RAM) */}
            <section className="rounded-2xl border border-[#222C42] bg-[#0E131F] p-5">
              <div className="flex flex-col gap-1 sm:flex-row sm:items-center sm:justify-between">
                <h2 className="text-base font-semibold text-slate-100">Device RAM Presets</h2>
                <span className="text-xs text-slate-400">{activePresetInfo.description}</span>
              </div>

              <div className="mt-4 grid grid-cols-3 gap-2.5 sm:gap-3">
                {(['RAM_4GB', 'RAM_6GB', 'RAM_8GB'] as RamPresetKey[]).map((key) => {
                  const preset = RAM_PRESETS[key];
                  const active = settings.selectedPreset === key;
                  return (
                    <button
                      key={key}
                      type="button"
                      onClick={() => handleSelectPreset(key)}
                      className={`flex min-h-[48px] flex-col items-center justify-center rounded-xl border px-3 py-2 text-center transition-colors ${
                        active
                          ? 'border-[#00E5FF] bg-[#00E5FF]/12 text-[#00E5FF]'
                          : 'border-[#222C42] bg-[#151C2C] text-slate-300 hover:border-slate-500 hover:text-white'
                      }`}
                    >
                      <span className="text-sm font-bold">{preset.label}</span>
                      <span className="font-mono text-[11px] opacity-80 tabular-nums">
                        Gen {preset.general} · RD {preset.redDot}
                      </span>
                    </button>
                  );
                })}
              </div>
            </section>

            {/* 0-200 Sensitivity Sliders */}
            <div className="grid gap-6 lg:grid-cols-2">
              <section className="space-y-5 rounded-2xl border border-[#222C42] bg-[#0E131F] p-5">
                <h2 className="text-base font-semibold text-slate-100">
                  Core & Close-Range Optics
                </h2>
                <SliderControl
                  title="General Sensitivity"
                  subtitle="Camera turn speed and un-scoped upward drag sweep"
                  value={settings.general}
                  min={0}
                  max={200}
                  accentColor="#00E5FF"
                  onChange={(val) =>
                    setSettings((s) => ({ ...s, general: val, selectedPreset: 'CUSTOM' }))
                  }
                />
                <SliderControl
                  title="Red Dot Sensitivity"
                  subtitle="Close-mid AR and SMG iron-sight tracking"
                  value={settings.redDot}
                  min={0}
                  max={200}
                  accentColor="#00E5FF"
                  onChange={(val) =>
                    setSettings((s) => ({ ...s, redDot: val, selectedPreset: 'CUSTOM' }))
                  }
                />
                <SliderControl
                  title="2X Scope Sensitivity"
                  subtitle="Mid-range burst and head-level correction"
                  value={settings.scope2x}
                  min={0}
                  max={200}
                  accentColor="#00E676"
                  onChange={(val) =>
                    setSettings((s) => ({ ...s, scope2x: val, selectedPreset: 'CUSTOM' }))
                  }
                />
              </section>

              <section className="flex flex-col justify-between space-y-5 rounded-2xl border border-[#222C42] bg-[#0E131F] p-5">
                <div className="space-y-5">
                  <h2 className="text-base font-semibold text-slate-100">
                    Long-Range & Marksman Optics
                  </h2>
                  <SliderControl
                    title="4X Scope Sensitivity"
                    subtitle="Long-range AR tap and marksman recoil control"
                    value={settings.scope4x}
                    min={0}
                    max={200}
                    accentColor="#FF5A1F"
                    onChange={(val) =>
                      setSettings((s) => ({ ...s, scope4x: val, selectedPreset: 'CUSTOM' }))
                    }
                  />
                  <SliderControl
                    title="Sniper Scope Sensitivity"
                    subtitle="AWM, M82B, and Kar98K flick precision"
                    value={settings.sniperScope}
                    min={0}
                    max={200}
                    accentColor="#FF5A1F"
                    onChange={(val) =>
                      setSettings((s) => ({ ...s, sniperScope: val, selectedPreset: 'CUSTOM' }))
                    }
                  />
                </div>

                {/* Action Row: Reset & Save Settings */}
                <div className="grid grid-cols-2 gap-3 pt-2">
                  <button
                    type="button"
                    onClick={handleReset}
                    className="inline-flex min-h-[48px] items-center justify-center gap-2 rounded-xl border border-[#222C42] bg-[#151C2C] px-4 py-2.5 text-sm font-semibold text-slate-200 transition-colors hover:border-slate-500 hover:text-white active:scale-[0.98]"
                  >
                    <RotateCcw className="h-4 w-4" />
                    Reset
                  </button>
                  <button
                    type="button"
                    onClick={handleSave}
                    className="inline-flex min-h-[48px] items-center justify-center gap-2 rounded-xl bg-[#00E5FF] px-4 py-2.5 text-sm font-bold text-[#07090F] transition-transform hover:brightness-110 active:scale-[0.98]"
                  >
                    <Save className="h-4 w-4" />
                    Save Settings
                  </button>
                </div>
              </section>
            </div>

            {/* Fair-Play Compliance Notice */}
            <section className="flex items-start gap-3.5 rounded-2xl border border-[#222C42] bg-[#0E131F] p-5">
              <ShieldCheck className="mt-0.5 h-5 w-5 shrink-0 text-[#00E676]" />
              <div>
                <h3 className="text-sm font-semibold text-slate-100">
                  Fair-Play Safe Companion
                </h3>
                <p className="mt-1 text-xs leading-relaxed text-slate-400">
                  This assistant does not modify Free Fire files, inject code, or include aimbots or enemy location hacks. Apply your calibrated sensitivity values manually inside Free Fire Settings → Sensitivity.
                </p>
              </div>
            </section>
          </div>
        )}

        {/* DRAG & AIM TRAINING TAB */}
        {activeSection === 'training' && (
          <div className="space-y-6">
            <div className="grid gap-6 lg:grid-cols-2">
              <section className="rounded-2xl border border-[#222C42] bg-[#0E131F] p-5">
                <DragPracticePad
                  dragSpeedSetting={settings.dragSpeed}
                  fireButtonSizePercent={settings.fireButtonSize}
                  targetAngleDeg={settings.dragAngle}
                  hits={settings.practiceHits}
                  onHeadshotHit={() =>
                    setSettings((s) => {
                      const next = { ...s, practiceHits: s.practiceHits + 1 };
                      savePanelSettings(next);
                      return next;
                    })
                  }
                />
              </section>

              <section className="space-y-5 rounded-2xl border border-[#222C42] bg-[#0E131F] p-5">
                <h2 className="text-base font-semibold text-slate-100">
                  Headshot Drag Training Settings
                </h2>

                <div>
                  <div className="grid grid-cols-3 gap-2">
                    {(Object.keys(DRAG_ZONE_MODES) as DragZoneModeKey[]).map((modeKey) => {
                      const active = settings.dragZoneMode === modeKey;
                      return (
                        <button
                          key={modeKey}
                          type="button"
                          onClick={() =>
                            setSettings((s) => ({ ...s, dragZoneMode: modeKey }))
                          }
                          className={`min-h-[44px] rounded-xl border px-2 py-2 text-xs font-semibold transition-colors ${
                            active
                              ? 'border-[#FF5A1F] bg-[#FF5A1F]/15 text-[#FF5A1F]'
                              : 'border-[#222C42] bg-[#151C2C] text-slate-300 hover:text-white'
                          }`}
                        >
                          {DRAG_ZONE_MODES[modeKey].label}
                        </button>
                      );
                    })}
                  </div>
                  <p className="mt-2 text-xs text-slate-400">
                    {DRAG_ZONE_MODES[settings.dragZoneMode].tip}
                  </p>
                </div>

                <SliderControl
                  title="Drag Speed Target"
                  subtitle="Swipe velocity for close-to-mid range drags"
                  value={settings.dragSpeed}
                  min={10}
                  max={100}
                  unit="%"
                  accentColor="#FF5A1F"
                  onChange={(val) => setSettings((s) => ({ ...s, dragSpeed: val }))}
                />
                <SliderControl
                  title="Fire Button Size"
                  subtitle="Recommended HUD fire button scale"
                  value={settings.fireButtonSize}
                  min={30}
                  max={80}
                  unit="%"
                  accentColor="#00E5FF"
                  onChange={(val) => setSettings((s) => ({ ...s, fireButtonSize: val }))}
                />
                <SliderControl
                  title="Drag Angle Window"
                  subtitle="Vertical pull angle discipline"
                  value={settings.dragAngle}
                  min={15}
                  max={75}
                  unit="°"
                  accentColor="#00E676"
                  onChange={(val) => setSettings((s) => ({ ...s, dragAngle: val }))}
                />
                <SliderControl
                  title="Pull Timing Window"
                  subtitle="Target duration from press to release"
                  value={settings.pullTimingMs}
                  min={80}
                  max={250}
                  unit="ms"
                  accentColor="#00E5FF"
                  onChange={(val) => setSettings((s) => ({ ...s, pullTimingMs: val }))}
                />

                <div className="grid grid-cols-2 gap-3 pt-1">
                  <button
                    type="button"
                    onClick={handleReset}
                    className="inline-flex min-h-[46px] items-center justify-center gap-2 rounded-xl border border-[#222C42] bg-[#151C2C] px-4 text-sm font-semibold text-slate-200 hover:border-slate-500"
                  >
                    <RotateCcw className="h-4 w-4" />
                    Reset
                  </button>
                  <button
                    type="button"
                    onClick={handleSave}
                    className="inline-flex min-h-[46px] items-center justify-center gap-2 rounded-xl bg-[#00E5FF] px-4 text-sm font-bold text-[#07090F] hover:brightness-110"
                  >
                    <Save className="h-4 w-4" />
                    Save Settings
                  </button>
                </div>
              </section>
            </div>

            {/* Aim Practice Guide & Headshot Training Practice Tips */}
            <div className="grid gap-6 lg:grid-cols-2">
              <section className="rounded-2xl border border-[#222C42] bg-[#0E131F] p-5">
                <h2 className="text-base font-semibold text-slate-100">
                  Aim Practice Guide by Weapon Class
                </h2>
                <div className="mt-4 divide-y divide-[#1D263A]">
                  {AIM_GUIDE_ROWS.map((row) => (
                    <div
                      key={row.weapon}
                      className="flex items-center justify-between gap-4 py-3 first:pt-0 last:pb-0"
                    >
                      <div>
                        <p className="text-sm font-semibold text-slate-100">{row.weapon}</p>
                        <p className="text-xs text-slate-400">{row.technique}</p>
                      </div>
                      <span className="shrink-0 font-mono text-xs font-bold text-[#00E5FF] tabular-nums">
                        {row.range}
                      </span>
                    </div>
                  ))}
                </div>
              </section>

              <section className="rounded-2xl border border-[#222C42] bg-[#0E131F] p-5">
                <div className="flex items-center justify-between">
                  <h2 className="text-base font-semibold text-slate-100">
                    Headshot Training Tips
                  </h2>
                  <span className="font-mono text-xs text-slate-400 tabular-nums">
                    {settings.completedTips.length} / {HEADSHOT_TIPS.length} practiced
                  </span>
                </div>
                <div className="mt-4 divide-y divide-[#1D263A]">
                  {HEADSHOT_TIPS.map((tip) => {
                    const checked = settings.completedTips.includes(tip.id);
                    return (
                      <button
                        key={tip.id}
                        type="button"
                        onClick={() => toggleTip(tip.id)}
                        className="flex w-full items-start gap-3 py-3 text-left transition-colors first:pt-0 last:pb-0"
                      >
                        {checked ? (
                          <CheckCircle2 className="mt-0.5 h-5 w-5 shrink-0 text-[#00E676]" />
                        ) : (
                          <Circle className="mt-0.5 h-5 w-5 shrink-0 text-slate-500" />
                        )}
                        <div>
                          <p
                            className={`text-sm font-semibold ${
                              checked ? 'text-[#00E676]' : 'text-slate-100'
                            }`}
                          >
                            {tip.title}
                          </p>
                          <p className="mt-0.5 text-xs text-slate-400">{tip.detail}</p>
                        </div>
                      </button>
                    );
                  })}
                </div>
              </section>
            </div>
          </div>
        )}

        {/* CROSSHAIR CUSTOMIZATION TAB */}
        {activeSection === 'crosshair' && (
          <div className="grid gap-6 lg:grid-cols-2">
            <div className="space-y-6">
              <section className="rounded-2xl border border-[#222C42] bg-[#0E131F] p-5">
                <h2 className="mb-3 text-base font-semibold text-slate-100">
                  Live Reticle Preview
                </h2>
                <CrosshairPreview
                  style={settings.crosshairStyle}
                  color={settings.crosshairColor}
                  size={settings.crosshairSize}
                  thickness={settings.crosshairThickness}
                  gap={settings.crosshairGap}
                  opacity={settings.crosshairOpacity}
                />
              </section>

              <section className="rounded-2xl border border-[#222C42] bg-[#0E131F] p-5">
                <h2 className="text-base font-semibold text-slate-100">Reticle Style & Color</h2>
                <div className="mt-3 grid grid-cols-2 gap-2.5 sm:grid-cols-4">
                  {CROSSHAIR_STYLES.map((item) => {
                    const active = settings.crosshairStyle === item.key;
                    return (
                      <button
                        key={item.key}
                        type="button"
                        onClick={() =>
                          setSettings((s) => ({ ...s, crosshairStyle: item.key }))
                        }
                        className={`min-h-[44px] rounded-xl border px-2 py-2 text-xs font-semibold transition-colors ${
                          active
                            ? 'border-[#00E5FF] bg-[#00E5FF]/14 text-[#00E5FF]'
                            : 'border-[#222C42] bg-[#151C2C] text-slate-300 hover:text-white'
                        }`}
                      >
                        {item.label}
                      </button>
                    );
                  })}
                </div>

                <div className="mt-5 flex flex-wrap items-center gap-3">
                  {CROSSHAIR_COLORS.map((swatch) => {
                    const selected = settings.crosshairColor === swatch.hex;
                    return (
                      <button
                        key={swatch.hex}
                        type="button"
                        aria-label={`Select ${swatch.label} crosshair color`}
                        onClick={() =>
                          setSettings((s) => ({ ...s, crosshairColor: swatch.hex }))
                        }
                        style={{ backgroundColor: swatch.hex }}
                        className={`h-11 w-11 rounded-full transition-transform active:scale-95 ${
                          selected
                            ? 'ring-2 ring-white ring-offset-2 ring-offset-[#0E131F]'
                            : 'opacity-85 hover:opacity-100'
                        }`}
                      />
                    );
                  })}
                </div>
              </section>
            </div>

            <section className="flex flex-col justify-between space-y-5 rounded-2xl border border-[#222C42] bg-[#0E131F] p-5">
              <div className="space-y-5">
                <h2 className="text-base font-semibold text-slate-100">Reticle Geometry</h2>
                <SliderControl
                  title="Crosshair Size"
                  subtitle="Arm length or circle radius"
                  value={settings.crosshairSize}
                  min={12}
                  max={48}
                  unit="dp"
                  accentColor={settings.crosshairColor}
                  onChange={(val) => setSettings((s) => ({ ...s, crosshairSize: val }))}
                />
                <SliderControl
                  title="Line Thickness"
                  subtitle="Stroke weight for clear tracking"
                  value={settings.crosshairThickness}
                  min={1}
                  max={6}
                  unit="dp"
                  accentColor={settings.crosshairColor}
                  onChange={(val) => setSettings((s) => ({ ...s, crosshairThickness: val }))}
                />
                <SliderControl
                  title="Center Gap"
                  subtitle="Open center spacing around head target"
                  value={settings.crosshairGap}
                  min={2}
                  max={18}
                  unit="dp"
                  accentColor={settings.crosshairColor}
                  onChange={(val) => setSettings((s) => ({ ...s, crosshairGap: val }))}
                />
                <SliderControl
                  title="Reticle Opacity"
                  subtitle="Contrast against bright terrain"
                  value={Math.round(settings.crosshairOpacity * 100)}
                  min={30}
                  max={100}
                  unit="%"
                  accentColor={settings.crosshairColor}
                  onChange={(val) =>
                    setSettings((s) => ({ ...s, crosshairOpacity: val / 100 }))
                  }
                />
              </div>

              <div className="grid grid-cols-2 gap-3 pt-2">
                <button
                  type="button"
                  onClick={handleReset}
                  className="inline-flex min-h-[48px] items-center justify-center gap-2 rounded-xl border border-[#222C42] bg-[#151C2C] px-4 py-2.5 text-sm font-semibold text-slate-200 hover:border-slate-500"
                >
                  <RotateCcw className="h-4 w-4" />
                  Reset
                </button>
                <button
                  type="button"
                  onClick={handleSave}
                  className="inline-flex min-h-[48px] items-center justify-center gap-2 rounded-xl bg-[#00E5FF] px-4 py-2.5 text-sm font-bold text-[#07090F] hover:brightness-110"
                >
                  <Save className="h-4 w-4" />
                  Save Crosshair
                </button>
              </div>
            </section>
          </div>
        )}

        {/* ANDROID KOTLIN SOURCE & APK BUILD TAB */}
        {activeSection === 'android' && <AndroidSourceViewer />}
      </main>

      {/* Mobile Bottom Tab Bar (under 15% aggregate viewport height with top bar) */}
      <nav className="fixed bottom-0 left-0 right-0 z-30 border-t border-[#1D263A] bg-[#0E131F]/95 backdrop-blur-md md:hidden">
        <div className="grid h-14 grid-cols-4">
          {navItems.map((item) => {
            const active = activeSection === item.id;
            return (
              <button
                key={item.id}
                type="button"
                onClick={() => setActiveSection(item.id)}
                className={`flex flex-col items-center justify-center gap-0.5 text-[11px] font-medium ${
                  active ? 'text-[#00E5FF]' : 'text-slate-400'
                }`}
              >
                {item.icon}
                <span className="truncate">{item.label}</span>
              </button>
            );
          })}
        </div>
      </nav>

      {/* Confirmation Toast */}
      {toastMessage && (
        <div
          role="status"
          className="fixed bottom-20 right-4 z-40 rounded-xl border border-[#00E5FF]/40 bg-[#0E131F] px-4 py-3 text-sm font-medium text-slate-100 shadow-lg md:bottom-6"
        >
          {toastMessage}
        </div>
      )}
    </div>
  );
}
