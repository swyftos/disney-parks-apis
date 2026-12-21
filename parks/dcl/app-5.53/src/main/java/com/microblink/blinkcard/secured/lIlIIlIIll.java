package com.microblink.blinkcard.secured;

import android.hardware.camera2.CameraCaptureSession;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class lIlIIlIIll extends llllIIIIIl {
    public final /* synthetic */ IIlIlIIlll llIIlIlIIl;

    public lIlIIlIIll(IIlIlIIlll iIlIlIIlll) {
        this.llIIlIlIIl = iIlIlIIlll;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
        IIlIlIIlll iIlIlIIlll = this.llIIlIlIIl;
        iIlIlIIlll.lIIIIIlIlI = null;
        iIlIlIIlll.IIIIIIIIII.llIIlIlIIl();
        IIlIlIIlll iIlIlIIlll2 = this.llIIlIlIIl;
        iIlIlIIlll2.IlIIIIIlll = false;
        iIlIlIIlll2.lllIIlIIlI = false;
        iIlIlIIlll2.IlIllIlllI.llIIlIlIIl(new RuntimeException("Failed to configure camera capture session"));
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onConfigured(CameraCaptureSession cameraCaptureSession) {
        IIlIlIIlll iIlIlIIlll = this.llIIlIlIIl;
        if (iIlIlIIlll.IlllIIIllI) {
            return;
        }
        iIlIlIIlll.lIIIIIlIlI = cameraCaptureSession;
        iIlIlIIlll.IlIIIIIlll = false;
        iIlIlIIlll.lllIIlIIlI = true;
        iIlIlIIlll.lIllIIlIIl();
    }
}
