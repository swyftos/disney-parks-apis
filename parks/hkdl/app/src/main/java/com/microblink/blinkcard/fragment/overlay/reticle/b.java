package com.microblink.blinkcard.fragment.overlay.reticle;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.LinearInterpolator;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public class b {
    private float a = 0.0f;
    private float b = 0.0f;
    private int c = 0;
    private final AnimatorSet d;

    b(final ProgressView progressView) {
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(600L);
        duration.setInterpolator(new LinearInterpolator());
        duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: bg0.f
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.a.l(progressView, valueAnimator);
            }
        });
        ValueAnimator duration2 = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(600L);
        duration2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: bg0.g
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.a.d(progressView, valueAnimator);
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        this.d = animatorSet;
        animatorSet.playTogether(duration2, duration);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(View view, ValueAnimator valueAnimator) {
        if (this.b != 1.0f) {
            this.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            view.postInvalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l(View view, ValueAnimator valueAnimator) {
        this.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        view.postInvalidate();
    }

    final int c() {
        return this.c;
    }

    final boolean e() {
        return this.d.isStarted();
    }

    final float f() {
        return this.a;
    }

    public void g(bg0.a aVar) {
        this.d.addListener(aVar);
    }

    final void h() {
        this.a = 0.0f;
        this.b = 1.0f;
        this.c = 1;
    }

    final float i() {
        return this.b;
    }

    final void j() {
        if (this.d.isRunning()) {
            return;
        }
        this.d.start();
    }

    final void k() {
        this.d.cancel();
        this.a = 0.0f;
        this.b = 0.0f;
        this.c = 0;
    }
}
