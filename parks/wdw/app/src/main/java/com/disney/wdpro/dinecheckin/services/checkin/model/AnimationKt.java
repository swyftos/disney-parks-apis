package com.disney.wdpro.dinecheckin.services.checkin.model;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.apcommerce.PassesResourceConstants;
import com.disney.wdpro.dine.mvvm.common.view.ext.ViewExtensionsKt;
import com.disney.wdpro.facilityui.activities.a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000>\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a&\u0010\u0002\u001a\u00020\u0003*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00012\b\b\u0002\u0010\u0007\u001a\u00020\b\u001a\"\u0010\t\u001a\u00020\n*\u00020\u00042\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u0001\u001a(\u0010\r\u001a\u00020\n*\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00012\b\b\u0002\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\b\u001a(\u0010\u000e\u001a\u00020\n*\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00012\b\b\u0002\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\b\u001a\u001a\u0010\u000f\u001a\u00020\u0010*\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u0011\u001aW\u0010\u0012\u001a\u00020\u0010*\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u001128\b\u0004\u0010\u0013\u001a2\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u00030\u0014H\u0082\b\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"DEFAULT_TIME_ANIMATION", "", "crossFade", "", "Landroid/view/View;", "otherView", "duration", "enteringViewAlpha", "", "objectAnimatorTranslateY", "Landroid/animation/ObjectAnimator;", "from", "to", "animatorFadeIn", "animatorFadeOut", "animatorHeight", "Landroid/animation/ValueAnimator;", "", "animatorWidthHeight", "updateAction", "Lkotlin/Function2;", "Landroid/view/ViewGroup$LayoutParams;", "Lkotlin/ParameterName;", PassesResourceConstants.AffiliationConstants.NAME, "layoutParams", "value", "dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnimation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Animation.kt\ncom/disney/wdpro/dine/mvvm/common/ext/AnimationKt\n*L\n1#1,92:1\n84#1,8:93\n*S KotlinDebug\n*F\n+ 1 Animation.kt\ncom/disney/wdpro/dine/mvvm/common/ext/AnimationKt\n*L\n76#1:93,8\n*E\n"})
public final class AnimationKt {
    public static final long DEFAULT_TIME_ANIMATION = 300;

    @NotNull
    public static final ObjectAnimator animatorFadeIn(@NotNull final View view, long j, float f, float f2) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, f, f2);
        objectAnimatorOfFloat.setDuration(j);
        objectAnimatorOfFloat.addListener(new a() { // from class: com.disney.wdpro.dine.mvvm.common.ext.AnimationKt$animatorFadeIn$1$1
            public void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationStart(animation);
                ViewExtensionsKt.setAsVisible(view);
            }
        });
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "apply(...)");
        return objectAnimatorOfFloat;
    }

    public static /* synthetic */ ObjectAnimator animatorFadeIn$default(View view, long j, float f, float f2, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 300;
        }
        if ((i & 2) != 0) {
            f = 0.0f;
        }
        if ((i & 4) != 0) {
            f2 = 1.0f;
        }
        return animatorFadeIn(view, j, f, f2);
    }

    @NotNull
    public static final ObjectAnimator animatorFadeOut(@NotNull final View view, long j, float f, float f2) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, f, f2);
        objectAnimatorOfFloat.setDuration(j);
        objectAnimatorOfFloat.addListener(new a() { // from class: com.disney.wdpro.dine.mvvm.common.ext.AnimationKt$animatorFadeOut$1$1
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                ViewExtensionsKt.setAsGone(view);
            }
        });
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "apply(...)");
        return objectAnimatorOfFloat;
    }

    public static /* synthetic */ ObjectAnimator animatorFadeOut$default(View view, long j, float f, float f2, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 300;
        }
        if ((i & 2) != 0) {
            f = 1.0f;
        }
        if ((i & 4) != 0) {
            f2 = 0.0f;
        }
        return animatorFadeOut(view, j, f, f2);
    }

    @NotNull
    public static final ValueAnimator animatorHeight(@NotNull final View view, int i, int i2) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i, i2);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.disney.wdpro.dine.mvvm.common.ext.AnimationKt$animatorHeight$$inlined$animatorWidthHeight$1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                Intrinsics.checkNotNullParameter(valueAnimator, "valueAnimator");
                Object animatedValue = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                int iIntValue = ((Integer) animatedValue).intValue();
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams);
                layoutParams.height = iIntValue;
                view.setLayoutParams(layoutParams);
            }
        });
        Intrinsics.checkNotNullExpressionValue(valueAnimatorOfInt, "apply(...)");
        return valueAnimatorOfInt;
    }

    private static final ValueAnimator animatorWidthHeight(final View view, int i, int i2, final Function2<? super ViewGroup.LayoutParams, ? super Integer, Unit> function2) {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i, i2);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.disney.wdpro.dine.mvvm.common.ext.AnimationKt$animatorWidthHeight$1$1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                Intrinsics.checkNotNullParameter(valueAnimator, "valueAnimator");
                Object animatedValue = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                Integer num = (Integer) animatedValue;
                num.intValue();
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                Function2<ViewGroup.LayoutParams, Integer, Unit> function3 = function2;
                Intrinsics.checkNotNull(layoutParams);
                function3.invoke(layoutParams, num);
                view.setLayoutParams(layoutParams);
            }
        });
        Intrinsics.checkNotNullExpressionValue(valueAnimatorOfInt, "apply(...)");
        return valueAnimatorOfInt;
    }

    public static final void crossFade(@NotNull final View view, @NotNull final View view2, long j, float f) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(view2, "otherView");
        view.animate().alpha(0.0f).setDuration(j);
        view2.animate().alpha(f).setDuration(j).withEndAction(new Runnable() { // from class: com.disney.wdpro.dine.mvvm.common.ext.a
            @Override // java.lang.Runnable
            public final void run() {
                AnimationKt.crossFade$lambda$0(view, view2);
            }
        });
    }

    public static /* synthetic */ void crossFade$default(View view, View view2, long j, float f, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 300;
        }
        if ((i & 4) != 0) {
            f = 1.0f;
        }
        crossFade(view, view2, j, f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void crossFade$lambda$0(View view, View view2) {
        view.setVisibility(8);
        view2.setVisibility(0);
    }

    @NotNull
    public static final ObjectAnimator objectAnimatorTranslateY(@NotNull View view, float f, float f2, long j) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        ObjectAnimator duration = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, f, f2).setDuration(j);
        Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
        return duration;
    }
}
