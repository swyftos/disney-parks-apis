package com.microblink.blinkcard.secured;

import android.media.Image;
import com.microblink.blinkcard.util.Log;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class IIIlllIIll {
    public final /* synthetic */ lIlIIlIlll llIIlIlIIl;

    public IIIlllIIll(lIlIIlIlll liliililll) {
        this.llIIlIlIIl = liliililll;
    }

    public final void llIIlIlIIl(Image image) {
        image.close();
        int iDecrementAndGet = this.llIIlIlIIl.IllIIIIllI.decrementAndGet();
        Log.v(this, "[close] Active images: {}", Integer.valueOf(iDecrementAndGet));
        if (iDecrementAndGet != 0 || !this.llIIlIlIIl.lIlIIIIlIl.get()) {
            this.llIIlIlIIl.llIIIlllll.IllIIIllII();
        } else {
            Log.i(this, "Closing image reader", new Object[0]);
            this.llIIlIlIIl.llIIlIlIIl();
        }
    }
}
