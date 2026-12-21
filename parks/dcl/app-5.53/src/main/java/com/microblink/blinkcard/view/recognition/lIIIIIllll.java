package com.microblink.blinkcard.view.recognition;

import com.microblink.blinkcard.view.BaseCameraView;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class lIIIIIllll implements Runnable {
    public final /* synthetic */ IlIllIlllI IlIllIlIIl;
    public final /* synthetic */ Throwable llIIlIlIIl;

    public lIIIIIllll(IlIllIlllI ilIllIlllI, Throwable th) {
        this.IlIllIlIIl = ilIllIlllI;
        this.llIIlIlIIl = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ((BaseCameraView) this.IlIllIlIIl.llIIlIlIIl).llIIlIlIIl.onError(this.llIIlIlIIl);
    }
}
