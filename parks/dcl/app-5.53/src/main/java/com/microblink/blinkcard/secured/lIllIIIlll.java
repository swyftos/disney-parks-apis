package com.microblink.blinkcard.secured;

import android.content.Context;
import java.io.File;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class lIllIIIlll implements Runnable {
    public final /* synthetic */ String IlIllIlIIl;
    public final /* synthetic */ Context llIIlIlIIl;

    public lIllIIIlll(lllIIlllII llliilllii, Context context, String str) {
        this.llIIlIlIIl = context;
        this.IlIllIlIIl = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        new File(this.llIIlIlIIl.getFilesDir(), "microblink_intent_data/" + this.IlIllIlIIl).delete();
    }
}
