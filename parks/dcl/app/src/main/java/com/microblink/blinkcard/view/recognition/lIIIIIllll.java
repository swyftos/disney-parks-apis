package com.microblink.blinkcard.view.recognition;

import com.microblink.blinkcard.view.BaseCameraView;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
public final class lIIIIIllll implements Runnable {
    public final /* synthetic */ IlIllIlllI IlIllIlIIl;
    public final /* synthetic */ Throwable llIIlIlIIl;

    public lIIIIIllll(IlIllIlllI ilIllIlllI, Throwable th) {
        this.IlIllIlIIl = ilIllIlllI;
        this.llIIlIlIIl = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ((BaseCameraView) this.IlIllIlIIl.llIIlIlIIl).llIIlIlIIl.onError(this.llIIlIlIIl);
    }
}
