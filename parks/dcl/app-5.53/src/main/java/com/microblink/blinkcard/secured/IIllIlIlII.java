package com.microblink.blinkcard.secured;

import android.graphics.Rect;
import android.hardware.Camera;
import com.microblink.blinkcard.hardware.camera.AutofocusListener;
import com.microblink.blinkcard.util.Log;
import java.util.ArrayList;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class IIllIlIlII implements llllIIIllI {
    public final boolean IIlIIIllIl;
    public AutofocusListener IlIllIlIIl;
    public llIIllllIl llIIlIIlll;
    public Camera llIIlIlIIl;
    public boolean IllIIIllII = false;
    public Rect[] llIIIlllll = null;
    public boolean IllIIIIllI = false;
    public boolean lIlIIIIlIl = false;

    public IIllIlIlII(AutofocusListener autofocusListener, llIIllllIl lliillllil, boolean z) {
        this.IlIllIlIIl = autofocusListener;
        this.llIIlIIlll = lliillllil;
        if (lliillllil.llIIlIlIIl == null) {
            throw new IllegalArgumentException("Device manager needs to have device lists loaded");
        }
        this.IIlIIIllIl = z;
    }

    @Override // com.microblink.blinkcard.secured.llllIIIllI
    public final void IIlIIIllIl() {
    }

    @Override // com.microblink.blinkcard.secured.llllIIIllI
    public final boolean IlIllIlIIl() {
        return this.lIlIIIIlIl;
    }

    @Override // com.microblink.blinkcard.secured.llllIIIllI
    public final void IllIIIIllI() {
    }

    @Override // com.microblink.blinkcard.secured.llllIIIllI
    public final void IllIIIllII() {
        Camera camera = this.llIIlIlIIl;
        if (camera == null || !this.IllIIIIllI) {
            return;
        }
        try {
            camera.cancelAutoFocus();
            Camera.Parameters parameters = this.llIIlIlIIl.getParameters();
            parameters.setFocusMode("continuous-picture");
            this.llIIlIlIIl.setParameters(parameters);
        } catch (RuntimeException e) {
            Log.w(this, e, "Failed to resume continuous autofocus because attempt to modify camera parameters failed or because autofocus cancelling has failed.", new Object[0]);
        }
    }

    @Override // com.microblink.blinkcard.secured.llllIIIllI
    public final void dispose() {
        this.llIIlIlIIl = null;
        this.IlIllIlIIl = null;
        this.llIIIlllll = null;
        this.llIIlIIlll = null;
    }

    @Override // com.microblink.blinkcard.secured.llllIIIllI
    public final void lIIIIIllll() {
        this.lIlIIIIlIl = false;
    }

    @Override // com.microblink.blinkcard.secured.llllIIIllI
    public final boolean lIlIIIIlIl() {
        return true;
    }

    @Override // com.microblink.blinkcard.secured.llllIIIllI
    public final void llIIIlllll() {
    }

    @Override // com.microblink.blinkcard.secured.llllIIIllI
    public final boolean llIIlIIlll() {
        Log.v(this, "Focus in progress: {}, full autofocus in progress: {}", Boolean.valueOf(this.IllIIIllII), Boolean.valueOf(this.IllIIIIllI));
        return this.IllIIIllII || this.IllIIIIllI;
    }

    @Override // com.microblink.blinkcard.secured.llllIIIllI
    public final boolean llIIlIlIIl() {
        return true;
    }

    @Override // com.microblink.blinkcard.secured.llllIIIllI
    public final void llIIlIlIIl(boolean z) {
        if ((!z && this.lIlIIIIlIl) || this.IllIIIIllI || this.llIIlIlIIl == null) {
            return;
        }
        Log.v(this, "Performing full autofocus cycle", new Object[0]);
        try {
            lIlIllIIlI lililliili = new lIlIllIIlI(this.llIIlIlIIl);
            if (this.IIlIIIllIl) {
                lililliili.llIIlIlIIl(lIlIllIIlI.llIIIlllll);
            } else {
                lililliili.llIIlIlIIl(lIlIllIIlI.IllIIIIllI);
            }
            try {
                this.llIIlIlIIl.setParameters(lililliili.llIIlIlIIl);
            } catch (RuntimeException e) {
                Log.w(this, e, "Failed to transfer camera into autofocus mode from continuous autofocus. Focus may fail! This is a device issue!", new Object[0]);
            }
            AutofocusListener autofocusListener = this.IlIllIlIIl;
            if (autofocusListener != null) {
                autofocusListener.onAutofocusStarted(this.llIIIlllll);
            }
            this.IllIIIIllI = true;
            this.IllIIIllII = true;
            try {
                this.llIIlIlIIl.autoFocus(new lIllllIlll(this));
            } catch (RuntimeException e2) {
                Log.w(this, e2, "A runtime exception occurred while attempting to perform autofocus", new Object[0]);
                this.IllIIIIllI = false;
                this.IllIIIllII = false;
                this.lIlIIIIlIl = false;
                AutofocusListener autofocusListener2 = this.IlIllIlIIl;
                if (autofocusListener2 != null) {
                    autofocusListener2.onAutofocusStopped(this.llIIIlllll);
                }
                Camera camera = this.llIIlIlIIl;
                if (camera != null) {
                    try {
                        Camera.Parameters parameters = camera.getParameters();
                        parameters.setFocusMode("continuous-picture");
                        this.llIIlIlIIl.setParameters(parameters);
                    } catch (RuntimeException e3) {
                        Log.w(this, e3, "Failed to transfer camera back into continuous autofocus mode! This is a device issue!", new Object[0]);
                    }
                }
            }
        } catch (RuntimeException e4) {
            Log.w(this, e4, "Failed to obtain parameters from camera! Cannot perform autofocus cycle.", new Object[0]);
        }
    }

    @Override // com.microblink.blinkcard.secured.llllIIIllI
    public final void llIIlIlIIl(Camera camera) {
        if (camera == null) {
            return;
        }
        this.llIIlIlIIl = camera;
        camera.setAutoFocusMoveCallback(new lIIlIIllII(this));
    }

    @Override // com.microblink.blinkcard.secured.llllIIIllI
    public final void llIIlIlIIl(Rect[] rectArr) {
        Camera camera = this.llIIlIlIIl;
        if (camera != null) {
            try {
                Camera.Parameters parameters = camera.getParameters();
                if (rectArr == null) {
                    parameters.setMeteringAreas(null);
                    parameters.setFocusAreas(null);
                } else {
                    ArrayList arrayList = new ArrayList();
                    for (int i = 0; i < parameters.getMaxNumFocusAreas() && i < rectArr.length; i++) {
                        Log.d(this, "Adding focus area {}", rectArr[i]);
                        arrayList.add(new Camera.Area(rectArr[i], 1000));
                    }
                    ArrayList arrayList2 = new ArrayList();
                    for (int i2 = 0; i2 < parameters.getMaxNumMeteringAreas() && i2 < rectArr.length; i2++) {
                        Log.d(this, "Adding metering area {}", rectArr[i2]);
                        arrayList2.add(new Camera.Area(rectArr[i2], 1000));
                    }
                    parameters.setMeteringAreas(arrayList2);
                    parameters.setFocusAreas(arrayList);
                }
                try {
                    this.llIIlIlIIl.setParameters(parameters);
                    this.llIIIlllll = rectArr;
                    return;
                } catch (RuntimeException unused) {
                    Log.e(this, "Failed to apply new camera parameters!", new Object[0]);
                    return;
                }
            } catch (RuntimeException e) {
                Log.w(this, e, "Failed to obtain camera paremeters. Cannot set metering areas!", new Object[0]);
                return;
            }
        }
        Log.w(this, "Cannot set focus area, camera is null", new Object[0]);
    }
}
