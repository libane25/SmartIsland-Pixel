package dev.liban.smartisland.pixel

import de.robv.android.xposed.IXposedHookLoadPackage
import de.robv.android.xposed.XposedBridge
import de.robv.android.xposed.callbacks.XC_LoadPackage

/** Phase 1 only: verifies framework loading in SystemUI. Installs no hooks. */
class SystemUiProbe : IXposedHookLoadPackage {
    override fun handleLoadPackage(lpparam: XC_LoadPackage.LoadPackageParam) {
        if (lpparam.packageName != "com.android.systemui") return
        XposedBridge.log("[SmartIslandPixel] loaded in ${lpparam.packageName}; process=${lpparam.processName}; probe-only build")
    }
}
