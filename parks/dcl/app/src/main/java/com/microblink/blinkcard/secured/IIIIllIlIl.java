package com.microblink.blinkcard.secured;

import android.content.Context;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
public final class IIIIllIlIl implements Runnable {
    public final /* synthetic */ IllIlIIIll IlIllIlIIl;
    public final /* synthetic */ Context llIIlIlIIl;

    public IIIIllIlIl(IllIlIIIll illIlIIIll, Context context) {
        this.IlIllIlIIl = illIlIIIll;
        this.llIIlIlIIl = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.IlIllIlIIl.llIIlIlIIl(this.llIIlIlIIl, true);
        } catch (Exception unused) {
        }
    }
}
