package com.microblink.blinkcard.image;

import android.graphics.Rect;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class InputImage {
    public Integer IlIllIlIIl;
    public final boolean IllIIIIllI;
    public Rect IllIIIllII;
    public Object lIlIIIIlIl;
    public long llIIIlllll;
    public Integer llIIlIlIIl;

    public InputImage(long j, boolean z) {
        this.llIIIlllll = j;
        this.IllIIIIllI = z;
    }

    private static native void nativeDestruct(long j);

    private static native int nativeGetHeight(long j);

    private static native void nativeGetRoi(long j, int[] iArr);

    private static native int nativeGetWidth(long j);

    private static native Image nativeToImage(long j);

    public final Rect IlIllIlIIl() {
        long j = this.llIIIlllll;
        if (j == 0) {
            throw new IllegalStateException("Cannot use disposed image!");
        }
        if (this.IllIIIllII == null) {
            int[] iArr = new int[4];
            nativeGetRoi(j, iArr);
            this.IllIIIllII = new Rect(iArr[0], iArr[1], iArr[2], iArr[3]);
        }
        return this.IllIIIllII;
    }

    public final int IllIIIllII() {
        long j = this.llIIIlllll;
        if (j == 0) {
            throw new IllegalStateException("Cannot use disposed image!");
        }
        if (this.llIIlIlIIl == null) {
            this.llIIlIlIIl = Integer.valueOf(nativeGetWidth(j));
        }
        return this.llIIlIlIIl.intValue();
    }

    public final void finalize() throws Throwable {
        super.finalize();
        long j = this.llIIIlllll;
        if (j != 0 && this.IllIIIIllI) {
            nativeDestruct(j);
        }
        this.llIIIlllll = 0L;
    }

    public final Image llIIIlllll() {
        long j = this.llIIIlllll;
        if (j != 0) {
            return nativeToImage(j);
        }
        throw new IllegalStateException("Cannot use disposed image!");
    }

    public final int llIIlIlIIl() {
        long j = this.llIIIlllll;
        if (j == 0) {
            throw new IllegalStateException("Cannot use disposed image!");
        }
        if (this.IlIllIlIIl == null) {
            this.IlIllIlIIl = Integer.valueOf(nativeGetHeight(j));
        }
        return this.IlIllIlIIl.intValue();
    }
}
