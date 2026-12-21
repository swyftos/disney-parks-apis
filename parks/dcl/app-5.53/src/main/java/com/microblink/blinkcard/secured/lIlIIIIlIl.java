package com.microblink.blinkcard.secured;

import android.graphics.Rect;
import android.hardware.Camera;
import com.microblink.blinkcard.hardware.camera.AutofocusListener;
import com.microblink.blinkcard.util.Log;
import java.util.ArrayList;
import java.util.Timer;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class lIlIIIIlIl implements llllIIIllI {
    public volatile boolean IllIIIllII;
    public llIIllllIl lIIIIIllll;
    public AutofocusListener llIIlIIlll;
    public Camera llIIlIlIIl;
    public volatile boolean IlIllIlIIl = false;
    public Timer llIIIlllll = null;
    public volatile boolean IllIIIIllI = false;
    public int lIlIIIIlIl = 0;
    public Rect[] IIlIIIllIl = null;
    public volatile int lllIIIlIlI = 0;
    public final llIIIlllll IlIllIlllI = new llIIIlllll(this);

    public lIlIIIIlIl(AutofocusListener autofocusListener, llIIllllIl lliillllil) {
        this.llIIlIIlll = autofocusListener;
        this.lIIIIIllll = lliillllil;
        if (lliillllil.llIIlIlIIl == null) {
            throw new IllegalArgumentException("Device manager needs to have device lists loaded");
        }
    }

    @Override // com.microblink.blinkcard.secured.llllIIIllI
    public final void IIlIIIllIl() {
        this.IllIIIIllI = false;
    }

    @Override // com.microblink.blinkcard.secured.llllIIIllI
    public final boolean IlIllIlIIl() {
        return this.IlIllIlIIl;
    }

    @Override // com.microblink.blinkcard.secured.llllIIIllI
    public final void IllIIIIllI() {
        llIIlIlIIl(false);
    }

    @Override // com.microblink.blinkcard.secured.llllIIIllI
    public final void IllIIIllII() {
        if (this.llIIlIlIIl == null || !this.IllIIIllII) {
            return;
        }
        try {
            this.llIIlIlIIl.cancelAutoFocus();
        } catch (RuntimeException e) {
            Log.w(this, e, "There has been error in cancelling autofocus cycle. This probably a bug in device", new Object[0]);
        }
        this.IllIIIllII = false;
        this.lllIIIlIlI--;
    }

    @Override // com.microblink.blinkcard.secured.llllIIIllI
    public final void dispose() {
        this.llIIlIlIIl = null;
        Timer timer = this.llIIIlllll;
        if (timer != null) {
            timer.cancel();
        }
        this.llIIIlllll = null;
        this.llIIlIIlll = null;
        this.IIlIIIllIl = null;
        this.lIIIIIllll = null;
    }

    @Override // com.microblink.blinkcard.secured.llllIIIllI
    public final void lIIIIIllll() {
        Log.v(this, "invalidating focus", new Object[0]);
        this.IlIllIlIIl = false;
        Timer timer = this.llIIIlllll;
        if (timer != null) {
            timer.cancel();
        }
        this.llIIIlllll = null;
    }

    @Override // com.microblink.blinkcard.secured.llllIIIllI
    public final boolean lIlIIIIlIl() {
        return false;
    }

    @Override // com.microblink.blinkcard.secured.llllIIIllI
    public final void llIIIlllll() {
        this.IllIIIIllI = true;
        this.IlIllIlIIl = false;
    }

    @Override // com.microblink.blinkcard.secured.llllIIIllI
    public final boolean llIIlIIlll() {
        return this.IllIIIllII;
    }

    @Override // com.microblink.blinkcard.secured.llllIIIllI
    public final boolean llIIlIlIIl() {
        return true;
    }

    @Override // com.microblink.blinkcard.secured.llllIIIllI
    public final void llIIlIlIIl(Camera camera) {
        this.llIIlIlIIl = camera;
        this.IllIIIllII = false;
        Timer timer = this.llIIIlllll;
        if (timer != null) {
            timer.cancel();
            this.llIIIlllll = null;
        }
    }

    @Override // com.microblink.blinkcard.secured.llllIIIllI
    public final void llIIlIlIIl(boolean z) {
        if (this.llIIlIlIIl == null || this.IllIIIIllI) {
            return;
        }
        if (!this.IlIllIlIIl || z) {
            if (this.IllIIIllII) {
                Log.v(this, "Autofocus is in progress...", new Object[0]);
                return;
            }
            try {
                this.IllIIIllII = true;
                Timer timer = this.llIIIlllll;
                if (timer != null) {
                    timer.cancel();
                    this.llIIIlllll = null;
                }
                Log.d(this, "requesting autofocus...", new Object[0]);
                this.lllIIIlIlI++;
                Log.i(this, "Requests count: {}", Integer.valueOf(this.lllIIIlIlI));
                AutofocusListener autofocusListener = this.llIIlIIlll;
                if (autofocusListener != null) {
                    autofocusListener.onAutofocusStarted(this.IIlIIIllIl);
                }
                this.llIIlIlIIl.autoFocus(this.IlIllIlllI);
                Log.d(this, "request issued", new Object[0]);
            } catch (RuntimeException e) {
                Log.w(this, e, "Autofocus call failed!", new Object[0]);
                this.IlIllIlllI.onAutoFocus(false, this.llIIlIlIIl);
            }
        }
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
                    this.IIlIIIllIl = rectArr;
                    lIIIIIllll();
                    llIIlIlIIl(false);
                    return;
                } catch (RuntimeException unused) {
                    Log.e(this, "Failed to apply new camera parameters!", new Object[0]);
                    return;
                }
            } catch (RuntimeException e) {
                Log.w(this, e, "Failed to get camera parameters. Cannot set metering areas!", new Object[0]);
                return;
            }
        }
        Log.w(this, "Cannot set focus area, camera is null", new Object[0]);
    }
}
