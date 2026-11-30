package com.disney.wdpro.support.ftue;

import android.content.Context;
import android.util.Property;
import android.view.View;
import android.widget.ImageView;
import androidx.core.animation.Animator;
import androidx.core.animation.AnimatorListenerAdapter;
import androidx.core.animation.AnimatorSet;
import androidx.core.animation.AnticipateInterpolator;
import androidx.core.animation.ObjectAnimator;
import androidx.core.animation.OvershootInterpolator;
import androidx.core.animation.ValueAnimator;
import com.disney.wdpro.support.R$id;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ViewAnimator.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J \u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\nH\u0016J \u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\nH\u0016J*\u0010\f\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\nH\u0002J2\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\nH\u0002J\u0010\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\bH\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/support/ftue/HalfStackAnimator;", "Lcom/disney/wdpro/support/ftue/ViewAnimator;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "entry", "", "view", "Landroid/view/View;", "endListener", "Lkotlin/Function0;", "exit", "initAnticipateAnimator", "Landroidx/core/animation/ValueAnimator;", "endValue", "", "initOvershootAnimator", "startValue", "viewHeight", "Companion", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class HalfStackAnimator extends ViewAnimator {
    private final Context context;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HalfStackAnimator(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    protected float viewHeight(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.measure(0, 0);
        return view.getMeasuredHeight();
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ ValueAnimator initOvershootAnimator$default(HalfStackAnimator halfStackAnimator, View view, float f, float f2, Function0 function0, int i, Object obj) {
        if ((i & 8) != 0) {
            function0 = null;
        }
        return halfStackAnimator.initOvershootAnimator(view, f, f2, function0);
    }

    private final ValueAnimator initOvershootAnimator(View view, float startValue, float endValue, final Function0<Unit> endListener) {
        view.setY(startValue);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.Y, endValue);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(view, View.Y, endValue)");
        objectAnimatorOfFloat.setInterpolator(new OvershootInterpolator());
        objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.support.ftue.HalfStackAnimator.initOvershootAnimator.1
            @Override // androidx.core.animation.AnimatorListenerAdapter, androidx.core.animation.Animator.AnimatorListener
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

    @Override // com.disney.wdpro.support.ftue.ViewAnimator
    public void entry(View view, final Function0<Unit> endListener) {
        Intrinsics.checkNotNullParameter(view, "view");
        float fViewHeight = viewHeight(view);
        ValueAnimator valueAnimatorInitOvershootAnimator$default = initOvershootAnimator$default(this, view, fViewHeight, 0.0f, null, 8, null);
        float f = this.context.getResources().getDisplayMetrics().density * 40;
        ImageView image = (ImageView) view.findViewById(R$id.image);
        Intrinsics.checkNotNullExpressionValue(image, "image");
        ValueAnimator valueAnimatorInitOvershootAnimator$default2 = initOvershootAnimator$default(this, image, fViewHeight, f, null, 8, null);
        valueAnimatorInitOvershootAnimator$default2.setStartDelay(100L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(valueAnimatorInitOvershootAnimator$default, valueAnimatorInitOvershootAnimator$default2);
        animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.support.ftue.HalfStackAnimator.entry.1
            @Override // androidx.core.animation.AnimatorListenerAdapter, androidx.core.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                Function0<Unit> function0 = endListener;
                if (function0 != null) {
                    function0.invoke();
                }
            }
        });
        animatorSet.setDuration(1000L);
        animatorSet.start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ ValueAnimator initAnticipateAnimator$default(HalfStackAnimator halfStackAnimator, View view, float f, Function0 function0, int i, Object obj) {
        if ((i & 4) != 0) {
            function0 = null;
        }
        return halfStackAnimator.initAnticipateAnimator(view, f, function0);
    }

    private final ValueAnimator initAnticipateAnimator(View view, float endValue, final Function0<Unit> endListener) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.Y, endValue);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(view, View.Y, endValue)");
        objectAnimatorOfFloat.setInterpolator(new AnticipateInterpolator());
        objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.support.ftue.HalfStackAnimator.initAnticipateAnimator.1
            @Override // androidx.core.animation.AnimatorListenerAdapter, androidx.core.animation.Animator.AnimatorListener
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

    @Override // com.disney.wdpro.support.ftue.ViewAnimator
    public void exit(View view, Function0<Unit> endListener) {
        Intrinsics.checkNotNullParameter(view, "view");
        float fViewHeight = viewHeight(view);
        ValueAnimator valueAnimatorInitAnticipateAnimator$default = initAnticipateAnimator$default(this, view, fViewHeight, null, 4, null);
        ImageView image = (ImageView) view.findViewById(R$id.image);
        Intrinsics.checkNotNullExpressionValue(image, "image");
        ValueAnimator valueAnimatorInitAnticipateAnimator = initAnticipateAnimator(image, fViewHeight, endListener);
        valueAnimatorInitAnticipateAnimator.setStartDelay(100L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(valueAnimatorInitAnticipateAnimator$default, valueAnimatorInitAnticipateAnimator);
        animatorSet.setDuration(1000L);
        animatorSet.start();
    }
}
