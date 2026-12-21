package com.microblink.blinkcard.secured;

import android.media.ImageReader;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class lIlIIlIlll {
    public final llIlIlllll IlIllIlIIl;
    public IIIIIIIIII IllIIIllII;
    public final lIIlIllIll llIIIlllll;
    public ImageReader llIIlIlIIl;
    public final AtomicInteger IllIIIIllI = new AtomicInteger(0);
    public AtomicBoolean lIlIIIIlIl = new AtomicBoolean(false);
    public long llIIlIIlll = 0;
    public final IllllIlIIl IIlIIIllIl = new IllllIlIIl(this);
    public final IIIlllIIll lIIIIIllll = new IIIlllIIll(this);

    public lIlIIlIlll(llIlIlllll llililllll, lIIlIllIll liilillill) {
        this.llIIIlllll = liilillill;
        this.IlIllIlIIl = llililllll;
    }

    public final void llIIlIlIIl() {
        ImageReader imageReader = this.llIIlIlIIl;
        if (imageReader != null) {
            imageReader.close();
            this.llIIlIlIIl = null;
        }
    }
}
