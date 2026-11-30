package com.disney.wdpro.ma.support.core.graphics;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import com.disney.wdpro.opp.dine.common.OppStringUtils;
import com.disney.wdpro.opp.dine.ui.util.AnimUtils;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J2\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\r2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u000fR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/support/core/graphics/MACrossFadeAnimator;", OppStringUtils.EMPTY_STRING, "<init>", "()V", "fadeOutViewAnimation", "Landroid/view/ViewPropertyAnimator;", "fadeInViewAnimation", "crossFade", OppStringUtils.EMPTY_STRING, "fadeInView", "Landroid/view/View;", "fadeOutView", "fadeAnimationDurationInMillis", OppStringUtils.EMPTY_STRING, "animationEndListener", "Lkotlin/Function0;", "Companion", "ma-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MACrossFadeAnimator {
    private static final long FADE_ANIMATION_DURATION = 300;
    private static final float OPAQUE_ALPHA = 1.0f;
    private static final float TRANSPARENT_ALPHA = 0.0f;

    @Nullable
    private ViewPropertyAnimator fadeInViewAnimation;

    @Nullable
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

    public final void crossFade(@NotNull View fadeInView, @NotNull final View fadeOutView, long fadeAnimationDurationInMillis, @Nullable final Function0<Unit> animationEndListener) {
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
        fadeInView.setAlpha(AnimUtils.SCALE_DOWN);
        fadeInView.setVisibility(0);
        fadeOutView.animate().alpha(AnimUtils.SCALE_DOWN).setDuration(fadeAnimationDurationInMillis).setListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.ma.support.core.graphics.MACrossFadeAnimator.crossFade.1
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
