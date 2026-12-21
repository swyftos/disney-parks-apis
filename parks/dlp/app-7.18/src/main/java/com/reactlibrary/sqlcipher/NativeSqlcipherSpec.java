package com.reactlibrary.sqlcipher;

import com.facebook.proguard.annotations.DoNotStrip;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import javax.annotation.Nonnull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
public abstract class NativeSqlcipherSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "Sqlcipher";

    @DoNotStrip
    @ReactMethod
    public abstract void attach(ReadableMap readableMap, Promise promise);

    @DoNotStrip
    @ReactMethod
    public abstract void backgroundExecuteSqlBatch(ReadableMap readableMap, Promise promise);

    @DoNotStrip
    @ReactMethod
    public abstract void close(ReadableMap readableMap, Promise promise);

    @DoNotStrip
    @ReactMethod
    public abstract void copyDBFile(ReadableMap readableMap, Promise promise);

    @DoNotStrip
    @ReactMethod
    public abstract void deleteDatabase(ReadableMap readableMap, Promise promise);

    @DoNotStrip
    @ReactMethod
    public abstract void echoStringValue(ReadableMap readableMap, Promise promise);

    @DoNotStrip
    @ReactMethod
    public abstract void executeSqlBatch(ReadableMap readableMap, Promise promise);

    @DoNotStrip
    @ReactMethod
    public abstract void open(ReadableMap readableMap, Promise promise);

    public NativeSqlcipherSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @Nonnull
    public String getName() {
        return "Sqlcipher";
    }
}
