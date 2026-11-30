package com.microblink.blinkcard.secured;

import android.hardware.camera2.CameraCharacteristics;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
public abstract class lIllIIlllI extends lllIIlIIIl {
    public static final CameraCharacteristics.Key IlIllIlIIl;
    public static final CameraCharacteristics.Key llIIlIlIIl;

    static {
        IIlIIllIll.llIIlIlIIl("samsung.android.control.meteringAvailableMode", int[].class);
        llIIlIlIIl = IIlIIllIll.llIIlIlIIl("samsung.android.control.pafAvailableMode", Boolean.TYPE);
        IlIllIlIIl = IIlIIllIll.llIIlIlIIl("samsung.android.lens.info.availableOpticalStabilizationOperationMode", int[].class);
    }
}
