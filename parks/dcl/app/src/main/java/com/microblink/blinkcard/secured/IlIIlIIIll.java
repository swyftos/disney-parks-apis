package com.microblink.blinkcard.secured;

import android.os.Handler;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
public final class IlIIlIIIll implements IIIIlIlIll {
    public final Handler llIIlIlIIl = new Handler();

    @Override // com.microblink.blinkcard.secured.IIIIlIlIll
    public final void llIIlIlIIl(Runnable runnable) {
        this.llIIlIlIIl.post(runnable);
    }

    @Override // com.microblink.blinkcard.secured.IIIIlIlIll
    public final Handler llIIlIlIIl() {
        return this.llIIlIlIIl;
    }
}
