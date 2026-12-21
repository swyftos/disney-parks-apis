package com.microblink.blinkcard.secured;

import com.microblink.blinkcard.hardware.camera.Camera2Frame;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class IlIIIIIlll implements IIIIIllIlI {
    public final /* synthetic */ IIIIIIIIII IlIllIlIIl;
    public final /* synthetic */ IIllllIIlI llIIlIlIIl;

    public IlIIIIIlll(IIIIIIIIII iiiiiiiiii, IIllllIIlI iIllllIIlI) {
        this.IlIllIlIIl = iiiiiiiiii;
        this.llIIlIlIIl = iIllllIIlI;
    }

    @Override // com.microblink.blinkcard.secured.IIIIIllIlI
    public final llllllIllI llIIlIlIIl() {
        IIllllIIlI iIllllIIlI = this.llIIlIlIIl;
        IIIIIIIIII iiiiiiiiii = this.IlIllIlIIl;
        ((lIllIlllIl) iIllllIIlI).getClass();
        return new Camera2Frame(iiiiiiiiii);
    }
}
