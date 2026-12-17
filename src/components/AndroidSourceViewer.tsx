import React, { useState } from 'react';
import { Check, Copy, Download, FileCode2, Terminal } from 'lucide-react';
import { buildZipBlob } from '../utils/zipExporter';

import settingsGradleRaw from '../../android-app/settings.gradle.kts?raw';
import rootBuildGradleRaw from '../../android-app/build.gradle.kts?raw';
import gradlePropertiesRaw from '../../android-app/gradle.properties?raw';
import appBuildGradleRaw from '../../android-app/app/build.gradle.kts?raw';
import proguardRaw from '../../android-app/app/proguard-rules.pro?raw';
import manifestRaw from '../../android-app/app/src/main/AndroidManifest.xml?raw';
import stringsRaw from '../../android-app/app/src/main/res/values/strings.xml?raw';
import themesRaw from '../../android-app/app/src/main/res/values/themes.xml?raw';
import mainActivityRaw from '../../android-app/app/src/main/java/com/ffindia/headshotpanel/MainActivity.kt?raw';
import panelSettingsRaw from '../../android-app/app/src/main/java/com/ffindia/headshotpanel/data/PanelSettings.kt?raw';
import colorRaw from '../../android-app/app/src/main/java/com/ffindia/headshotpanel/ui/theme/Color.kt?raw';
import themeRaw from '../../android-app/app/src/main/java/com/ffindia/headshotpanel/ui/theme/Theme.kt?raw';
import neonComponentsRaw from '../../android-app/app/src/main/java/com/ffindia/headshotpanel/ui/components/NeonComponents.kt?raw';
import dashboardScreenRaw from '../../android-app/app/src/main/java/com/ffindia/headshotpanel/ui/screens/DashboardScreen.kt?raw';
import trainingScreenRaw from '../../android-app/app/src/main/java/com/ffindia/headshotpanel/ui/screens/TrainingScreen.kt?raw';
import crosshairScreenRaw from '../../android-app/app/src/main/java/com/ffindia/headshotpanel/ui/screens/CrosshairScreen.kt?raw';
import appNavigationRaw from '../../android-app/app/src/main/java/com/ffindia/headshotpanel/ui/AppNavigation.kt?raw';
import apkGuideRaw from '../../android-app/README_APK_BUILD.md?raw';

interface SourceFile {
  path: string;
  label: string;
  content: string;
}

const ANDROID_FILES: SourceFile[] = [
  {
    path: 'app/src/main/java/com/ffindia/headshotpanel/MainActivity.kt',
    label: 'MainActivity.kt',
    content: mainActivityRaw,
  },
  {
    path: 'app/src/main/java/com/ffindia/headshotpanel/data/PanelSettings.kt',
    label: 'PanelSettings.kt (DataStore)',
    content: panelSettingsRaw,
  },
  {
    path: 'app/src/main/java/com/ffindia/headshotpanel/ui/AppNavigation.kt',
    label: 'AppNavigation.kt',
    content: appNavigationRaw,
  },
  {
    path: 'app/src/main/java/com/ffindia/headshotpanel/ui/screens/DashboardScreen.kt',
    label: 'DashboardScreen.kt',
    content: dashboardScreenRaw,
  },
  {
    path: 'app/src/main/java/com/ffindia/headshotpanel/ui/screens/TrainingScreen.kt',
    label: 'TrainingScreen.kt',
    content: trainingScreenRaw,
  },
  {
    path: 'app/src/main/java/com/ffindia/headshotpanel/ui/screens/CrosshairScreen.kt',
    label: 'CrosshairScreen.kt',
    content: crosshairScreenRaw,
  },
  {
    path: 'app/src/main/java/com/ffindia/headshotpanel/ui/components/NeonComponents.kt',
    label: 'NeonComponents.kt',
    content: neonComponentsRaw,
  },
  {
    path: 'app/src/main/java/com/ffindia/headshotpanel/ui/theme/Color.kt',
    label: 'Color.kt',
    content: colorRaw,
  },
  {
    path: 'app/src/main/java/com/ffindia/headshotpanel/ui/theme/Theme.kt',
    label: 'Theme.kt',
    content: themeRaw,
  },
  {
    path: 'app/build.gradle.kts',
    label: 'app/build.gradle.kts',
    content: appBuildGradleRaw,
  },
  {
    path: 'build.gradle.kts',
    label: 'build.gradle.kts',
    content: rootBuildGradleRaw,
  },
  {
    path: 'settings.gradle.kts',
    label: 'settings.gradle.kts',
    content: settingsGradleRaw,
  },
  {
    path: 'gradle.properties',
    label: 'gradle.properties',
    content: gradlePropertiesRaw,
  },
  {
    path: 'app/proguard-rules.pro',
    label: 'proguard-rules.pro',
    content: proguardRaw,
  },
  {
    path: 'app/src/main/AndroidManifest.xml',
    label: 'AndroidManifest.xml',
    content: manifestRaw,
  },
  {
    path: 'app/src/main/res/values/strings.xml',
    label: 'strings.xml',
    content: stringsRaw,
  },
  {
    path: 'app/src/main/res/values/themes.xml',
    label: 'themes.xml',
    content: themesRaw,
  },
  {
    path: 'README_APK_BUILD.md',
    label: 'README_APK_BUILD.md',
    content: apkGuideRaw,
  },
];

