package com.microblink.blinkcard.view.viewfinder;

import android.animation.ValueAnimator;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
public final class llIIlIlIIl implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ RectangleViewfinder llIIlIlIIl;

    public llIIlIlIIl(RectangleViewfinder rectangleViewfinder) {
        this.llIIlIlIIl = rectangleViewfinder;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.llIIlIlIIl.IllIIIllII.setColor(((Integer) valueAnimator.getAnimatedValue()).intValue());
    }
}
