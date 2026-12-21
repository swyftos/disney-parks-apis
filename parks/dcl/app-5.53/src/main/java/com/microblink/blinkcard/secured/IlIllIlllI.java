package com.microblink.blinkcard.secured;

import android.graphics.RectF;
import android.media.Image;
import com.microblink.blinkcard.hardware.orientation.Orientation;
import com.microblink.blinkcard.util.Log;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public abstract class IlIllIlllI implements llllllIllI {
    public final IIIIIIIIII IlIllIlIIl;
    public boolean IllIIIIllI;
    public IIIlllIIll IllIIIllII;
    public Orientation lIIIIIllll;
    public RectF lIlIIIIlIl;
    public boolean llIIIlllll;
    public Image llIIlIlIIl;
    public long lllIIIlIlI;
    public long llIIlIIlll = 0;
    public double IIlIIIllIl = -1.0d;

    public IlIllIlllI(IIIIIIIIII iiiiiiiiii) {
        this.IlIllIlIIl = iiiiiiiiii;
    }

    public abstract double IlIllIlIIl(long j);

    @Override // com.microblink.blinkcard.secured.llllllIllI
    public final void IlIllIlIIl() {
        lIIllllIII liilllliii = this.IlIllIlIIl.llIIlIlIIl;
        synchronized (liilllliii) {
            try {
                Log.v(this, "Finalizing frame ID: {}", Long.valueOf(this.lllIIIlIlI));
                Image image = this.llIIlIlIIl;
                if (image != null) {
                    this.IllIIIllII.llIIlIlIIl(image);
                    this.IllIIIllII = null;
                }
                int i = liilllliii.llIIIlllll;
                if (i < liilllliii.llIIlIlIIl) {
                    int i2 = i + 1;
                    liilllliii.llIIIlllll = i2;
                    liilllliii.IllIIIllII[i2] = this;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract void IlIllIlIIl(long j, int i, int i2, boolean z, boolean z2, int i3, float f, float f2, float f3, float f4, ByteBuffer byteBuffer, int i4, int i5, ByteBuffer byteBuffer2, int i6, int i7, ByteBuffer byteBuffer3, int i8, int i9);

    @Override // com.microblink.blinkcard.secured.llllllIllI
    public final long IllIIIIllI() {
        return this.lllIIIlIlI;
    }

    @Override // com.microblink.blinkcard.secured.llllllIllI
    public final void IllIIIllII() {
        this.llIIlIlIIl = null;
        this.IllIIIllII = null;
        this.lIlIIIIlIl = null;
        this.lIIIIIllll = null;
        this.IIlIIIllIl = -1.0d;
    }

    public abstract void IllIIIllII(long j);

    public final void finalize() throws Throwable {
        Log.v(this, "Disposing frame ID: {}", Long.valueOf(this.lllIIIlIlI));
        IllIIIllII(this.llIIlIIlll);
        this.llIIlIIlll = 0L;
        super.finalize();
    }

    @Override // com.microblink.blinkcard.secured.llllllIllI
    public final double llIIIlllll() {
        if (this.IIlIIIllIl < 0.0d) {
            long j = this.llIIlIIlll;
            if (j == 0) {
                throw new IllegalStateException("Prior calling getFrameQuality make sure you have initialized native part of frame");
            }
            this.IIlIIIllIl = IlIllIlIIl(j);
        }
        return this.IIlIIIllIl;
    }

    public abstract long llIIlIlIIl(long j, int i, int i2, boolean z, boolean z2, int i3, float f, float f2, float f3, float f4, ByteBuffer byteBuffer, int i4, int i5, ByteBuffer byteBuffer2, int i6, int i7, ByteBuffer byteBuffer3, int i8, int i9);

    @Override // com.microblink.blinkcard.secured.llllllIllI
    public final void llIIlIlIIl(RectF rectF) {
        this.lIlIIIIlIl = rectF;
        IlllllIIll.llIIlIlIIl(rectF);
    }

    @Override // com.microblink.blinkcard.secured.llllllIllI
    public final void llIIlIlIIl(Orientation orientation) {
        this.lIIIIIllll = orientation;
    }

    @Override // com.microblink.blinkcard.secured.llllllIllI
    public final boolean llIIlIlIIl(long j) {
        long j2 = this.llIIlIIlll;
        if (j2 != 0) {
            int width = this.llIIlIlIIl.getWidth();
            int height = this.llIIlIlIIl.getHeight();
            boolean z = this.llIIIlllll;
            boolean z2 = this.IllIIIIllI;
            int iIntValue = this.lIIIIIllll.intValue();
            RectF rectF = this.lIlIIIIlIl;
            IlIllIlIIl(j2, width, height, z, z2, iIntValue, rectF.left, rectF.top, rectF.width(), this.lIlIIIIlIl.height(), this.llIIlIlIIl.getPlanes()[0].getBuffer(), this.llIIlIlIIl.getPlanes()[0].getRowStride(), this.llIIlIlIIl.getPlanes()[0].getPixelStride(), this.llIIlIlIIl.getPlanes()[1].getBuffer(), this.llIIlIlIIl.getPlanes()[1].getRowStride(), this.llIIlIlIIl.getPlanes()[1].getPixelStride(), this.llIIlIlIIl.getPlanes()[2].getBuffer(), this.llIIlIlIIl.getPlanes()[2].getRowStride(), this.llIIlIlIIl.getPlanes()[2].getPixelStride());
            return true;
        }
        int width2 = this.llIIlIlIIl.getWidth();
        int height2 = this.llIIlIlIIl.getHeight();
        boolean z3 = this.llIIIlllll;
        boolean z4 = this.IllIIIIllI;
        int iIntValue2 = this.lIIIIIllll.intValue();
        RectF rectF2 = this.lIlIIIIlIl;
        long jLlIIlIlIIl = llIIlIlIIl(j, width2, height2, z3, z4, iIntValue2, rectF2.left, rectF2.top, rectF2.width(), this.lIlIIIIlIl.height(), this.llIIlIlIIl.getPlanes()[0].getBuffer(), this.llIIlIlIIl.getPlanes()[0].getRowStride(), this.llIIlIlIIl.getPlanes()[0].getPixelStride(), this.llIIlIlIIl.getPlanes()[1].getBuffer(), this.llIIlIlIIl.getPlanes()[1].getRowStride(), this.llIIlIlIIl.getPlanes()[1].getPixelStride(), this.llIIlIlIIl.getPlanes()[2].getBuffer(), this.llIIlIlIIl.getPlanes()[2].getRowStride(), this.llIIlIlIIl.getPlanes()[2].getPixelStride());
        this.llIIlIIlll = jLlIIlIlIIl;
        return jLlIIlIlIIl != 0;
    }

    @Override // com.microblink.blinkcard.secured.llllllIllI
    public final long llIIlIlIIl() {
        return this.llIIlIIlll;
    }
}
