package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract /* synthetic */ class bm5 {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[k46.values().length];
        try {
            iArr[k46.NONE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[k46.REMOTE_SPECS.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[k46.REMOTE_SPECS_HOSTS_ONLY.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        a = iArr;
    }
}
