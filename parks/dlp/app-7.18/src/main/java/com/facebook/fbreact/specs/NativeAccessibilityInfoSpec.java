package com.facebook.fbreact.specs;

import com.facebook.proguard.annotations.DoNotStrip;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import javax.annotation.Nonnull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes3.dex */
public abstract class NativeAccessibilityInfoSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "AccessibilityInfo";

    @DoNotStrip
    @ReactMethod
    public abstract void announceForAccessibility(String str);

    @DoNotStrip
    @ReactMethod
    public void getRecommendedTimeoutMillis(double d, Callback callback) {
    }

    @DoNotStrip
    @ReactMethod
    public void isAccessibilityServiceEnabled(Callback callback) {
    }

    @DoNotStrip
    @ReactMethod
    public void isGrayscaleEnabled(Callback callback) {
    }

    @DoNotStrip
    @ReactMethod
    public void isHighTextContrastEnabled(Callback callback) {
    }

    @DoNotStrip
    @ReactMethod
    public void isInvertColorsEnabled(Callback callback) {
    }

    @DoNotStrip
    @ReactMethod
    public abstract void isReduceMotionEnabled(Callback callback);

    @DoNotStrip
    @ReactMethod
    public abstract void isTouchExplorationEnabled(Callback callback);

    @DoNotStrip
    @ReactMethod
    public abstract void setAccessibilityFocus(double d);

    public NativeAccessibilityInfoSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @Override // com.facebook.react.bridge.NativeModule
    @Nonnull
    public String getName() {
        return "AccessibilityInfo";
    }
}
