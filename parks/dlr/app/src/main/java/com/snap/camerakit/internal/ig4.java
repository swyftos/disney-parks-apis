package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract /* synthetic */ class ig4 {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[sv3.values().length];
        a = iArr;
        try {
            iArr[sv3.MISSING.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[sv3.ERROR.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            a[sv3.DROP.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            a[sv3.LATEST.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
    }
}
