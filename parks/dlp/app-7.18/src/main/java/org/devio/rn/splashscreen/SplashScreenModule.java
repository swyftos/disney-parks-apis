package org.devio.rn.splashscreen;

import com.facebook.react.bridge.ReactApplicationContext;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes7.dex */
public class SplashScreenModule extends NativeSplashScreenSpec {
    public static final String NAME = "SplashScreen";

    @Override // org.devio.rn.splashscreen.NativeSplashScreenSpec
    public void addListener(String str) {
    }

    @Override // org.devio.rn.splashscreen.NativeSplashScreenSpec
    public void removeListeners(double d) {
    }

    public SplashScreenModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @Override // org.devio.rn.splashscreen.NativeSplashScreenSpec
    public void hide() {
        SplashScreen.hide(getCurrentActivity());
    }
}
