package com.microblink.blinkcard.secured;

import android.media.Image;
import com.microblink.blinkcard.util.Log;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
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
