package com.microblink.blinkcard.view.recognition;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class lllIIIlIlI implements Runnable {
    public final /* synthetic */ IlIllIlllI IlIllIlIIl;
    public final /* synthetic */ String llIIlIlIIl;

    public lllIIIlIlI(IlIllIlllI ilIllIlllI, String str) {
        this.IlIllIlIIl = ilIllIlllI;
        this.llIIlIlIIl = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RecognizerRunnerView.llIIlIlIIl(this.IlIllIlIIl.llIIlIlIIl, this.llIIlIlIIl);
    }
}
