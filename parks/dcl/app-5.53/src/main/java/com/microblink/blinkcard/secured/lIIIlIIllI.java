package com.microblink.blinkcard.secured;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class lIIIlIIllI implements lIIlIllIll {
    public final /* synthetic */ IIlIlIIlll llIIlIlIIl;

    public lIIIlIIllI(IIlIlIIlll iIlIlIIlll) {
        this.llIIlIlIIl = iIlIlIIlll;
    }

    @Override // com.microblink.blinkcard.secured.lIIlIllIll
    public final boolean IlIllIlIIl() {
        IlIllIlIIl ilIllIlIIl = this.llIIlIlIIl.llIIlIlIIl;
        return ilIllIlIIl == null || ilIllIlIIl.IllIIIllII.get();
    }

    @Override // com.microblink.blinkcard.secured.lIIlIllIll
    public final void IllIIIllII() {
        IIlIlIIlll iIlIlIIlll = this.llIIlIlIIl;
        int i = iIlIlIIlll.IIIIIIIIII.llIIlIIlll;
        if (i == 4 || i == 3) {
            return;
        }
        iIlIlIIlll.llIIlIlIIl(iIlIlIIlll.IlIIlllIIl);
    }

    @Override // com.microblink.blinkcard.secured.lIIlIllIll
    public final boolean canReceiveFrame() {
        IlllllIIIl illlllIIIl = this.llIIlIlIIl.lllIIIlIlI;
        return illlllIIIl != null && illlllIIIl.canReceiveFrame();
    }

    @Override // com.microblink.blinkcard.secured.lIIlIllIll
    public final void llIIlIlIIl(IlIllIlllI ilIllIlllI) {
        IlllllIIIl illlllIIIl = this.llIIlIlIIl.lllIIIlIlI;
        if (illlllIIIl != null) {
            illlllIIIl.onCameraFrame(ilIllIlllI);
        }
    }

    @Override // com.microblink.blinkcard.secured.lIIlIllIll
    public final boolean llIIlIlIIl() {
        int i = this.llIIlIlIIl.llIIlIIlll.IllIIIllII;
        return i == 4 || i == 2;
    }
}
