package com.microblink.blinkcard.secured;

import android.hardware.camera2.CameraCharacteristics;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public abstract class lIllIIlllI extends lllIIlIIIl {
    public static final CameraCharacteristics.Key IlIllIlIIl;
    public static final CameraCharacteristics.Key llIIlIlIIl;

    static {
        IIlIIllIll.llIIlIlIIl("samsung.android.control.meteringAvailableMode", int[].class);
        llIIlIlIIl = IIlIIllIll.llIIlIlIIl("samsung.android.control.pafAvailableMode", Boolean.TYPE);
        IlIllIlIIl = IIlIIllIll.llIIlIlIIl("samsung.android.lens.info.availableOpticalStabilizationOperationMode", int[].class);
    }
}
