package com.microblink.blinkcard.secured;

import java.util.TimerTask;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
public final class llIIlIlIIl extends TimerTask {
    public final /* synthetic */ IlIllIlIIl IlIllIlIIl;
    public final float[] llIIlIlIIl = {0.0f, 0.0f, 0.0f};

    public llIIlIlIIl(IlIllIlIIl ilIllIlIIl) {
        this.IlIllIlIIl = ilIllIlIIl;
    }

    public final /* synthetic */ void llIIlIlIIl() {
        this.IlIllIlIIl.llIIlIlIIl(this.llIIlIlIIl);
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        this.IlIllIlIIl.lIIIIIllll.post(new Runnable() { // from class: com.microblink.blinkcard.secured.llIIlIlIIl$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.llIIlIlIIl();
            }
        });
    }
}
