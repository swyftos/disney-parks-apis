package com.microblink.blinkcard.secured;

import android.graphics.Bitmap;
import android.graphics.RectF;
import com.microblink.blinkcard.hardware.camera.memory.BitmapCameraFrame;
import com.microblink.blinkcard.hardware.orientation.Orientation;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Instrumented
public final class lIlllIlIlI implements llllllIllI {
    public final BitmapCameraFrame IlIllIlIIl;
    public final lIllIIlIIl llIIlIlIIl;

    public lIlllIlIlI(lIllIIlIIl lilliiliil) {
        this.llIIlIlIIl = lilliiliil;
        byte[] bArr = lilliiliil.llIIlIlIIl;
        Bitmap bitmapDecodeByteArray = BitmapFactoryInstrumentation.decodeByteArray(bArr, 0, bArr.length);
        if (bitmapDecodeByteArray == null) {
            throw new RuntimeException("Failed to decode photo data!");
        }
        this.IlIllIlIIl = new BitmapCameraFrame(bitmapDecodeByteArray, lilliiliil.lIIIIIllll, true);
    }

    @Override // com.microblink.blinkcard.secured.llllllIllI
    public final void IlIllIlIIl() {
        this.IlIllIlIIl.IlIllIlIIl();
        this.llIIlIlIIl.IlIllIlIIl();
    }

    @Override // com.microblink.blinkcard.secured.llllllIllI
    public final long IllIIIIllI() {
        return this.llIIlIlIIl.lIIIIIllll;
    }

    @Override // com.microblink.blinkcard.secured.llllllIllI
    public final void IllIIIllII() {
    }

    @Override // com.microblink.blinkcard.secured.llllllIllI
    public final double llIIIlllll() {
        this.IlIllIlIIl.getClass();
        return -1.0d;
    }

    @Override // com.microblink.blinkcard.secured.llllllIllI
    public final void llIIlIlIIl(RectF rectF) {
        this.IlIllIlIIl.IllIIIllII = rectF;
        IlllllIIll.llIIlIlIIl(rectF);
    }

    @Override // com.microblink.blinkcard.secured.llllllIllI
    public final boolean llIIlIlIIl(long j) {
        return this.IlIllIlIIl.llIIlIlIIl(j);
    }

    @Override // com.microblink.blinkcard.secured.llllllIllI
    public final long llIIlIlIIl() {
        return this.IlIllIlIIl.IlIllIlIIl;
    }

    @Override // com.microblink.blinkcard.secured.llllllIllI
    public final void llIIlIlIIl(Orientation orientation) {
        this.IlIllIlIIl.lIlIIIIlIl = orientation;
    }
}
