package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract /* synthetic */ class xi1 {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[g32.values().length];
        a = iArr;
        try {
            iArr[g32.READY.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[g32.DONE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}
