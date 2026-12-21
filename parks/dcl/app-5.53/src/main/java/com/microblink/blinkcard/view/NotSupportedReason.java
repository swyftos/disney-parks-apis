package com.microblink.blinkcard.view;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public enum NotSupportedReason {
    UNSUPPORTED_ANDROID_VERSION("Current Android version is not supported. SDK requires newer version of Android."),
    NO_CAMERA("Device does not have camera."),
    BLACKLISTED_DEVICE("Device is blacklisted."),
    INVALID_OR_MISSING_LICENSE("Entered license is invalid."),
    CUSTOM_UI_FORBIDDEN("Entered license does not allow using SDK outside of default provided activities."),
    UNSUPPORTED_PROCESSOR_ARCHITECTURE("Device CPU has incompatible architecture.");

    private final String llIIlIlIIl;

    NotSupportedReason(String str) {
        this.llIIlIlIIl = str;
    }

    public String getDescription() {
        return this.llIIlIlIIl;
    }
}
