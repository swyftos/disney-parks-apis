package com.microblink.blinkcard.secured;

import java.util.HashMap;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class lllIIlllII {
    public static volatile lllIIlllII IllIIIllII;
    public final HashMap IlIllIlIIl = new HashMap();
    public final llIlIlllll llIIlIlIIl;

    public lllIIlllII() {
        this.llIIlIlIIl = null;
        llIlIlllll llililllll = new llIlIlllll("IntentDataIO");
        this.llIIlIlIIl = llililllll;
        llililllll.start();
    }

    public static lllIIlllII llIIlIlIIl() {
        if (IllIIIllII == null) {
            synchronized (lllIIlllII.class) {
                try {
                    if (IllIIIllII == null) {
                        IllIIIllII = new lllIIlllII();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return IllIIIllII;
    }
}
