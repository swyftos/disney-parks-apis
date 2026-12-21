package com.disney.wdpro.ma.support.core.graphics;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MACrossFadeAnimator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0007\b\u0007¢\u0006\u0002\u0010\u0002J2\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000eR\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/support/core/graphics/MACrossFadeAnimator;", "", "()V", "fadeInViewAnimation", "Landroid/view/ViewPropertyAnimator;", "fadeOutViewAnimation", "crossFade", "", "fadeInView", "Landroid/view/View;", "fadeOutView", "fadeAnimationDurationInMillis", "", "animationEndListener", "Lkotlin/Function0;", "Companion", "ma-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MACrossFadeAnimator {
    private ViewPropertyAnimator fadeInViewAnimation;
    private ViewPropertyAnimator fadeOutViewAnimation;

    @Inject
    public MACrossFadeAnimator() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void crossFade$default(MACrossFadeAnimator mACrossFadeAnimator, View view, View view2, long j, Function0 function0, int i, Object obj) {
        if ((i & 4) != 0) {
            j = 300;
        }
        long j2 = j;
        if ((i & 8) != 0) {
            function0 = null;
        }
        mACrossFadeAnimator.crossFade(view, view2, j2, function0);
    }

    public final void crossFade(View fadeInView, final View fadeOutView, long fadeAnimationDurationInMillis, final Function0<Unit> animationEndListener) {
        Intrinsics.checkNotNullParameter(fadeInView, "fadeInView");
        Intrinsics.checkNotNullParameter(fadeOutView, "fadeOutView");
        ViewPropertyAnimator viewPropertyAnimator = this.fadeInViewAnimation;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        ViewPropertyAnimator viewPropertyAnimator2 = this.fadeOutViewAnimation;
        if (viewPropertyAnimator2 != null) {
            viewPropertyAnimator2.cancel();
        }
        fadeOutView.setAlpha(1.0f);
        fadeOutView.setVisibility(0);
        fadeInView.setAlpha(0.0f);
        fadeInView.setVisibility(0);
        fadeOutView.animate().alpha(0.0f).setDuration(fadeAnimationDurationInMillis).setListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.ma.support.core.graphics.MACrossFadeAnimator.crossFade.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                fadeOutView.setVisibility(8);
                Function0<Unit> function0 = animationEndListener;
                if (function0 != null) {
                    function0.invoke();
                }
            }
        }).start();
        fadeInView.animate().alpha(1.0f).setDuration(fadeAnimationDurationInMillis).start();
    }
}
