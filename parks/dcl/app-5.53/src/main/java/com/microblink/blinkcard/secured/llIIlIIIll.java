package com.microblink.blinkcard.secured;

import android.hardware.Camera;
import com.microblink.blinkcard.util.Log;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class llIIlIIIll implements Camera.PictureCallback {
    public final /* synthetic */ lllllIlIll IlIllIlIIl;
    public long llIIlIlIIl = 3000000;

    public llIIlIIIll(lllllIlIll lllllilill) {
        this.IlIllIlIIl = lllllilill;
    }

    public final void llIIlIlIIl(lIllIIlIIl lilliiliil) {
        llllIIIllI lllliiilli = this.IlIllIlIIl.lIIIIIlIlI;
        if (lllliiilli != null) {
            lllliiilli.IIlIIIllIl();
            lllliiilli.IllIIIIllI();
        }
        this.IlIllIlIIl.lIlIIIIlIl = true;
        this.IlIllIlIIl.IlIlIlIIlI = 1;
        IlllllIIIl illlllIIIl = this.IlIllIlIIl.IllIIIllII;
        if (illlllIIIl != null) {
            illlllIIIl.onHighResFrame(lilliiliil);
        }
        lilliiliil.IlIllIlIIl();
    }

    @Override // android.hardware.Camera.PictureCallback
    public final void onPictureTaken(byte[] bArr, Camera camera) {
        Log.i(this, "on picture taken", new Object[0]);
        if (bArr == null) {
            this.IlIllIlIIl.IlIlIlIIlI = 1;
            return;
        }
        this.IlIllIlIIl.lIlIIIIlIl = false;
        this.IlIllIlIIl.llIIlIlIIl.stopPreview();
        Camera.Size pictureSize = camera.getParameters().getPictureSize();
        final lIllIIlIIl lilliiliil = new lIllIIlIIl(pictureSize.width, pictureSize.height);
        lilliiliil.llIIIlllll = true;
        lilliiliil.IllIIIIllI = false;
        lilliiliil.llIIlIlIIl = bArr;
        long j = this.llIIlIlIIl;
        this.llIIlIlIIl = 1 + j;
        lilliiliil.lIIIIIllll = j;
        try {
            lllllIlIll lllllilill = this.IlIllIlIIl;
            lllllilill.llIIlIlIIl.setPreviewCallbackWithBuffer(lllllilill.IIIIIIIIII);
            this.IlIllIlIIl.llIIlIlIIl.startPreview();
            llIlIlllll llililllll = this.IlIllIlIIl.lllllIlIll;
            Runnable runnable = new Runnable() { // from class: com.microblink.blinkcard.secured.llIIlIIIll$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.llIIlIlIIl(lilliiliil);
                }
            };
            long j2 = this.IlIllIlIIl.llIIIlllll.IllIIIllII;
            llililllll.llIIIlllll();
            if (llililllll.IllIIIIllI.get()) {
                Log.w(llililllll, "Processing queue {} is exiting, unable to post job to it", llililllll.llIIIlllll);
            } else {
                llililllll.llIIlIlIIl.postDelayed(runnable, j2);
            }
        } catch (RuntimeException e) {
            Log.e(this, e, "Unable to restart camera preview", new Object[0]);
        }
    }
}
