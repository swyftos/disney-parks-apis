package com.microblink.blinkcard.secured;

import android.content.Context;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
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
