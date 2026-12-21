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
import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ViewAnimator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b&\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J?\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J)\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rH&¢\u0006\u0004\b\u0016\u0010\u0017J)\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rH&¢\u0006\u0004\b\u0018\u0010\u0017J'\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r¢\u0006\u0004\b\u0019\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/support/ftue/ViewAnimator;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroidx/core/animation/Interpolator;", "interpolator", "Landroid/view/View;", "view", "", "startValue", "endValue", "Lkotlin/Function0;", "", "endListener", "Landroidx/core/animation/ValueAnimator;", "initAnimator", "(Landroidx/core/animation/Interpolator;Landroid/view/View;FFLkotlin/jvm/functions/Function0;)Landroidx/core/animation/ValueAnimator;", "", "screenHeight", "()I", "entry", "(Landroid/view/View;Lkotlin/jvm/functions/Function0;)V", "exit", "animateViewChange", "Landroid/content/Context;", "Companion", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public abstract class ViewAnimator {
    private final Context context;

    public abstract void entry(View view, Function0<Unit> endListener);

    public abstract void exit(View view, Function0<Unit> endListener);

    public ViewAnimator(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    public final ValueAnimator initAnimator(Interpolator interpolator, View view, float startValue, float endValue, final Function0<Unit> endListener) {
        Intrinsics.checkNotNullParameter(interpolator, "interpolator");
        Intrinsics.checkNotNullParameter(view, "view");
        view.setY(startValue);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, View.Y, new float[]{endValue});
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(view, View.Y, endValue)");
        objectAnimatorOfFloat.setInterpolator(interpolator);
        objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.support.ftue.ViewAnimator.initAnimator.1
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                Function0<Unit> function0 = endListener;
                if (function0 != null) {
                    function0.invoke();
                }
            }
        });
        return objectAnimatorOfFloat;
    }

    protected int screenHeight() {
        return this.context.getResources().getDisplayMetrics().heightPixels;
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
