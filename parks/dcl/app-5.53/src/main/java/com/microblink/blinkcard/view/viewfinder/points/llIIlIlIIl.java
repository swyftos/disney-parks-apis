package com.microblink.blinkcard.view.viewfinder.points;

import android.animation.ValueAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.microblink.blinkcard.secured.IlIIIlIlII;
import com.microblink.blinkcard.secured.IllIlllIll;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class llIIlIlIIl implements Runnable {
    public final /* synthetic */ PointSetView llIIlIlIIl;

    public llIIlIlIIl(PointSetView pointSetView) {
        this.llIIlIlIIl = pointSetView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.llIIlIlIIl.llIIlIIlll != null) {
            this.llIIlIlIIl.llIIlIIlll.cancel();
        }
        PointSetView pointSetView = this.llIIlIlIIl;
        pointSetView.llIIlIIlll = ValueAnimator.ofObject(new IlIIIlIlII(pointSetView), new IllIlllIll(this.llIIlIlIIl.lllIIIlIlI, this.llIIlIlIIl.lIIIIIllll), new IllIlllIll(this.llIIlIlIIl.lIIIIIllll, this.llIIlIlIIl.lllIIIlIlI));
        this.llIIlIlIIl.llIIlIIlll.setDuration(250L);
        this.llIIlIlIIl.llIIlIIlll.setInterpolator(new AccelerateDecelerateInterpolator());
        this.llIIlIlIIl.llIIlIIlll.addUpdateListener(this.llIIlIlIIl);
        this.llIIlIlIIl.llIIlIIlll.start();
    }
}
