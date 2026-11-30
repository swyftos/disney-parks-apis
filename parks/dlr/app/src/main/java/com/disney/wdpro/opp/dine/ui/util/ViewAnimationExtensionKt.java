package com.disney.wdpro.opp.dine.ui.util;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.opp.dine.common.OppStringUtils;
import com.disney.wdpro.opp.dine.ui.widget.AnimatingIconView;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a;\u0010\u0002\u001a\u00020\u0003*\u00020\u00042*\u0010\u0005\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u00070\u0006\"\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0002\u0010\t\u001a\u001a\u0010\n\u001a\u00020\u000b*\u00020\u00042\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r\u001a\u001a\u0010\u000f\u001a\u00020\u000b*\u00020\u00042\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r\u001aW\u0010\u0010\u001a\u00020\u000b*\u00020\u00042\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r28\b\u0004\u0010\u0011\u001a2\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u00180\u0012H\u0082\b\u001a\u001a\u0010\u0019\u001a\u00020\u000b*\u00020\u001a2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\b\u001a\u001c\u0010\u001b\u001a\u00020\u001c2\u000e\b\u0004\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00180\u001eH\u0086\bø\u0001\u0000\u001a \u0010\u001f\u001a\u00020\u001c*\u00020\u001c2\u000e\b\u0004\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00180\u001eH\u0086\bø\u0001\u0000\u001a \u0010 \u001a\u00020\u001c*\u00020\u001c2\u000e\b\u0004\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00180\u001eH\u0086\bø\u0001\u0000\u001a\u001a\u0010!\u001a\u00020\"*\u00020\u00042\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r\u001a\"\u0010#\u001a\u00020\"*\u00020\u00042\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010$\u001a\u00020\u0001\u001a\"\u0010%\u001a\u00020\"*\u00020\u00042\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010$\u001a\u00020\u0001\u001a(\u0010&\u001a\u00020\"*\u00020\u00042\b\b\u0002\u0010$\u001a\u00020\u00012\b\b\u0002\u0010\f\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\b\u001a(\u0010'\u001a\u00020\"*\u00020\u00042\b\b\u0002\u0010$\u001a\u00020\u00012\b\b\u0002\u0010\f\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\b\u001a#\u0010(\u001a\u00020\u0003*\u00020\u00042\u0012\u0010)\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001c0\u0006\"\u00020\u001c¢\u0006\u0002\u0010*\u001a#\u0010+\u001a\u00020\u0003*\u00020\u00042\u0012\u0010)\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001c0\u0006\"\u00020\u001c¢\u0006\u0002\u0010*\u001a\f\u0010,\u001a\u00020\u0018*\u0004\u0018\u00010\u001c\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006-"}, d2 = {"DEFAULT_TIME_ANIMATION", OppStringUtils.EMPTY_STRING, "scaleSequentially", "Landroid/animation/AnimatorSet;", "Landroid/view/View;", "scalePercentages", OppStringUtils.EMPTY_STRING, "Lkotlin/Pair;", OppStringUtils.EMPTY_STRING, "(Landroid/view/View;[Lkotlin/Pair;)Landroid/animation/AnimatorSet;", "animatorWidth", "Landroid/animation/ValueAnimator;", "from", OppStringUtils.EMPTY_STRING, "to", "animatorHeight", "animatorWidthHeight", "updateAction", "Lkotlin/Function2;", "Landroid/view/ViewGroup$LayoutParams;", "Lkotlin/ParameterName;", "name", "layoutParams", "value", OppStringUtils.EMPTY_STRING, "animatorCircleAlpha", "Lcom/disney/wdpro/opp/dine/ui/widget/AnimatingIconView;", "createAnimatorSingleAction", "Landroid/animation/Animator;", "action", "Lkotlin/Function0;", "addOnEndAnimationListener", "addOnStartAnimationListener", "animatorBackgroundColor", "Landroid/animation/ObjectAnimator;", "animatorTranslateX", "duration", "animatorTranslateY", "animatorFadeIn", "animatorFadeOut", "animatorSequentially", "animators", "(Landroid/view/View;[Landroid/animation/Animator;)Landroid/animation/AnimatorSet;", "animatorTogether", "cancelIfRunning", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nViewAnimationExtension.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewAnimationExtension.kt\ncom/disney/wdpro/opp/dine/ui/util/ViewAnimationExtensionKt\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,201:1\n79#1,8:206\n79#1,8:214\n115#1,7:222\n11561#2:202\n11896#2,3:203\n1#3:229\n*S KotlinDebug\n*F\n+ 1 ViewAnimationExtension.kt\ncom/disney/wdpro/opp/dine/ui/util/ViewAnimationExtensionKt\n*L\n62#1:206,8\n71#1:214,8\n107#1:222,7\n47#1:202\n47#1:203,3\n*E\n"})
public final class ViewAnimationExtensionKt {
    public static final long DEFAULT_TIME_ANIMATION = 300;

    @NotNull
    public static final Animator addOnEndAnimationListener(@NotNull Animator animator, @NotNull final Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(animator, "<this>");
        Intrinsics.checkNotNullParameter(function0, "action");
        animator.addListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.opp.dine.ui.util.ViewAnimationExtensionKt.addOnEndAnimationListener.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                function0.invoke();
            }
        });
        return animator;
    }

    @NotNull
    public static final Animator addOnStartAnimationListener(@NotNull Animator animator, @NotNull final Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(animator, "<this>");
        Intrinsics.checkNotNullParameter(function0, "action");
        animator.addListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.opp.dine.ui.util.ViewAnimationExtensionKt.addOnStartAnimationListener.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationStart(animation);
                function0.invoke();
            }
        });
        return animator;
    }

    @NotNull
    public static final ObjectAnimator animatorBackgroundColor(@NotNull View view, int i, int i2) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(view, "backgroundColor", new ArgbEvaluator(), Integer.valueOf(i), Integer.valueOf(i2));
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfObject, "ofObject(...)");
        return objectAnimatorOfObject;
    }

    @NotNull
    public static final ValueAnimator animatorCircleAlpha(@NotNull final AnimatingIconView animatingIconView, float f, float f2) {
        Intrinsics.checkNotNullParameter(animatingIconView, "<this>");
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, f2);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.disney.wdpro.opp.dine.ui.util.a
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                ViewAnimationExtensionKt.animatorCircleAlpha$lambda$0$0(animatingIconView, valueAnimator);
            }
        });
        Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat, "apply(...)");
        return valueAnimatorOfFloat;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void animatorCircleAlpha$lambda$0$0(AnimatingIconView animatingIconView, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "valueAnimator");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        animatingIconView.setCircleAlpha(((Float) animatedValue).floatValue());
    }

    @NotNull
    public static final ObjectAnimator animatorFadeIn(@NotNull View view, long j, float f, float f2) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, f, f2);
        objectAnimatorOfFloat.setDuration(j);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "apply(...)");
        return objectAnimatorOfFloat;
    }

    public static /* synthetic */ ObjectAnimator animatorFadeIn$default(View view, long j, float f, float f2, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 300;
        }
        if ((i & 2) != 0) {
            f = AnimUtils.SCALE_DOWN;
        }
        if ((i & 4) != 0) {
            f2 = 1.0f;
        }
        return animatorFadeIn(view, j, f, f2);
    }

    @NotNull
    public static final ObjectAnimator animatorFadeOut(@NotNull View view, long j, float f, float f2) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, f, f2);
        objectAnimatorOfFloat.setDuration(j);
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
            f2 = AnimUtils.SCALE_DOWN;
        }
        return animatorFadeOut(view, j, f, f2);
    }

    @NotNull
    public static final ValueAnimator animatorHeight(@NotNull final View view, int i, int i2) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i, i2);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.disney.wdpro.opp.dine.ui.util.ViewAnimationExtensionKt$animatorHeight$$inlined$animatorWidthHeight$1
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

    @NotNull
    public static final AnimatorSet animatorSequentially(@NotNull View view, @NotNull Animator... animatorArr) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(animatorArr, "animators");
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially((Animator[]) Arrays.copyOf(animatorArr, animatorArr.length));
        return animatorSet;
    }

    @NotNull
    public static final AnimatorSet animatorTogether(@NotNull View view, @NotNull Animator... animatorArr) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(animatorArr, "animators");
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether((Animator[]) Arrays.copyOf(animatorArr, animatorArr.length));
        return animatorSet;
    }

    @NotNull
    public static final ObjectAnimator animatorTranslateX(@NotNull View view, float f, float f2, long j) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationX", f, f2);
        objectAnimatorOfFloat.setDuration(j);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "apply(...)");
        return objectAnimatorOfFloat;
    }

    @NotNull
    public static final ObjectAnimator animatorTranslateY(@NotNull View view, float f, float f2, long j) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationY", f, f2);
        objectAnimatorOfFloat.setDuration(j);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "apply(...)");
        return objectAnimatorOfFloat;
    }

    @NotNull
    public static final ValueAnimator animatorWidth(@NotNull final View view, int i, int i2) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i, i2);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.disney.wdpro.opp.dine.ui.util.ViewAnimationExtensionKt$animatorWidth$$inlined$animatorWidthHeight$1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                Intrinsics.checkNotNullParameter(valueAnimator, "valueAnimator");
                Object animatedValue = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                int iIntValue = ((Integer) animatedValue).intValue();
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams);
                layoutParams.width = iIntValue;
                view.setLayoutParams(layoutParams);
            }
        });
        Intrinsics.checkNotNullExpressionValue(valueAnimatorOfInt, "apply(...)");
        return valueAnimatorOfInt;
    }

    private static final ValueAnimator animatorWidthHeight(final View view, int i, int i2, final Function2<? super ViewGroup.LayoutParams, ? super Integer, Unit> function2) {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i, i2);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.disney.wdpro.opp.dine.ui.util.ViewAnimationExtensionKt$animatorWidthHeight$1$1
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

    public static final void cancelIfRunning(@Nullable Animator animator) {
        if (animator == null || !animator.isRunning()) {
            return;
        }
        animator.cancel();
    }

    @NotNull
    public static final Animator createAnimatorSingleAction(@NotNull final Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "action");
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0);
        Intrinsics.checkNotNull(valueAnimatorOfInt);
        valueAnimatorOfInt.addListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.opp.dine.ui.util.ViewAnimationExtensionKt$createAnimatorSingleAction$lambda$0$$inlined$addOnEndAnimationListener$1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                function0.invoke();
            }
        });
        Intrinsics.checkNotNullExpressionValue(valueAnimatorOfInt, "apply(...)");
        return valueAnimatorOfInt;
    }

    @NotNull
    public static final AnimatorSet scaleSequentially(@NotNull View view, @NotNull Pair<Float, Long>... pairArr) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(pairArr, "scalePercentages");
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList(pairArr.length);
        for (Pair<Float, Long> pair : pairArr) {
            float fFloatValue = ((Number) pair.getFirst()).floatValue();
            arrayList.add(ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofFloat("scaleX", fFloatValue), PropertyValuesHolder.ofFloat("scaleY", fFloatValue)).setDuration(((Number) pair.getSecond()).longValue()));
        }
        animatorSet.playSequentially(arrayList);
        return animatorSet;
    }
}
