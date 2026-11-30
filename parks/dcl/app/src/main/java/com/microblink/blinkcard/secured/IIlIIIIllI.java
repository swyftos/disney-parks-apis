package com.microblink.blinkcard.secured;

import android.hardware.camera2.CaptureRequest;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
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
