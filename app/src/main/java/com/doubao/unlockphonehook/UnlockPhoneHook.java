package com.doubao.unlockphonehook;

import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;

public class UnlockPhoneHook implements IXposedHookLoadPackage {
    private static final String TARGET_PACKAGE = "com.mi.health";
    private static final String TAG = "UnlockPhoneHook";

    private static final String[][] HOOKS = {
            {"com.xiaomi.fitness.devicesettings.common.extensions.DeviceModelExtKt", "isSupportUnlockPhone"},
            {"com.xiaomi.fitness.devicesettings.DeviceSettingsComponent", "isSupportUnlockPhone"},
            {"com.xiaomi.fitness.devicesettings.DeviceSettingsComponent$Companion", "isSupportUnlockPhone"}
    };

    @Override
    public void handleLoadPackage(de.robv.android.xposed.callbacks.XC_LoadPackage.LoadPackageParam param) throws Throwable {
        if (param == null || param.packageName == null || !TARGET_PACKAGE.equals(param.packageName)) {
            return;
        }
        XposedBridge.log(TAG + ": loaded target package " + param.packageName);

        for (String[] hook : HOOKS) {
            String className = hook[0];
            String methodName = hook[1];
            try {
                XposedHelpers.findAndHookMethod(
                        XposedHelpers.findClass(className, param.classLoader),
                        methodName,
                        new XC_MethodHook() {
                            @Override
                            protected void afterHookedMethod(MethodHookParam param) {
                                Object original = param.getResult();
                                param.setResult(Boolean.TRUE);
                                XposedBridge.log(TAG + ": " + className + "#" + methodName
                                        + " original=" + original + " forced=true");
                            }
                        }
                );
                XposedBridge.log(TAG + ": hooked " + className + "#" + methodName);
            } catch (Throwable t) {
                XposedBridge.log(TAG + ": hook failed " + className + "#" + methodName + " -> " + t);
            }
        }
    }
}
