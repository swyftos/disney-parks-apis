package com.disney.wdpro.support.ftue;

import android.R;
import android.content.Context;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import androidx.core.animation.Animator;
import androidx.core.animation.AnimatorListenerAdapter;
import androidx.core.animation.Interpolator;
import androidx.core.animation.ObjectAnimator;
import androidx.core.animation.ValueAnimator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ViewAnimator.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J \u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\nJ\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\"\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\nH&J\"\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\nH&J8\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\f2\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\nJ\b\u0010\u0017\u001a\u00020\u000eH\u0014J\b\u0010\u0018\u001a\u00020\u000eH\u0014J\u0010\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\bH\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/support/ftue/ViewAnimator;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "animateViewChange", "", "view", "Landroid/view/View;", "endListener", "Lkotlin/Function0;", "dpToScreen", "", "dp", "", "entry", "exit", "initAnimator", "Landroidx/core/animation/ValueAnimator;", "interpolator", "Landroidx/core/animation/Interpolator;", "startValue", "endValue", "screenHeight", "screenWidth", "viewHeight", "Companion", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class ViewAnimator {
    public static final long DURATION = 1000;
    private final Context context;

    public abstract void entry(View view, Function0<Unit> endListener);

    public abstract void exit(View view, Function0<Unit> endListener);

    public ViewAnimator(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ValueAnimator initAnimator$default(ViewAnimator viewAnimator, Interpolator interpolator, View view, float f, float f2, Function0 function0, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: initAnimator");
        }
        if ((i & 16) != 0) {
            function0 = null;
        }
        return viewAnimator.initAnimator(interpolator, view, f, f2, function0);
    }

    public final ValueAnimator initAnimator(Interpolator interpolator, View view, float startValue, float endValue, final Function0<Unit> endListener) {
        Intrinsics.checkNotNullParameter(interpolator, "interpolator");
        Intrinsics.checkNotNullParameter(view, "view");
        view.setY(startValue);
        ValueAnimator valueAnimatorOfFloat = ObjectAnimator.ofFloat(view, View.Y, new float[]{endValue});
        Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat, "ofFloat(view, View.Y, endValue)");
        valueAnimatorOfFloat.setInterpolator(interpolator);
        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.support.ftue.ViewAnimator.initAnimator.1
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                Function0<Unit> function0 = endListener;
                if (function0 != null) {
                    function0.invoke();
                }
            }
        });
        return valueAnimatorOfFloat;
    }

    protected float viewHeight(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.measure(0, 0);
        return dpToScreen(view.getMeasuredHeight());
    }

    protected int screenHeight() {
        return this.context.getResources().getDisplayMetrics().heightPixels;
    }

    protected int screenWidth() {
        return this.context.getResources().getDisplayMetrics().widthPixels;
    }

    public float dpToScreen(int dp) {
        return this.context.getResources().getDisplayMetrics().density * dp;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void entry$default(ViewAnimator viewAnimator, View view, Function0 function0, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: entry");
        }
        if ((i & 2) != 0) {
            function0 = null;
        }
        viewAnimator.entry(view, function0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void exit$default(ViewAnimator viewAnimator, View view, Function0 function0, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: exit");
        }
        if ((i & 2) != 0) {
            function0 = null;
        }
        viewAnimator.exit(view, function0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void animateViewChange$default(ViewAnimator viewAnimator, View view, Function0 function0, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: animateViewChange");
        }
        if ((i & 2) != 0) {
            function0 = null;
        }
        viewAnimator.animateViewChange(view, function0);
    }

    public final void animateViewChange(View view, final Function0<Unit> endListener) {
        Intrinsics.checkNotNullParameter(view, "view");
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(view.getContext(), R.anim.fade_in);
        animationLoadAnimation.setDuration(1000L);
        animationLoadAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.disney.wdpro.support.ftue.ViewAnimator.animateViewChange.1
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                Function0<Unit> function0 = endListener;
                if (function0 != null) {
                    function0.invoke();
                }
            }
        });
        view.startAnimation(animationLoadAnimation);
    }
}
