package com.swmansion.reanimated;

import com.facebook.react.ReactApplication;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.devsupport.interfaces.DevOptionHandler;
import com.facebook.react.devsupport.interfaces.DevSupportManager;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
public class DevMenuUtils {
    public static void addDevMenuOption(ReactApplicationContext reactApplicationContext, DevOptionHandler devOptionHandler) {
        DevSupportManager devSupportManager;
        if (reactApplicationContext.getApplicationContext() instanceof ReactApplication) {
            if (reactApplicationContext.isBridgeless()) {
                devSupportManager = reactApplicationContext.getApplicationContext().getReactHost().getDevSupportManager();
            } else {
                devSupportManager = reactApplicationContext.getApplicationContext().getReactNativeHost().getReactInstanceManager().getDevSupportManager();
            }
            if (devSupportManager != null) {
                devSupportManager.addCustomDevOption("Toggle slow animations (Reanimated)", devOptionHandler);
                return;
            }
            throw new RuntimeException("[Reanimated] DevSupportManager is not available");
        }
    }
}
