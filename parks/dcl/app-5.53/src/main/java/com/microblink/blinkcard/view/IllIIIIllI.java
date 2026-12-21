package com.microblink.blinkcard.view;

import com.microblink.blinkcard.util.Log;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class IllIIIIllI {
    public final /* synthetic */ BaseCameraView llIIlIlIIl;

    public IllIIIIllI(BaseCameraView baseCameraView) {
        this.llIIlIlIIl = baseCameraView;
    }

    public final void IlIllIlIIl() {
        this.llIIlIlIIl.IIlIIIllIl();
        this.llIIlIlIIl.IlllIIIllI = false;
        BaseCameraView baseCameraView = this.llIIlIlIIl;
        if (baseCameraView.llIIlIlIIl != null) {
            baseCameraView.llIIlIlIIl(new llIIIlllll(this));
        }
    }

    public final void llIIlIlIIl(Throwable th) {
        Log.e(this.llIIlIlIIl, th, "Exception caught on camera startup", new Object[0]);
        this.llIIlIlIIl.IlllIIIllI = false;
        BaseCameraView baseCameraView = this.llIIlIlIIl;
        baseCameraView.IlIllIlIIl = true;
        baseCameraView.IlIlIlIIlI.post(new llIIlIlIIl(this, th));
    }

    public final void llIIlIlIIl() {
        this.llIIlIlIIl.llIIlIIlll();
        this.llIIlIlIIl.IlllIIIllI = true;
        BaseCameraView baseCameraView = this.llIIlIlIIl;
        if (baseCameraView.llIIlIlIIl != null) {
            baseCameraView.llIIlIlIIl(new IlIllIlIIl(this));
        }
    }

    public final void llIIlIlIIl(int i, int i2) {
        this.llIIlIlIIl.IlIlIlIIlI.post(new IllIIIllII(this, i, i2));
    }
}
