package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract /* synthetic */ class b14 {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[uf3.values().length];
        a = iArr;
        try {
            iArr[uf3.ERROR.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[uf3.WARNING.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            a[uf3.INFO.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
