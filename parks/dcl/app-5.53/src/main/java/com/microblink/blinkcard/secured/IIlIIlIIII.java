package com.microblink.blinkcard.secured;

import com.microblink.blinkcard.util.Log;
import com.microblink.blinkcard.view.OnSizeChangedListener;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class IIlIIlIIII implements OnSizeChangedListener {
    public final /* synthetic */ com.microblink.blinkcard.view.viewfinder.quadview.llIIlIlIIl llIIlIlIIl;

    public IIlIIlIIII(com.microblink.blinkcard.view.viewfinder.quadview.llIIlIlIIl lliililiil) {
        this.llIIlIlIIl = lliililiil;
    }

    @Override // com.microblink.blinkcard.view.OnSizeChangedListener
    public final void onSizeChanged(int i, int i2) {
        if (IlllllIIll.llIIlIlIIl(this.llIIlIlIIl.IllIIIIllI)) {
            this.llIIlIlIIl.IlIllIlIIl = ((double) i2) / ((double) i);
        } else {
            this.llIIlIlIIl.IlIllIlIIl = ((double) i) / ((double) i2);
        }
        com.microblink.blinkcard.view.viewfinder.quadview.llIIlIlIIl lliililiil = this.llIIlIlIIl;
        Log.i(lliililiil, "Card quad view aspect ratio: {}", Double.valueOf(lliililiil.IlIllIlIIl));
        com.microblink.blinkcard.view.viewfinder.quadview.llIIlIlIIl lliililiil2 = this.llIIlIlIIl;
        double[] dArr = lliililiil2.llIIIlllll;
        double d = (1.0d - dArr[0]) * 0.63060747663d;
        double d2 = lliililiil2.IlIllIlIIl;
        dArr[1] = 1.0d - (d / d2);
        double[] dArr2 = lliililiil2.IllIIIllII;
        dArr2[0] = 1.0d - (((1.0d - dArr2[1]) * d2) * 0.63060747663d);
        lliililiil2.llIIlIlIIl();
    }
}
