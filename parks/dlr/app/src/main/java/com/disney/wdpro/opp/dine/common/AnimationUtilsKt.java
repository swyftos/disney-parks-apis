package com.disney.wdpro.opp.dine.common;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import android.widget.TextView;
import com.disney.wdpro.opp.dine.ui.util.AnimUtils;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a;\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0002\u0010\n\u001a&\u0010\u000b\u001a\u00020\u0001*\u00020\f2\b\b\u0001\u0010\b\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0004¨\u0006\r"}, d2 = {"fadeTextTo", OppStringUtils.EMPTY_STRING, "Landroid/widget/TextView;", "animDuration", OppStringUtils.EMPTY_STRING, "animStartDelay", "newText", OppStringUtils.EMPTY_STRING, "color", OppStringUtils.EMPTY_STRING, "(Landroid/widget/TextView;JJLjava/lang/String;Ljava/lang/Integer;)V", "fadeViewBackgroundTo", "Landroid/view/View;", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class AnimationUtilsKt {
    @JvmOverloads
    public static final void fadeTextTo(@NotNull TextView textView, long j) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        fadeTextTo$default(textView, j, 0L, null, null, 14, null);
    }

    public static /* synthetic */ void fadeTextTo$default(TextView textView, long j, long j2, String str, Integer num, int i, Object obj) {
        if ((i & 2) != 0) {
            j2 = 0;
        }
        fadeTextTo(textView, j, j2, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : num);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fadeTextTo$lambda$0$0(TextView textView, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "it");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        textView.setAlpha(((Float) animatedValue).floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fadeTextTo$lambda$1$0(TextView textView, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "it");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        textView.setAlpha(((Float) animatedValue).floatValue());
    }

    public static final void fadeViewBackgroundTo(@NotNull final View view, final int i, long j, long j2) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, AnimUtils.SCALE_DOWN);
        final ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(AnimUtils.SCALE_DOWN, 1.0f);
        valueAnimatorOfFloat2.setDuration(j);
        valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.disney.wdpro.opp.dine.util.e
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                AnimationUtilsKt.fadeViewBackgroundTo$lambda$0$0(view, valueAnimator);
            }
        });
        valueAnimatorOfFloat.setDuration(j);
        valueAnimatorOfFloat.setStartDelay(j2);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.disney.wdpro.opp.dine.util.f
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                AnimationUtilsKt.fadeViewBackgroundTo$lambda$1$0(view, valueAnimator);
            }
        });
        valueAnimatorOfFloat.addListener(new Animator.AnimatorListener() { // from class: com.disney.wdpro.opp.dine.util.AnimationUtilsKt$fadeViewBackgroundTo$2$2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                view.setBackgroundColor(i);
                valueAnimatorOfFloat2.start();
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }
        });
        valueAnimatorOfFloat.start();
    }

    public static /* synthetic */ void fadeViewBackgroundTo$default(View view, int i, long j, long j2, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            j2 = 0;
        }
        fadeViewBackgroundTo(view, i, j, j2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fadeViewBackgroundTo$lambda$0$0(View view, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "it");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        view.setAlpha(((Float) animatedValue).floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fadeViewBackgroundTo$lambda$1$0(View view, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "it");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        view.setAlpha(((Float) animatedValue).floatValue());
    }

    @JvmOverloads
    public static final void fadeTextTo(@NotNull TextView textView, long j, long j2) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        fadeTextTo$default(textView, j, j2, null, null, 12, null);
    }

    @JvmOverloads
    public static final void fadeTextTo(@NotNull TextView textView, long j, long j2, @Nullable String str) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        fadeTextTo$default(textView, j, j2, str, null, 8, null);
    }

    @JvmOverloads
    public static final void fadeTextTo(@NotNull final TextView textView, long j, long j2, @Nullable final String str, @Nullable final Integer num) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, AnimUtils.SCALE_DOWN);
        final ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(AnimUtils.SCALE_DOWN, 1.0f);
        valueAnimatorOfFloat2.setDuration(j);
        valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.disney.wdpro.opp.dine.util.g
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                AnimationUtilsKt.fadeTextTo$lambda$0$0(textView, valueAnimator);
            }
        });
        valueAnimatorOfFloat.setDuration(j);
        valueAnimatorOfFloat.setStartDelay(j2);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.disney.wdpro.opp.dine.util.h
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                AnimationUtilsKt.fadeTextTo$lambda$1$0(textView, valueAnimator);
            }
        });
        valueAnimatorOfFloat.addListener(new Animator.AnimatorListener() { // from class: com.disney.wdpro.opp.dine.util.AnimationUtilsKt$fadeTextTo$2$2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                Integer num2 = num;
                if (num2 != null) {
                    textView.setTextColor(num2.intValue());
                }
                String str2 = str;
                if (str2 != null) {
                    textView.setText(str2);
                }
                valueAnimatorOfFloat2.start();
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }
        });
        valueAnimatorOfFloat.start();
    }
}
