package com.microblink.blinkcard.secured;

import android.media.Image;
import android.media.ImageReader;
import com.microblink.blinkcard.util.Log;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class IllllIlIIl implements ImageReader.OnImageAvailableListener {
    public final /* synthetic */ lIlIIlIlll llIIlIlIIl;

    public IllllIlIIl(lIlIIlIlll liliililll) {
        this.llIIlIlIIl = liliililll;
    }

    public final /* synthetic */ void llIIlIlIIl(IlIllIlllI ilIllIlllI) {
        if (this.llIIlIlIIl.llIIIlllll.canReceiveFrame()) {
            this.llIIlIlIIl.llIIIlllll.llIIlIlIIl(ilIllIlllI);
        } else {
            ilIllIlllI.IlIllIlIIl();
        }
    }

    @Override // android.media.ImageReader.OnImageAvailableListener
    public final void onImageAvailable(ImageReader imageReader) {
        Image imageAcquireNextImage;
        try {
            imageAcquireNextImage = imageReader.acquireNextImage();
            if (imageAcquireNextImage == null) {
                return;
            }
            try {
                Log.v(this, "[acquire] Active images: {}", Integer.valueOf(this.llIIlIlIIl.IllIIIIllI.incrementAndGet()));
                if (!this.llIIlIlIIl.llIIIlllll.canReceiveFrame()) {
                    this.llIIlIlIIl.lIIIIIllll.llIIlIlIIl(imageAcquireNextImage);
                    return;
                }
                final IlIllIlllI ilIllIlllI = (IlIllIlllI) this.llIIlIlIIl.IllIIIllII.llIIlIlIIl.llIIlIlIIl();
                lIlIIlIlll liliililll = this.llIIlIlIIl;
                IIIlllIIll iIIlllIIll = liliililll.lIIIIIllll;
                ilIllIlllI.llIIlIlIIl = imageAcquireNextImage;
                ilIllIlllI.IllIIIllII = iIIlllIIll;
                ilIllIlllI.llIIIlllll = liliililll.llIIIlllll.llIIlIlIIl();
                ilIllIlllI.IllIIIIllI = this.llIIlIlIIl.llIIIlllll.IlIllIlIIl();
                lIlIIlIlll liliililll2 = this.llIIlIlIIl;
                long j = liliililll2.llIIlIIlll;
                liliililll2.llIIlIIlll = 1 + j;
                ilIllIlllI.lllIIIlIlI = j;
                liliililll2.IlIllIlIIl.llIIlIlIIl(new Runnable() { // from class: com.microblink.blinkcard.secured.IllllIlIIl$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.llIIlIlIIl(ilIllIlllI);
                    }
                });
            } catch (Exception e) {
                e = e;
                Log.e(this, e, "Failed to acquire latest image!", new Object[0]);
                if (imageAcquireNextImage != null) {
                    this.llIIlIlIIl.lIIIIIllll.llIIlIlIIl(imageAcquireNextImage);
                }
            }
        } catch (Exception e2) {
            e = e2;
            imageAcquireNextImage = null;
        }
    }
}
