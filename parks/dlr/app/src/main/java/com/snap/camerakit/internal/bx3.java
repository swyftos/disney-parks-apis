package com.snap.camerakit.internal;

import com.looksery.sdk.touch.Touch;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract /* synthetic */ class bx3 {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[ux3.values().length];
        try {
            iArr[ux3.SCALE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ux3.PAN.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[ux3.TAP.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[ux3.DOUBLE_TAP.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        int[] iArr2 = new int[Touch.State.values().length];
        try {
            iArr2[Touch.State.BEGAN.ordinal()] = 1;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[Touch.State.ENDED.ordinal()] = 2;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr2[Touch.State.CANCELED.ordinal()] = 3;
        } catch (NoSuchFieldError unused7) {
        }
        a = iArr2;
    }
}
