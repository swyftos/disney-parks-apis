package com.snap.camerakit.internal;

import com.snap.camerakit.ImageProcessor;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract /* synthetic */ class pv {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[ImageProcessor.c.f.values().length];
        try {
            iArr[ImageProcessor.c.f.PREVIEW.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ImageProcessor.c.f.RECORDING.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[ImageProcessor.c.f.SNAPSHOT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        a = iArr;
    }
}
