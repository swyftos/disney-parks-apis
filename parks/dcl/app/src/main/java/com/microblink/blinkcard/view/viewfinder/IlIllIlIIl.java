package com.microblink.blinkcard.view.viewfinder;

import android.animation.ValueAnimator;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
public final class IlIllIlIIl implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ RectangleViewfinder llIIlIlIIl;

    public IlIllIlIIl(RectangleViewfinder rectangleViewfinder) {
        this.llIIlIlIIl = rectangleViewfinder;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        RectangleViewfinder rectangleViewfinder = this.llIIlIlIIl;
        rectangleViewfinder.lIIIIIllll = rectangleViewfinder.IIlIIIllIl + iIntValue;
        RectangleViewfinder rectangleViewfinder2 = this.llIIlIlIIl;
        rectangleViewfinder2.llIIlIIlll = (int) ((iIntValue * this.llIIlIlIIl.lllIlIlIIl) + rectangleViewfinder2.lIlIIIIlIl);
        this.llIIlIlIIl.invalidate();
    }
}
