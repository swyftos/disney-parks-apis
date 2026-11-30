package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract /* synthetic */ class gv5 {
    public static final /* synthetic */ int[] a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[c56.values().length];
        b = iArr;
        try {
            iArr[c56.PLAINTEXT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            b[c56.TLS.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        int[] iArr2 = new int[nc4.values().length];
        a = iArr2;
        try {
            iArr2[nc4.TLS.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            a[nc4.PLAINTEXT.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
    }
}
