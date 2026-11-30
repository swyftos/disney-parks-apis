package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract /* synthetic */ class cg1 {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[ha2.values().length];
        a = iArr;
        try {
            iArr[ha2.HEADER.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[ha2.BODY.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}
