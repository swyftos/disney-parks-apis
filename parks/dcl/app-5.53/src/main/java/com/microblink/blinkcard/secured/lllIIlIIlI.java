package com.microblink.blinkcard.secured;

import com.microblink.blinkcard.hardware.camera.Camera1Frame;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class lllIIlIIlI implements IIIIIllIlI {
    public final /* synthetic */ int IlIllIlIIl;
    public final /* synthetic */ lllllIlIll IllIIIIllI;
    public final /* synthetic */ int IllIIIllII;
    public final /* synthetic */ IlllIIIllI lIlIIIIlIl;
    public final /* synthetic */ int llIIIlllll;
    public final /* synthetic */ IIllllIIlI llIIlIlIIl;

    public lllIIlIIlI(IlllIIIllI illlIIIllI, IIllllIIlI iIllllIIlI, int i, int i2, int i3, lllllIlIll lllllilill) {
        this.lIlIIIIlIl = illlIIIllI;
        this.llIIlIlIIl = iIllllIIlI;
        this.IlIllIlIIl = i;
        this.IllIIIllII = i2;
        this.llIIIlllll = i3;
        this.IllIIIIllI = lllllilill;
    }

    @Override // com.microblink.blinkcard.secured.IIIIIllIlI
    public final llllllIllI llIIlIlIIl() {
        IIllllIIlI iIllllIIlI = this.llIIlIlIIl;
        int i = this.IlIllIlIIl;
        int i2 = this.IllIIIllII;
        int i3 = this.llIIIlllll;
        IlllIIIllI illlIIIllI = this.lIlIIIIlIl;
        lllllIlIll lllllilill = this.IllIIIIllI;
        ((lIllIlllIl) iIllllIIlI).getClass();
        return new Camera1Frame(i, i2, i3, illlIIIllI, lllllilill);
    }
}
