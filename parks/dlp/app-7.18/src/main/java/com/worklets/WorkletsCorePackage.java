package com.worklets;

import androidx.annotation.Nullable;
import com.facebook.react.TurboReactPackage;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.module.annotations.ReactModule;
import com.facebook.react.module.model.ReactModuleInfo;
import com.facebook.react.module.model.ReactModuleInfoProvider;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
public class WorkletsCorePackage extends TurboReactPackage {
    @Nullable
    public NativeModule getModule(String str, ReactApplicationContext reactApplicationContext) {
        if (str.equals("Worklets")) {
            return new WorkletsModule(reactApplicationContext);
        }
        return null;
    }

    public ReactModuleInfoProvider getReactModuleInfoProvider() {
        return new ReactModuleInfoProvider() { // from class: com.worklets.WorkletsCorePackage$$ExternalSyntheticLambda0
            public final Map getReactModuleInfos() {
                return WorkletsCorePackage.lambda$getReactModuleInfoProvider$0();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Map lambda$getReactModuleInfoProvider$0() {
        HashMap map = new HashMap();
        ReactModule annotation = WorkletsModule.class.getAnnotation(ReactModule.class);
        map.put(annotation.name(), new ReactModuleInfo(annotation.name(), WorkletsModule.class.getName(), true, annotation.needsEagerInit(), annotation.hasConstants(), annotation.isCxxModule(), TurboModule.class.isAssignableFrom(WorkletsModule.class)));
        return map;
    }
}
