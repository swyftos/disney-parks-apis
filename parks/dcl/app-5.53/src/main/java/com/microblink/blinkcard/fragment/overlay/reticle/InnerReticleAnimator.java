package com.microblink.blinkcard.fragment.overlay.reticle;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class InnerReticleAnimator {
    private final AnimatorSet IllIIIIllI;
    private final ValueAnimator IllIIIllII;
    private final ValueAnimator llIIIlllll;
    private float llIIlIlIIl = 0.0f;
    private float IlIllIlIIl = 0.0f;

    InnerReticleAnimator(final InnerReticleView innerReticleView) {
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(1400L);
        this.IllIIIllII = duration;
        duration.setInterpolator(new FastOutSlowInInterpolator());
        duration.setStartDelay(400L);
        duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.microblink.blinkcard.fragment.overlay.reticle.InnerReticleAnimator$$ExternalSyntheticLambda0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f$0.llIIlIlIIl(innerReticleView, valueAnimator);
            }
        });
        ValueAnimator duration2 = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(600L);
        this.llIIIlllll = duration2;
        duration2.setInterpolator(new FastOutSlowInInterpolator());
        duration2.setStartDelay(2000L);
        duration2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.microblink.blinkcard.fragment.overlay.reticle.InnerReticleAnimator$$ExternalSyntheticLambda1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f$0.IlIllIlIIl(innerReticleView, valueAnimator);
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        this.IllIIIIllI = animatorSet;
        animatorSet.playTogether(duration, duration2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void IlIllIlIIl(View view, ValueAnimator valueAnimator) {
        this.IlIllIlIIl = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        view.postInvalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void llIIlIlIIl(View view, ValueAnimator valueAnimator) {
        this.llIIlIlIIl = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        view.postInvalidate();
    }

    final void IllIIIIllI() {
        this.llIIlIlIIl = 1.0f;
        this.IlIllIlIIl = 0.0f;
        this.llIIIlllll.setStartDelay(400L);
        this.IllIIIllII.setDuration(0L);
        this.IllIIIllII.setStartDelay(0L);
    }

    final float IllIIIllII() {
        return this.IlIllIlIIl;
    }

    public void addListener(AnimationEndListener animationEndListener) {
        this.IllIIIIllI.addListener(animationEndListener);
    }

    final void lIlIIIIlIl() {
        if (this.IllIIIIllI.isRunning()) {
            return;
        }
        this.IllIIIIllI.start();
    }

    final boolean llIIIlllll() {
        return this.IllIIIIllI.isStarted();
    }

    final float IlIllIlIIl() {
        return this.llIIlIlIIl;
    }

    final void llIIlIlIIl() {
        this.IllIIIIllI.cancel();
        this.IlIllIlIIl = 0.0f;
        this.llIIlIlIIl = 0.0f;
        this.llIIIlllll.setStartDelay(2000L);
        this.IllIIIllII.setDuration(1400L);
    }
}
