package com.microblink.blinkcard.secured;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class lIIllllIII {
    public final IIIIIllIlI IlIllIlIIl;
    public final llllllIllI[] IllIIIllII;
    public int llIIIlllll = -1;
    public final int llIIlIlIIl;

    public lIIllllIII(IIIIIllIlI iIIIIllIlI, int i) {
        this.IlIllIlIIl = iIIIIllIlI;
        this.IllIIIllII = new llllllIllI[i];
        this.llIIlIlIIl = i - 1;
    }

    public synchronized llllllIllI llIIlIlIIl() {
        llllllIllI llllllilliLlIIlIlIIl;
        try {
            int i = this.llIIIlllll;
            if (i == -1) {
                llllllilliLlIIlIlIIl = this.IlIllIlIIl.llIIlIlIIl();
            } else {
                llllllIllI llllllilli = this.IllIIIllII[i];
                this.llIIIlllll = i - 1;
                llllllilliLlIIlIlIIl = llllllilli;
            }
            llllllilliLlIIlIlIIl.IllIIIllII();
        } catch (Throwable th) {
            throw th;
        }
        return llllllilliLlIIlIlIIl;
    }
}
