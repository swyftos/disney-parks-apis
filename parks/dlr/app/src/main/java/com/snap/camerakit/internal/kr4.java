package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract /* synthetic */ class kr4 {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[br3.values().length];
        try {
            iArr[br3.NORMAL.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[br3.ROTATED_90.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[br3.ROTATED_180.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[br3.ROTATED_270.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        a = iArr;
    }
}
