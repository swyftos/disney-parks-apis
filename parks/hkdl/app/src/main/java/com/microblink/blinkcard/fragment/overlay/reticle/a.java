package com.microblink.blinkcard.fragment.overlay.reticle;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public class a {
    private float a = 0.0f;
    private float b = 0.0f;
    private final ValueAnimator c;
    private final ValueAnimator d;
    private final AnimatorSet e;

    a(final InnerReticleView innerReticleView) {
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(1400L);
        this.c = duration;
        duration.setInterpolator(new o5.b());
        duration.setStartDelay(400L);
        duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: bg0.b
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.a.k(innerReticleView, valueAnimator);
            }
        });
        ValueAnimator duration2 = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(600L);
        this.d = duration2;
        duration2.setInterpolator(new o5.b());
        duration2.setStartDelay(2000L);
        duration2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: bg0.c
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.a.d(innerReticleView, valueAnimator);
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        this.e = animatorSet;
        animatorSet.playTogether(duration, duration2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(View view, ValueAnimator valueAnimator) {
        this.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        view.postInvalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k(View view, ValueAnimator valueAnimator) {
        this.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        view.postInvalidate();
    }

    final float c() {
        return this.a;
    }

    final void e() {
        this.a = 1.0f;
        this.b = 0.0f;
        this.d.setStartDelay(400L);
        this.c.setDuration(0L);
        this.c.setStartDelay(0L);
    }

    final float f() {
        return this.b;
    }

    public void g(bg0.a aVar) {
        this.e.addListener(aVar);
    }

    final void h() {
        if (this.e.isRunning()) {
            return;
        }
        this.e.start();
    }

    final boolean i() {
        return this.e.isStarted();
    }

    final void j() {
        this.e.cancel();
        this.b = 0.0f;
        this.a = 0.0f;
        this.d.setStartDelay(2000L);
        this.c.setDuration(1400L);
    }
}
