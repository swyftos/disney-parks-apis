package com.microblink.blinkcard.secured;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
public final class IIIlIIlIll implements Runnable {
    public final /* synthetic */ com.microblink.blinkcard.view.surface.lIlIIIIlIl llIIlIlIIl;

    public IIIlIIlIll(com.microblink.blinkcard.view.surface.lIlIIIIlIl liliiiilil) {
        this.llIIlIlIIl = liliiiilil;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.llIIlIlIIl.requestLayout();
    }
}
