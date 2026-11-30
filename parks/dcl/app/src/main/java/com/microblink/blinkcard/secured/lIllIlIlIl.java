package com.microblink.blinkcard.secured;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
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
