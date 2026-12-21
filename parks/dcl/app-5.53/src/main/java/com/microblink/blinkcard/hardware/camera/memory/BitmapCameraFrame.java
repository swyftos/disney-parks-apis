package com.microblink.blinkcard.hardware.camera.memory;

import android.graphics.Bitmap;
import android.graphics.RectF;
import com.microblink.blinkcard.hardware.orientation.Orientation;
import com.microblink.blinkcard.secured.IlllllIIll;
import com.microblink.blinkcard.secured.llllllIllI;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class BitmapCameraFrame implements llllllIllI {
    public long IlIllIlIIl;
    public final boolean IllIIIIllI;
    public RectF IllIIIllII;
    public Orientation lIlIIIIlIl = Orientation.ORIENTATION_LANDSCAPE_RIGHT;
    public final long llIIIlllll;
    public Bitmap llIIlIlIIl;

    public BitmapCameraFrame(Bitmap bitmap, long j, boolean z) {
        if (bitmap == null) {
            throw new NullPointerException("Cannot use null bitmap!");
        }
        Bitmap.Config config = bitmap.getConfig();
        Bitmap.Config config2 = Bitmap.Config.ARGB_8888;
        if (config == config2) {
            this.llIIlIlIIl = bitmap;
        } else {
            Bitmap bitmapCopy = bitmap.copy(config2, false);
            this.llIIlIlIIl = bitmapCopy;
            if (bitmapCopy == null) {
                throw new UnsupportedOperationException("Provided bitmap is not in ARGB_8888 config, and automatic conversion into the ARGB_8888 is not supported by the device!");
            }
        }
        this.llIIIlllll = j;
        this.IllIIIIllI = z;
    }

    private static native long initializeNativeBitmapFrame(long j, Bitmap bitmap, int i, float f, float f2, float f3, float f4, boolean z);

    private static native void terminateNativeBitmapFrame(long j);

    private static native void updateNativeBitmapFrame(long j, Bitmap bitmap, int i, float f, float f2, float f3, float f4, boolean z);

    @Override // com.microblink.blinkcard.secured.llllllIllI
    public final void IlIllIlIIl() {
        terminateNativeBitmapFrame(this.IlIllIlIIl);
        this.IlIllIlIIl = 0L;
        this.llIIlIlIIl = null;
    }

    @Override // com.microblink.blinkcard.secured.llllllIllI
    public final long IllIIIIllI() {
        return this.llIIIlllll;
    }

    @Override // com.microblink.blinkcard.secured.llllllIllI
    public final void IllIIIllII() {
    }

    @Override // com.microblink.blinkcard.secured.llllllIllI
    public final double llIIIlllll() {
        return -1.0d;
    }

    @Override // com.microblink.blinkcard.secured.llllllIllI
    public final void llIIlIlIIl(RectF rectF) {
        this.IllIIIllII = rectF;
        IlllllIIll.llIIlIlIIl(rectF);
    }

    @Override // com.microblink.blinkcard.secured.llllllIllI
    public final boolean llIIlIlIIl(long j) {
        long j2 = this.IlIllIlIIl;
        if (j2 != 0) {
            Bitmap bitmap = this.llIIlIlIIl;
            int iIntValue = this.lIlIIIIlIl.intValue();
            RectF rectF = this.IllIIIllII;
            updateNativeBitmapFrame(j2, bitmap, iIntValue, rectF.left, rectF.top, rectF.width(), this.IllIIIllII.height(), this.IllIIIIllI);
        } else {
            Bitmap bitmap2 = this.llIIlIlIIl;
            int iIntValue2 = this.lIlIIIIlIl.intValue();
            RectF rectF2 = this.IllIIIllII;
            this.IlIllIlIIl = initializeNativeBitmapFrame(j, bitmap2, iIntValue2, rectF2.left, rectF2.top, rectF2.width(), this.IllIIIllII.height(), this.IllIIIIllI);
        }
        return this.IlIllIlIIl != 0;
    }

    @Override // com.microblink.blinkcard.secured.llllllIllI
    public final long llIIlIlIIl() {
        return this.IlIllIlIIl;
    }

    @Override // com.microblink.blinkcard.secured.llllllIllI
    public final void llIIlIlIIl(Orientation orientation) {
        this.lIlIIIIlIl = orientation;
    }
}
