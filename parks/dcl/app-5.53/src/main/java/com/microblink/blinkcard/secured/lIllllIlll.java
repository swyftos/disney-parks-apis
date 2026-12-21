package com.microblink.blinkcard.secured;

import android.hardware.Camera;
import com.microblink.blinkcard.hardware.camera.AutofocusListener;
import com.microblink.blinkcard.util.Log;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class lIllllIlll implements Camera.AutoFocusCallback {
    public final /* synthetic */ IIllIlIlII llIIlIlIIl;

    public lIllllIlll(IIllIlIlII iIllIlIlII) {
        this.llIIlIlIIl = iIllIlIlII;
    }

    @Override // android.hardware.Camera.AutoFocusCallback
    public final void onAutoFocus(boolean z, Camera camera) {
        Log.v(this.llIIlIlIIl, "Full autofocus cycle completed with success: {}", Boolean.valueOf(z));
        IIllIlIlII iIllIlIlII = this.llIIlIlIIl;
        iIllIlIlII.IllIIIIllI = false;
        iIllIlIlII.IllIIIllII = false;
        llIIllllIl lliillllil = iIllIlIlII.llIIlIIlll;
        if (lliillllil != null) {
            lllllIIIlI llllliiiliIlIllIlIIl = lliillllil.IlIllIlIIl();
            if (llllliiiliIlIllIlIIl == null ? false : lliillllil.llIIlIlIIl(llllliiiliIlIllIlIIl.lllIIIlIlI)) {
                Log.i(this.llIIlIlIIl, "This is a device with untrusty focus. We will assume that focus has succeeded!", new Object[0]);
                z = true;
            }
        }
        IIllIlIlII iIllIlIlII2 = this.llIIlIlIIl;
        AutofocusListener autofocusListener = iIllIlIlII2.IlIllIlIIl;
        if (autofocusListener != null) {
            autofocusListener.onAutofocusStopped(iIllIlIlII2.llIIIlllll);
            IIllIlIlII iIllIlIlII3 = this.llIIlIlIIl;
            iIllIlIlII3.lIlIIIIlIl = z;
            if (!z) {
                iIllIlIlII3.IlIllIlIIl.onAutofocusFailed();
            }
        }
        if (this.llIIlIlIIl.llIIlIlIIl != null) {
            try {
                Camera.Parameters parameters = camera.getParameters();
                parameters.setFocusMode("continuous-picture");
                camera.setParameters(parameters);
            } catch (RuntimeException e) {
                Log.w(this.llIIlIlIIl, e, "Failed to transfer camera back into continuous autofocus mode! This is a device issue!", new Object[0]);
            }
        }
    }
}
