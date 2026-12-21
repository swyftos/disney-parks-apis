package com.microblink.blinkcard.secured;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class IllIllIlll {
    public final int IlIllIlIIl;
    public final int llIIlIlIIl;

    public IllIllIlll(int i, int i2) {
        this.llIIlIlIIl = i;
        this.IlIllIlIIl = i2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof IllIllIlll)) {
            return false;
        }
        IllIllIlll illIllIlll = (IllIllIlll) obj;
        return this.llIIlIlIIl == illIllIlll.llIIlIlIIl && this.IlIllIlIIl == illIllIlll.IlIllIlIIl;
    }

    public final int hashCode() {
        return (this.llIIlIlIIl * 32713) + this.IlIllIlIIl;
    }
}
