package com.snap.camerakit.internal;

import com.snap.camerakit.lenses.LensesComponent;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract /* synthetic */ class ko4 {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[LensesComponent.Processor.InputFrameRotationBehavior.values().length];
        try {
            iArr[LensesComponent.Processor.InputFrameRotationBehavior.USE_SCREEN_ORIENTATION.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[LensesComponent.Processor.InputFrameRotationBehavior.ASSUME_PORTRAIT_ORIENTATION.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        a = iArr;
    }
}
