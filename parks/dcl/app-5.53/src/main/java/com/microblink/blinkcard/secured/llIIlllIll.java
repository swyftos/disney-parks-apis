package com.microblink.blinkcard.secured;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class llIIlllIll implements Runnable {
    public final /* synthetic */ com.microblink.blinkcard.view.surface.IllIIIllII llIIlIlIIl;

    public llIIlllIll(com.microblink.blinkcard.view.surface.IllIIIllII illIIIllII) {
        this.llIIlIlIIl = illIIIllII;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.llIIlIlIIl.requestLayout();
    }
}
