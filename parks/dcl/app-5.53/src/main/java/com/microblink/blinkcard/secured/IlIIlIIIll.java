package com.microblink.blinkcard.secured;

import android.os.Handler;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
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
