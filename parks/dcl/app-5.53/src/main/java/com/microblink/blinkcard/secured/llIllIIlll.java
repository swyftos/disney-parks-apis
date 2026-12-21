package com.microblink.blinkcard.secured;

import com.microblink.blinkcard.hardware.accelerometer.ShakeCallback;
import com.microblink.blinkcard.util.Log;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class llIllIIlll implements ShakeCallback {
    public final /* synthetic */ lllllIlIll llIIlIlIIl;

    public llIllIIlll(lllllIlIll lllllilill) {
        this.llIIlIlIIl = lllllilill;
    }

    public final void IlIllIlIIl() {
        llllIIIllI lllliiilli = this.llIIlIlIIl.lIIIIIlIlI;
        if (lllliiilli != null) {
            lllliiilli.IIlIIIllIl();
            if (!lllliiilli.lIlIIIIlIl() || this.llIIlIlIIl.IIlIIIllIl.lllIIIlIlI) {
                lllliiilli.lIIIIIllll();
            }
            lllliiilli.llIIlIlIIl(false);
        }
    }

    public final /* synthetic */ void llIIlIlIIl() {
        llllIIIllI lllliiilli = this.llIIlIlIIl.lIIIIIlIlI;
        if (lllliiilli != null) {
            lllliiilli.llIIIlllll();
        }
    }

    @Override // com.microblink.blinkcard.hardware.accelerometer.ShakeCallback
    public final void onShakingStarted() {
        lllllIlIll lllllilill = this.llIIlIlIIl;
        Log.v(this, "shaking started, this = {}, focus manager: {}, camera queue: {}", this, lllllilill.lIIIIIlIlI, lllllilill.lllllIlIll);
        lllllIlIll lllllilill2 = this.llIIlIlIIl;
        if (lllllilill2.lIIIIIlIlI != null) {
            lllllilill2.lllllIlIll.llIIlIlIIl(new Runnable() { // from class: com.microblink.blinkcard.secured.llIllIIlll$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.llIIlIlIIl();
                }
            });
        }
        ShakeCallback shakeCallback = this.llIIlIlIIl.lIIIIIllll;
        if (shakeCallback != null) {
            shakeCallback.onShakingStarted();
        }
        ShakeCallback shakeCallback2 = this.llIIlIlIIl.lllIIIlIlI;
        if (shakeCallback2 != null) {
            shakeCallback2.onShakingStarted();
        }
    }

    @Override // com.microblink.blinkcard.hardware.accelerometer.ShakeCallback
    public final void onShakingStopped() {
        lllllIlIll lllllilill = this.llIIlIlIIl;
        Log.v(this, "shaking stopped, this = {}, focus manager: {}, camera queue: {}", this, lllllilill.lIIIIIlIlI, lllllilill.lllllIlIll);
        lllllIlIll lllllilill2 = this.llIIlIlIIl;
        if (lllllilill2.lIIIIIlIlI != null) {
            lllllilill2.lllllIlIll.llIIlIlIIl(new Runnable() { // from class: com.microblink.blinkcard.secured.llIllIIlll$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.IlIllIlIIl();
                }
            });
        }
        ShakeCallback shakeCallback = this.llIIlIlIIl.lIIIIIllll;
        if (shakeCallback != null) {
            shakeCallback.onShakingStopped();
        }
        ShakeCallback shakeCallback2 = this.llIIlIlIIl.lllIIIlIlI;
        if (shakeCallback2 != null) {
            shakeCallback2.onShakingStopped();
        }
    }
}
