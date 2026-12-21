package com.microblink.blinkcard.fragment.overlay.reticle;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.LinearInterpolator;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class ProgressAnimator {
    private final AnimatorSet llIIIlllll;
    private float llIIlIlIIl = 0.0f;
    private float IlIllIlIIl = 0.0f;
    private int IllIIIllII = 0;

    ProgressAnimator(final ProgressView progressView) {
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(600L);
        duration.setInterpolator(new LinearInterpolator());
        duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.microblink.blinkcard.fragment.overlay.reticle.ProgressAnimator$$ExternalSyntheticLambda0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f$0.llIIlIlIIl(progressView, valueAnimator);
            }
        });
        ValueAnimator duration2 = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(600L);
        duration2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.microblink.blinkcard.fragment.overlay.reticle.ProgressAnimator$$ExternalSyntheticLambda1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f$0.IlIllIlIIl(progressView, valueAnimator);
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        this.llIIIlllll = animatorSet;
        animatorSet.playTogether(duration2, duration);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void IlIllIlIIl(View view, ValueAnimator valueAnimator) {
        if (this.IlIllIlIIl != 1.0f) {
            this.IlIllIlIIl = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            view.postInvalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void llIIlIlIIl(View view, ValueAnimator valueAnimator) {
        this.llIIlIlIIl = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        view.postInvalidate();
    }

    final boolean IllIIIIllI() {
        return this.llIIIlllll.isStarted();
    }

    final float IllIIIllII() {
        return this.llIIlIlIIl;
    }

    public void addListener(AnimationEndListener animationEndListener) {
        this.llIIIlllll.addListener(animationEndListener);
    }

    final void lIlIIIIlIl() {
        this.llIIlIlIIl = 0.0f;
        this.IlIllIlIIl = 1.0f;
        this.IllIIIllII = 1;
    }

    final float llIIIlllll() {
        return this.IlIllIlIIl;
    }

    final void llIIlIIlll() {
        if (this.llIIIlllll.isRunning()) {
            return;
        }
        this.llIIIlllll.start();
    }

    final void llIIlIlIIl() {
        this.llIIIlllll.cancel();
        this.llIIlIlIIl = 0.0f;
        this.IlIllIlIIl = 0.0f;
        this.IllIIIllII = 0;
    }

    final int IlIllIlIIl() {
        return this.IllIIIllII;
    }
}
