package com.microblink.blinkcard.secured;

import android.hardware.Camera;
import com.microblink.blinkcard.hardware.camera.AutofocusListener;
import com.microblink.blinkcard.util.Log;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class lIIlIIllII implements Camera.AutoFocusMoveCallback {
    public final /* synthetic */ IIllIlIlII llIIlIlIIl;

    public lIIlIIllII(IIllIlIlII iIllIlIlII) {
        this.llIIlIlIIl = iIllIlIlII;
    }

    @Override // android.hardware.Camera.AutoFocusMoveCallback
    public final void onAutoFocusMoving(boolean z, Camera camera) {
        Log.d(this.llIIlIlIIl, "Autofocus move callback start: {}", Boolean.valueOf(z));
        IIllIlIlII iIllIlIlII = this.llIIlIlIIl;
        iIllIlIlII.IllIIIllII = z;
        AutofocusListener autofocusListener = iIllIlIlII.IlIllIlIIl;
        if (autofocusListener != null) {
            if (z) {
                autofocusListener.onAutofocusStarted(iIllIlIlII.llIIIlllll);
                this.llIIlIlIIl.lIlIIIIlIl = false;
            } else {
                autofocusListener.onAutofocusStopped(iIllIlIlII.llIIIlllll);
                this.llIIlIlIIl.lIlIIIIlIl = true;
            }
        }
    }
}
