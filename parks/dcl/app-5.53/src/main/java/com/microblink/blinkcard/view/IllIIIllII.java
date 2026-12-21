package com.microblink.blinkcard.view;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class IllIIIllII implements Runnable {
    public final /* synthetic */ int IlIllIlIIl;
    public final /* synthetic */ IllIIIIllI IllIIIllII;
    public final /* synthetic */ int llIIlIlIIl;

    public IllIIIllII(IllIIIIllI illIIIIllI, int i, int i2) {
        this.IllIIIllII = illIIIIllI;
        this.llIIlIlIIl = i;
        this.IlIllIlIIl = i2;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [android.view.View, com.microblink.blinkcard.view.surface.ICameraView] */
    @Override // java.lang.Runnable
    public final void run() {
        ?? r0 = this.IllIIIllII.llIIlIlIIl.IllIIIIllI;
        if (r0 != 0) {
            r0.setPreviewSize(this.llIIlIlIIl, this.IlIllIlIIl);
        }
    }
}
