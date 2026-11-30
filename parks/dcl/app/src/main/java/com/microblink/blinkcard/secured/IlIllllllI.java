package com.microblink.blinkcard.secured;

import com.microblink.blinkcard.hardware.orientation.Orientation;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class IlIllllllI {
    public static final /* synthetic */ int[] llIIlIlIIl;

    static {
        int[] iArr = new int[Orientation.values().length];
        llIIlIlIIl = iArr;
        try {
            iArr[Orientation.ORIENTATION_PORTRAIT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            llIIlIlIIl[Orientation.ORIENTATION_PORTRAIT_UPSIDE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            llIIlIlIIl[Orientation.ORIENTATION_LANDSCAPE_LEFT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            llIIlIlIIl[Orientation.ORIENTATION_LANDSCAPE_RIGHT.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            llIIlIlIIl[Orientation.ORIENTATION_UNKNOWN.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
    }
}
