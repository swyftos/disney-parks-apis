package com.microblink.blinkcard.view.recognition;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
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
