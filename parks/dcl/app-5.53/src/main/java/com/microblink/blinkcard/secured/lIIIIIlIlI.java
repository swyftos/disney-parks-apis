package com.microblink.blinkcard.secured;

import android.graphics.RectF;
import com.microblink.blinkcard.hardware.orientation.Orientation;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public abstract class lIIIIIlIlI implements llllllIllI {
    public Orientation IIlIIIllIl;
    public final int IlIllIlIIl;
    public boolean IllIIIIllI;
    public final int IllIIIllII;
    public long lIIIIIllll;
    public RectF lIlIIIIlIl;
    public boolean llIIIlllll;
    public long llIIlIIlll = 0;
    public byte[] llIIlIlIIl;

    public lIIIIIlIlI(int i, int i2, int i3) {
        this.llIIlIlIIl = null;
        this.IlIllIlIIl = i;
        this.IllIIIllII = i2;
        if (i3 > 0) {
            this.llIIlIlIIl = new byte[i3];
        }
    }

    @Override // com.microblink.blinkcard.secured.llllllIllI
    public final long IllIIIIllI() {
        return this.lIIIIIllll;
    }

    @Override // com.microblink.blinkcard.secured.llllllIllI
    public void IllIIIllII() {
        this.lIlIIIIlIl = null;
        this.IIlIIIllIl = null;
    }

    @Override // com.microblink.blinkcard.secured.llllllIllI
    public final void llIIlIlIIl(RectF rectF) {
        this.lIlIIIIlIl = rectF;
        IlllllIIll.llIIlIlIIl(rectF);
    }

    @Override // com.microblink.blinkcard.secured.llllllIllI
    public final void llIIlIlIIl(Orientation orientation) {
        this.IIlIIIllIl = orientation;
    }

    @Override // com.microblink.blinkcard.secured.llllllIllI
    public long llIIlIlIIl() {
        return this.llIIlIIlll;
    }
}
