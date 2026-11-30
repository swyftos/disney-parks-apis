package com.microblink.blinkcard.secured;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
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
