package com.microblink.blinkcard.recognition;

import androidx.annotation.Keep;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public enum Right {
    /* JADX INFO: Fake field, exist only in values array */
    TIMESTAMP_USED(0, "licence key is time restricted"),
    PING_USED(1, "licence key requires regular network ping"),
    /* JADX INFO: Fake field, exist only in values array */
    ALLOW_MULTIPLE_APPS(3, "allow using license key in multiple applications"),
    IS_TRIAL(4, "license key is trial"),
    IS_ONLINE(6, "license key is online checked"),
    ALLOW_CUSTOM_UI(10, "allow custom camera overlay when using library"),
    ALLOW_REMOVE_DEMO_OVERLAY(11, "allow removing demo overlay from RecognizerRunnerView"),
    ALLOW_REMOVE_PRODUCTION_OVERLAY(12, "allow removing production overlay from camera"),
    /* JADX INFO: Fake field, exist only in values array */
    ALLOW_IMAGE_UPLOAD(13, "allow image upload after successful scanning"),
    ALLOW_PING_PROXY(14, "allow custom ping proxy url"),
    /* JADX INFO: Fake field, exist only in values array */
    RECOGNIZER_ALLOW_PING_PAYLOAD(221, "allow ping payload"),
    ALLOW_BALTAZAR_PROXY(990, "allow custom baltazar proxy url");

    private final String IlIllIlIIl;
    private final int llIIlIlIIl;

    Right(int i, String str) {
        this.llIIlIlIIl = i;
        this.IlIllIlIIl = str;
    }

    @Keep
    public static Right fromIntValue(int i) {
        for (Right right : values()) {
            if (right.llIIlIlIIl == i) {
                return right;
            }
        }
        return null;
    }

    public final int llIIlIlIIl() {
        return this.llIIlIlIIl;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.IlIllIlIIl;
    }
}
