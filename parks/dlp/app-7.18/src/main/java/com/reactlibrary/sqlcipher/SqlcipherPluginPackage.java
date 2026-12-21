package com.reactlibrary.sqlcipher;

import android.app.Activity;
import com.facebook.react.BaseReactPackage;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.module.model.ReactModuleInfo;
import com.facebook.react.module.model.ReactModuleInfoProvider;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
public class SqlcipherPluginPackage extends BaseReactPackage {
    public SqlcipherPluginPackage(Activity activity) {
        this();
    }

    public SqlcipherPluginPackage() {
        System.loadLibrary("sqlcipher");
    }

    public NativeModule getModule(String str, ReactApplicationContext reactApplicationContext) {
        if ("Sqlcipher".equals(str)) {
            return new SqlcipherPlugin(reactApplicationContext);
        }
        return null;
    }

    public ReactModuleInfoProvider getReactModuleInfoProvider() {
        return new ReactModuleInfoProvider() { // from class: com.reactlibrary.sqlcipher.SqlcipherPluginPackage$$ExternalSyntheticLambda0
            public final Map getReactModuleInfos() {
                return SqlcipherPluginPackage.lambda$getReactModuleInfoProvider$0();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Map lambda$getReactModuleInfoProvider$0() {
        HashMap map = new HashMap();
        map.put("Sqlcipher", new ReactModuleInfo("Sqlcipher", "Sqlcipher", false, false, false, true));
        return map;
    }
}
