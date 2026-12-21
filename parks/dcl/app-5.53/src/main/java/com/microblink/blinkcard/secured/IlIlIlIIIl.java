package com.microblink.blinkcard.secured;

import android.animation.ValueAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.microblink.blinkcard.geometry.QuadrangleEvaluator;
import com.microblink.blinkcard.util.Log;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class IlIlIlIIIl implements Runnable {
    public final /* synthetic */ IIlIIllIII llIIlIlIIl;

    public IlIlIlIIIl(IIlIIllIII iIlIIllIII) {
        this.llIIlIlIIl = iIlIIllIII;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Log.d(this.llIIlIlIIl, "Starting quad animation", new Object[0]);
        ValueAnimator valueAnimator = this.llIIlIlIIl.llIIlIIIll;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        IIlIIllIII iIlIIllIII = this.llIIlIlIIl;
        QuadrangleEvaluator quadrangleEvaluator = new QuadrangleEvaluator();
        IIlIIllIII iIlIIllIII2 = this.llIIlIlIIl;
        iIlIIllIII.llIIlIIIll = ValueAnimator.ofObject(quadrangleEvaluator, iIlIIllIII2.lllIIIlIlI, iIlIIllIII2.IlIllIlllI);
        IIlIIllIII iIlIIllIII3 = this.llIIlIlIIl;
        iIlIIllIII3.llIIlIIIll.setDuration(iIlIIllIII3.lIIIIIllll);
        this.llIIlIlIIl.llIIlIIIll.setInterpolator(new AccelerateDecelerateInterpolator());
        IIlIIllIII iIlIIllIII4 = this.llIIlIlIIl;
        iIlIIllIII4.llIIlIIIll.addUpdateListener(iIlIIllIII4);
        IIlIIllIII iIlIIllIII5 = this.llIIlIlIIl;
        iIlIIllIII5.llIIlIIIll.addListener(iIlIIllIII5.IlIIlIIIII);
        this.llIIlIlIIl.llIIlIIIll.start();
    }
}
