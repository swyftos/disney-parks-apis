package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract /* synthetic */ class m75 {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[z06.values().length];
        a = iArr;
        try {
            iArr[z06.CT_ERROR.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[z06.CT_WARNING.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}
