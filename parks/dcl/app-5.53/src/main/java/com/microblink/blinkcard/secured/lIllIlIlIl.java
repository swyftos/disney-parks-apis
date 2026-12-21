package com.microblink.blinkcard.secured;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class lIllIlIlIl {
    public final int IlIllIlIIl;
    public final int llIIlIlIIl;

    public lIllIlIlIl(int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            throw new IllegalArgumentException("Width and mHeight must be larger than zero!");
        }
        this.llIIlIlIIl = i;
        this.IlIllIlIIl = i2;
    }
}
