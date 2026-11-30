package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract /* synthetic */ class tw5 {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[bt3.values().length];
        a = iArr;
        try {
            iArr[bt3.IDLE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[bt3.CONNECTING.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            a[bt3.READY.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            a[bt3.TRANSIENT_FAILURE.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            a[bt3.SHUTDOWN.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
    }
}
