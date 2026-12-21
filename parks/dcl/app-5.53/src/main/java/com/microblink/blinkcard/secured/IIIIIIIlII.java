package com.microblink.blinkcard.secured;

import android.content.Context;
import java.io.File;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class IIIIIIIlII implements Runnable {
    public final /* synthetic */ boolean IlIllIlIIl;
    public final /* synthetic */ String IllIIIllII;
    public final /* synthetic */ lllIIlllII llIIIlllll;
    public final /* synthetic */ Context llIIlIlIIl;

    public IIIIIIIlII(lllIIlllII llliilllii, Context context, boolean z, String str) {
        this.llIIIlllll = llliilllii;
        this.llIIlIlIIl = context;
        this.IlIllIlIIl = z;
        this.IllIIIllII = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        File file = new File(this.llIIlIlIIl.getFilesDir(), "microblink_intent_data");
        if (!this.IlIllIlIIl) {
            File file2 = new File(file, this.IllIIIllII);
            if (file2.exists()) {
                file2.delete();
                return;
            }
            return;
        }
        for (File file3 : file.listFiles()) {
            if (!this.llIIIlllll.IlIllIlIIl.containsKey(file3.getName())) {
                file3.delete();
            }
        }
    }
}