export const AndroidSourceViewer: React.FC = () => {
  const [selectedPath, setSelectedPath] = useState(ANDROID_FILES[0].path);
  const [copied, setCopied] = useState(false);

  const activeFile = ANDROID_FILES.find((f) => f.path === selectedPath) ?? ANDROID_FILES[0];

  const handleCopy = async () => {
    try {
      await navigator.clipboard.writeText(activeFile.content);
      setCopied(true);
      window.setTimeout(() => setCopied(false), 1800);
    } catch {
      // Fallback ignored if clipboard blocked
    }
  };

  const handleDownloadZip = () => {
    const zipBlob = buildZipBlob(
      ANDROID_FILES.map((f) => ({
        path: `FreeFireIndiaHeadshotPanel/${f.path}`,
        content: f.content,
      })),
    );
    const url = URL.createObjectURL(zipBlob);
    const anchor = document.createElement('a');
    anchor.href = url;
    anchor.download = 'FreeFireIndiaHeadshotPanel-Android.zip';
    document.body.appendChild(anchor);
    anchor.click();
    anchor.remove();
    URL.revokeObjectURL(url);
  };

  return (
    <div className="space-y-6">
      <div className="flex flex-col gap-4 rounded-2xl border border-[#222C42] bg-[#0E131F] p-5 sm:flex-row sm:items-center sm:justify-between">
        <div>
          <h2 className="text-xl font-bold text-slate-100">
            Kotlin & Jetpack Compose Android Project
          </h2>
          <p className="mt-1 text-sm text-slate-400">
            Complete Material 3 + DataStore Preferences source code ready to open in Android Studio and compile into an APK.
          </p>
        </div>
        <button
          type="button"
          onClick={handleDownloadZip}
          className="inline-flex min-h-[44px] shrink-0 items-center justify-center gap-2 rounded-xl bg-[#00E5FF] px-5 py-2.5 text-sm font-bold text-[#07090F] transition-transform hover:brightness-110 active:scale-[0.98] whitespace-nowrap"
        >
          <Download className="h-4 w-4" />
          Download Android Project (.zip)
        </button>
      </div>

      {/* Step-by-step APK Build Instructions */}
      <div className="grid gap-4 md:grid-cols-2">
        <div className="rounded-2xl border border-[#222C42] bg-[#0E131F] p-5">
          <div className="flex items-center gap-2.5 text-slate-100">
            <FileCode2 className="h-5 w-5 text-[#00E5FF]" />
            <h3 className="text-base font-semibold">01. Build APK in Android Studio</h3>
          </div>
          <ol className="mt-3 space-y-2.5 text-sm text-slate-300">
            <li>1. Extract the downloaded ZIP (or open the <code className="font-mono text-[#00E5FF]">android-app/</code> folder).</li>
            <li>2. Launch Android Studio Ladybug (or newer) with JDK 17 and Android SDK 35.</li>
            <li>3. Click <strong className="text-slate-100">Open</strong>, select the project root, and let Gradle sync Compose & DataStore dependencies.</li>
            <li>4. Go to <strong className="text-slate-100">Build → Build Bundle(s) / APK(s) → Build APK(s)</strong> for a debug APK, or <strong className="text-slate-100">Generate Signed Bundle / APK</strong> for release.</li>
            <li>5. Locate output at <code className="font-mono text-xs text-[#00E676]">app/build/outputs/apk/debug/app-debug.apk</code> and install on your phone.</li>
          </ol>
        </div>

        <div className="rounded-2xl border border-[#222C42] bg-[#0E131F] p-5">
          <div className="flex items-center gap-2.5 text-slate-100">
            <Terminal className="h-5 w-5 text-[#FF5A1F]" />
            <h3 className="text-base font-semibold">02. Build APK via Terminal (Gradle)</h3>
          </div>
          <div className="mt-3 space-y-2.5 text-sm text-slate-300">
            <p>Ensure <code className="font-mono text-[#00E5FF]">JAVA_HOME</code> (JDK 17) and <code className="font-mono text-[#00E5FF]">ANDROID_HOME</code> are configured, then run:</p>
            <pre className="overflow-x-auto rounded-xl border border-[#222C42] bg-[#07090F] p-3 font-mono text-xs text-slate-200">
{`cd FreeFireIndiaHeadshotPanel
gradle wrapper --gradle-version 8.9
./gradlew assembleDebug
adb install -r app/build/outputs/apk/debug/app-debug.apk`}
            </pre>
            <p className="text-xs text-slate-400">
              For a Play-ready release APK, run <code className="font-mono text-slate-200">./gradlew assembleRelease</code> after configuring a signing keystore in <code className="font-mono text-slate-200">app/build.gradle.kts</code>.
            </p>
          </div>
        </div>
      </div>

      {/* Interactive File Browser + Code Viewer */}
      <div className="grid gap-4 lg:grid-cols-[280px_minmax(0,1fr)]">
        <div className="rounded-2xl border border-[#222C42] bg-[#0E131F] p-3">
          <p className="px-2 pb-2 text-xs font-semibold tracking-wide text-slate-400">
            Project Files ({ANDROID_FILES.length})
          </p>
          <div className="flex max-h-[520px] flex-col gap-1 overflow-y-auto">
            {ANDROID_FILES.map((file) => {
              const active = file.path === selectedPath;
              return (
                <button
                  key={file.path}
                  type="button"
                  onClick={() => setSelectedPath(file.path)}
                  className={`flex min-h-[40px] w-full items-center rounded-lg px-3 py-2 text-left text-xs font-medium transition-colors ${
                    active
                      ? 'bg-[#00E5FF]/15 text-[#00E5FF]'
                      : 'text-slate-300 hover:bg-[#151C2C] hover:text-slate-100'
                  }`}
                >
                  <span className="truncate">{file.label}</span>
                </button>
              );
            })}
          </div>
        </div>

        <div className="flex min-w-0 flex-col overflow-hidden rounded-2xl border border-[#222C42] bg-[#0E131F]">
          <div className="flex items-center justify-between gap-3 border-b border-[#222C42] px-4 py-3">
            <span className="truncate font-mono text-xs text-slate-300">
              {activeFile.path}
            </span>
            <button
              type="button"
              onClick={handleCopy}
              className="inline-flex min-h-[36px] shrink-0 items-center gap-1.5 rounded-lg border border-[#222C42] bg-[#151C2C] px-3 py-1.5 text-xs font-semibold text-slate-200 transition-colors hover:border-[#00E5FF]/50 hover:text-[#00E5FF] whitespace-nowrap"
            >
              {copied ? <Check className="h-3.5 w-3.5 text-[#00E676]" /> : <Copy className="h-3.5 w-3.5" />}
              {copied ? 'Copied' : 'Copy Code'}
            </button>
          </div>
          <pre className="max-h-[480px] overflow-auto bg-[#07090F] p-4 font-mono text-xs leading-relaxed text-slate-200">
            <code>{activeFile.content}</code>
          </pre>
        </div>
      </div>
    </div>
  );
};
