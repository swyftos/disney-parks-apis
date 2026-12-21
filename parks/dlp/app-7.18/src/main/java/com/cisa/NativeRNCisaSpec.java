package com.cisa;

import com.facebook.proguard.annotations.DoNotStrip;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public abstract class NativeRNCisaSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "RNCisa";

    @DoNotStrip
    @ReactMethod
    public abstract void authenticate(String str, String str2, String str3, Promise promise);

    @DoNotStrip
    @ReactMethod
    public abstract void cancelSearch(Promise promise);

    @DoNotStrip
    @ReactMethod
    public abstract void fetchPayloads(boolean z, Promise promise);

    @DoNotStrip
    @ReactMethod
    public abstract void fetchRights(boolean z, Promise promise);

    @DoNotStrip
    @ReactMethod
    public abstract void initialize(String str, Promise promise);

    @DoNotStrip
    @ReactMethod
    public abstract void searchForDevices(ReadableArray readableArray, @Nullable Double d, Promise promise);

    @DoNotStrip
    @ReactMethod
    public abstract void sendPayload(Promise promise);

    public NativeRNCisaSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @Nonnull
    public String getName() {
        return "RNCisa";
    }
}
