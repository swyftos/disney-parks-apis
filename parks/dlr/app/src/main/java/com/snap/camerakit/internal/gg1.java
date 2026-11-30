package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract /* synthetic */ class gg1 {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[com.snap.camerakit.c.a.b.values().length];
        try {
            iArr[com.snap.camerakit.c.a.b.NEVER.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[com.snap.camerakit.c.a.b.ALWAYS.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[com.snap.camerakit.c.a.b.WHEN_DISMISSED_OR_MISSING.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        a = iArr;
    }
}
