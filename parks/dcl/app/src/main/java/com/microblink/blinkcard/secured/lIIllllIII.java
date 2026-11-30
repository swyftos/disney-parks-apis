package com.microblink.blinkcard.secured;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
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
