package org.devio.rn.splashscreen;

import com.facebook.react.BaseReactPackage;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.module.model.ReactModuleInfo;
import com.facebook.react.module.model.ReactModuleInfoProvider;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes7.dex */
public class SplashScreenReactPackage extends BaseReactPackage {
    public NativeModule getModule(String str, ReactApplicationContext reactApplicationContext) {
        if ("SplashScreen".equals(str)) {
            return new SplashScreenModule(reactApplicationContext);
        }
        return null;
    }

    public ReactModuleInfoProvider getReactModuleInfoProvider() {
        return new ReactModuleInfoProvider() { // from class: org.devio.rn.splashscreen.SplashScreenReactPackage$$ExternalSyntheticLambda0
            public final Map getReactModuleInfos() {
                return SplashScreenReactPackage.lambda$getReactModuleInfoProvider$0();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Map lambda$getReactModuleInfoProvider$0() {
        HashMap map = new HashMap();
        map.put("SplashScreen", new ReactModuleInfo("SplashScreen", "SplashScreen", false, false, false, true));
        return map;
    }
}
