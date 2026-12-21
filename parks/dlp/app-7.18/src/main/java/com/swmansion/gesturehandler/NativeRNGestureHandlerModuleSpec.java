package com.swmansion.gesturehandler;

import com.facebook.proguard.annotations.DoNotStrip;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import javax.annotation.Nonnull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
public abstract class NativeRNGestureHandlerModuleSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "RNGestureHandlerModule";

    @DoNotStrip
    @ReactMethod
    public abstract void attachGestureHandler(double d, double d2, double d3);

    @DoNotStrip
    @ReactMethod
    public abstract void createGestureHandler(String str, double d, ReadableMap readableMap);

    @DoNotStrip
    @ReactMethod
    public abstract void dropGestureHandler(double d);

    @DoNotStrip
    @ReactMethod
    public abstract void flushOperations();

    @DoNotStrip
    @ReactMethod
    public abstract void handleClearJSResponder();

    @DoNotStrip
    @ReactMethod
    public abstract void handleSetJSResponder(double d, boolean z);

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean install();

    @DoNotStrip
    @ReactMethod
    public abstract void updateGestureHandler(double d, ReadableMap readableMap);

    public NativeRNGestureHandlerModuleSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @Nonnull
    public String getName() {
        return "RNGestureHandlerModule";
    }
}
