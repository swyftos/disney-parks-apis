package com.microblink.blinkcard.secured;

import com.microblink.blinkcard.hardware.camera.Camera2Frame;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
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
