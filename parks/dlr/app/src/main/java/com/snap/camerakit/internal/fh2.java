package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract /* synthetic */ class fh2 {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[qa4.values().length];
        try {
            iArr[qa4.CHAIN.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[qa4.COMBINE_LATEST.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        a = iArr;
    }
}
