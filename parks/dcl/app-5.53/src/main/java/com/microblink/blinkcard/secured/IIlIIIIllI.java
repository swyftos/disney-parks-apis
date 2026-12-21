package com.microblink.blinkcard.secured;

import android.hardware.camera2.CaptureRequest;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public abstract class IIlIIIIllI extends lllIIlIIIl {
    public static final CaptureRequest.Key IlIllIlIIl;
    public static final CaptureRequest.Key llIIlIlIIl;

    static {
        Class cls = Integer.TYPE;
        IIlIIllIll.IlIllIlIIl("samsung.android.control.meteringMode", cls);
        llIIlIlIIl = IIlIIllIll.IlIllIlIIl("samsung.android.control.pafMode", cls);
        IlIllIlIIl = IIlIIllIll.IlIllIlIIl("samsung.android.lens.opticalStabilizationOperationMode", cls);
    }
}
