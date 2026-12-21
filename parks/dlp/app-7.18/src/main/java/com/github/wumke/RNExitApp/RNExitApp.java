package com.github.wumke.RNExitApp;

import androidx.annotation.NonNull;
import com.facebook.react.bridge.ReactApplicationContext;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes3.dex */
public class RNExitApp extends NativeRNExitAppSpec {
    private final RNExitAppImpl delegate;

    public RNExitApp(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.delegate = new RNExitAppImpl(reactApplicationContext);
    }

    @Override // com.github.wumke.RNExitApp.NativeRNExitAppSpec, com.facebook.react.bridge.NativeModule
    @NonNull
    public String getName() {
        return NativeRNExitAppSpec.NAME;
    }

    @Override // com.github.wumke.RNExitApp.NativeRNExitAppSpec
    public void exitApp() {
        this.delegate.exitApp();
    }
}
