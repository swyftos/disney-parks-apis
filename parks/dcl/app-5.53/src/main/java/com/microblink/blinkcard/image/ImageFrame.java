package com.microblink.blinkcard.image;

import android.graphics.RectF;
import com.microblink.blinkcard.hardware.orientation.Orientation;
import com.microblink.blinkcard.secured.llllllIllI;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class ImageFrame implements llllllIllI {
    public long IlIllIlIIl = 0;
    public final long IllIIIllII;
    public final boolean llIIIlllll;
    public final InputImage llIIlIlIIl;

    public ImageFrame(InputImage inputImage, boolean z, long j) {
        if (inputImage == null) {
            throw new NullPointerException("Image object cannot be null!");
        }
        this.llIIlIlIIl = inputImage;
        this.IllIIIllII = j;
        this.llIIIlllll = z;
    }

    private static native long nativeConstruct(long j, long j2, boolean z);

    private static native void nativeDestruct(long j);

    @Override // com.microblink.blinkcard.secured.llllllIllI
    public final void IlIllIlIIl() {
        nativeDestruct(this.IlIllIlIIl);
    }

    @Override // com.microblink.blinkcard.secured.llllllIllI
    public final long IllIIIIllI() {
        return this.IllIIIllII;
    }

    @Override // com.microblink.blinkcard.secured.llllllIllI
    public final void IllIIIllII() {
        throw new UnsupportedOperationException("Image frame should not be used in object pool.");
    }

    @Override // com.microblink.blinkcard.secured.llllllIllI
    public final double llIIIlllll() {
        return -1.0d;
    }

    @Override // com.microblink.blinkcard.secured.llllllIllI
    public final void llIIlIlIIl(RectF rectF) {
        throw new UnsupportedOperationException("ImageFrame's ROI is obtained from image object!");
    }

    @Override // com.microblink.blinkcard.secured.llllllIllI
    public final boolean llIIlIlIIl(long j) {
        long jNativeConstruct = nativeConstruct(this.llIIlIlIIl.llIIIlllll, j, this.llIIIlllll);
        this.IlIllIlIIl = jNativeConstruct;
        return jNativeConstruct != 0;
    }

    @Override // com.microblink.blinkcard.secured.llllllIllI
    public final long llIIlIlIIl() {
        return this.IlIllIlIIl;
    }

    @Override // com.microblink.blinkcard.secured.llllllIllI
    public final void llIIlIlIIl(Orientation orientation) {
        throw new UnsupportedOperationException("Orientation should be set to image object before creating Image frame");
    }
}
