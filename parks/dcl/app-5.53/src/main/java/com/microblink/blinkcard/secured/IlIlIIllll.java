package com.microblink.blinkcard.secured;

import com.microblink.blinkcard.hardware.accelerometer.ShakeCallback;
import com.microblink.blinkcard.util.Log;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class IlIlIIllll implements ShakeCallback {
    public final /* synthetic */ IIlIlIIlll llIIlIlIIl;

    public IlIlIIllll(IIlIlIIlll iIlIlIIlll) {
        this.llIIlIlIIl = iIlIlIIlll;
    }

    @Override // com.microblink.blinkcard.hardware.accelerometer.ShakeCallback
    public final void onShakingStarted() {
        Log.v(this, "Shaking started", new Object[0]);
        this.llIIlIlIIl.IllIIlIIII.onShakingStarted();
        this.llIIlIlIIl.lllIlIlIIl.onShakingStarted();
    }

    @Override // com.microblink.blinkcard.hardware.accelerometer.ShakeCallback
    public final void onShakingStopped() {
        Log.v(this, "Shaking stopped", new Object[0]);
        this.llIIlIlIIl.IllIIlIIII.onShakingStopped();
        this.llIIlIlIIl.lllIlIlIIl.onShakingStopped();
        IIlIlIIlll iIlIlIIlll = this.llIIlIlIIl;
        lIIIIIllIl liiiiillil = iIlIlIIlll.IlIllIlIIl;
        if (liiiiillil == null || !liiiiillil.lllIIIlIlI) {
            return;
        }
        iIlIlIIlll.lIIIIIllll();
    }
}
