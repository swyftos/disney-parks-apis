package com.microblink.blinkcard.hardware.camera;

import android.graphics.RectF;
import com.microblink.blinkcard.secured.IlIIlIIIII;
import com.microblink.blinkcard.secured.IlllIIIllI;
import com.microblink.blinkcard.secured.lIIIIIlIlI;
import com.microblink.blinkcard.secured.lllllIlIll;
import com.microblink.blinkcard.util.Log;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class Camera1Frame extends lIIIIIlIlI {
    public double IlIllIlllI;
    public IlllIIIllI lllIIIlIlI;
    public lllllIlIll lllIlIlIIl;

    public Camera1Frame(int i, int i2, int i3, IlllIIIllI illlIIIllI, lllllIlIll lllllilill) {
        super(i, i2, i3);
        this.IlIllIlllI = -1.0d;
        this.lllIlIlIIl = lllllilill;
        this.lllIIIlIlI = illlIIIllI;
    }

    private static native long initializeNativeCamera1Frame(long j, int i, int i2, byte[] bArr, boolean z, boolean z2, int i3, float f, float f2, float f3, float f4);

    private static native double nativeGetCamera1FrameQuality(long j);

    private static native void terminateNativeCamera1Frame(long j);

    private static native void updateNativeCamera1Frame(long j, int i, int i2, byte[] bArr, boolean z, boolean z2, int i3, float f, float f2, float f3, float f4);

    @Override // com.microblink.blinkcard.secured.llllllIllI
    public final void IlIllIlIIl() {
        IlllIIIllI illlIIIllI = this.lllIIIlIlI;
        if (illlIIIllI != null) {
            IlIIlIIIII ilIIlIIIII = illlIIIllI.llIIlIlIIl;
            synchronized (ilIIlIIIII) {
                try {
                    Log.v(this, "Finalizing frame ID: {}", Long.valueOf(this.lIIIIIllll));
                    lllllIlIll lllllilill = this.lllIlIlIIl;
                    if (lllllilill != null) {
                        lllllilill.llIIlIlIIl(this);
                    }
                    this.lIlIIIIlIl = null;
                    this.IIlIIIllIl = null;
                    int i = ilIIlIIIII.llIIIlllll;
                    if (i < ilIIlIIIII.llIIlIlIIl) {
                        int i2 = i + 1;
                        ilIIlIIIII.llIIIlllll = i2;
                        ilIIlIIIII.IllIIIllII[i2] = this;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // com.microblink.blinkcard.secured.lIIIIIlIlI, com.microblink.blinkcard.secured.llllllIllI
    public final void IllIIIllII() {
        this.lIlIIIIlIl = null;
        this.IIlIIIllIl = null;
        this.IlIllIlllI = -1.0d;
    }

    public final void lIlIIIIlIl() {
        Log.v(this, "Disposing frame ID: {}", Long.valueOf(this.lIIIIIllll));
        this.llIIlIlIIl = null;
        this.lIlIIIIlIl = null;
        this.IIlIIIllIl = null;
        terminateNativeCamera1Frame(this.llIIlIIlll);
        this.llIIlIIlll = 0L;
        this.lllIlIlIIl = null;
        this.lllIIIlIlI = null;
    }

    @Override // com.microblink.blinkcard.secured.llllllIllI
    public final double llIIIlllll() {
        if (this.IlIllIlllI < 0.0d) {
            long j = this.llIIlIIlll;
            if (j == 0) {
                throw new IllegalStateException("Prior calling getFrameQuality make sure you have initialized native part of frame");
            }
            this.IlIllIlllI = nativeGetCamera1FrameQuality(j);
        }
        return this.IlIllIlllI;
    }

    @Override // com.microblink.blinkcard.secured.llllllIllI
    public final boolean llIIlIlIIl(long j) {
        long j2 = this.llIIlIIlll;
        if (j2 != 0) {
            int i = this.IlIllIlIIl;
            int i2 = this.IllIIIllII;
            byte[] bArr = this.llIIlIlIIl;
            boolean z = this.llIIIlllll;
            boolean z2 = this.IllIIIIllI;
            int iIntValue = this.IIlIIIllIl.intValue();
            RectF rectF = this.lIlIIIIlIl;
            updateNativeCamera1Frame(j2, i, i2, bArr, z, z2, iIntValue, rectF.left, rectF.top, rectF.width(), this.lIlIIIIlIl.height());
            return true;
        }
        int i3 = this.IlIllIlIIl;
        int i4 = this.IllIIIllII;
        byte[] bArr2 = this.llIIlIlIIl;
        boolean z3 = this.llIIIlllll;
        boolean z4 = this.IllIIIIllI;
        int iIntValue2 = this.IIlIIIllIl.intValue();
        RectF rectF2 = this.lIlIIIIlIl;
        long jInitializeNativeCamera1Frame = initializeNativeCamera1Frame(j, i3, i4, bArr2, z3, z4, iIntValue2, rectF2.left, rectF2.top, rectF2.width(), this.lIlIIIIlIl.height());
        this.llIIlIIlll = jInitializeNativeCamera1Frame;
        return jInitializeNativeCamera1Frame != 0;
    }
}
