package com.disney.wdpro.recommender.services.model;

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
import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000^\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a;\u0010\u0003\u001a\u00020\u0004*\u00020\u00052*\u0010\u0006\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\b0\u0007\"\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\b¢\u0006\u0002\u0010\n\u001a\u001a\u0010\u000b\u001a\u00020\f*\u00020\u00052\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e\u001a\u001a\u0010\u0010\u001a\u00020\f*\u00020\u00052\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e\u001aW\u0010\u0011\u001a\u00020\f*\u00020\u00052\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e28\b\u0004\u0010\u0012\u001a2\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u00190\u0013H\u0082\b\u001a\u001c\u0010\u001a\u001a\u00020\u001b2\u000e\b\u0004\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00190\u001dH\u0086\bø\u0001\u0000\u001a \u0010\u001e\u001a\u00020\u001b*\u00020\u001b2\u000e\b\u0004\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00190\u001dH\u0086\bø\u0001\u0000\u001a \u0010\u001f\u001a\u00020\u001b*\u00020\u001b2\u000e\b\u0004\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00190\u001dH\u0086\bø\u0001\u0000\u001a\u001a\u0010 \u001a\u00020!*\u00020\u00052\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e\u001a\"\u0010\"\u001a\u00020!*\u00020\u00052\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010#\u001a\u00020\u0001\u001a\"\u0010$\u001a\u00020!*\u00020\u00052\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010#\u001a\u00020\u0001\u001a(\u0010%\u001a\u00020!*\u00020\u00052\b\b\u0002\u0010#\u001a\u00020\u00012\b\b\u0002\u0010\r\u001a\u00020\t2\b\b\u0002\u0010\u000f\u001a\u00020\t\u001a(\u0010&\u001a\u00020!*\u00020\u00052\b\b\u0002\u0010#\u001a\u00020\u00012\b\b\u0002\u0010\r\u001a\u00020\t2\b\b\u0002\u0010\u000f\u001a\u00020\t\u001a#\u0010'\u001a\u00020\u0004*\u00020\u00052\u0012\u0010(\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001b0\u0007\"\u00020\u001b¢\u0006\u0002\u0010)\u001a#\u0010*\u001a\u00020\u0004*\u00020\u00052\u0012\u0010(\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001b0\u0007\"\u00020\u001b¢\u0006\u0002\u0010)\u001a\f\u0010+\u001a\u00020\u0019*\u0004\u0018\u00010\u001b\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006,"}, d2 = {"DEFAULT_TIME_ANIMATION", "", "DEFAULT_TIME_DELAY_BUFFER", "scaleSequentially", "Landroid/animation/AnimatorSet;", "Landroid/view/View;", "scalePercentages", "", "Lkotlin/Pair;", "", "(Landroid/view/View;[Lkotlin/Pair;)Landroid/animation/AnimatorSet;", "animatorWidth", "Landroid/animation/ValueAnimator;", "from", "", RecommenderConstants.TO, "animatorHeight", "animatorWidthHeight", "updateAction", "Lkotlin/Function2;", "Landroid/view/ViewGroup$LayoutParams;", "Lkotlin/ParameterName;", RecommenderThemerConstants.NAME, "layoutParams", "value", "", "createAnimatorSingleAction", "Landroid/animation/Animator;", "action", "Lkotlin/Function0;", "addOnEndAnimationListener", "addOnStartAnimationListener", "animatorBackgroundColor", "Landroid/animation/ObjectAnimator;", "animatorTranslateX", "duration", "animatorTranslateY", "animatorFadeIn", "animatorFadeOut", "animatorSequentially", "animators", "(Landroid/view/View;[Landroid/animation/Animator;)Landroid/animation/AnimatorSet;", "animatorTogether", "cancelIfRunning", "recommender-lib_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@JvmName(name = "RecommenderViewAnimUtils")
@SourceDebugExtension({"SMAP\nViewAnimationExtension.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewAnimationExtension.kt\ncom/disney/wdpro/recommender/core/utils/RecommenderViewAnimUtils\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,189:1\n74#1,8:194\n74#1,8:202\n102#1,7:210\n11561#2:190\n11896#2,3:191\n1#3:217\n*S KotlinDebug\n*F\n+ 1 ViewAnimationExtension.kt\ncom/disney/wdpro/recommender/core/utils/RecommenderViewAnimUtils\n*L\n57#1:194,8\n66#1:202,8\n94#1:210,7\n42#1:190\n42#1:191,3\n*E\n"})
public final class RecommenderViewAnimUtils {
    public static final long DEFAULT_TIME_ANIMATION = 300;
    public static final long DEFAULT_TIME_DELAY_BUFFER = 500;

    @NotNull
    public static final Animator addOnEndAnimationListener(@NotNull Animator animator, @NotNull final Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(animator, "<this>");
        Intrinsics.checkNotNullParameter(function0, "action");
        animator.addListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.recommender.core.utils.RecommenderViewAnimUtils.addOnEndAnimationListener.1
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
        animator.addListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.recommender.core.utils.RecommenderViewAnimUtils.addOnStartAnimationListener.1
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
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.disney.wdpro.recommender.core.utils.RecommenderViewAnimUtils$animatorHeight$$inlined$animatorWidthHeight$1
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
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.disney.wdpro.recommender.core.utils.RecommenderViewAnimUtils$animatorWidth$$inlined$animatorWidthHeight$1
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
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.disney.wdpro.recommender.core.utils.RecommenderViewAnimUtils$animatorWidthHeight$1$1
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
        valueAnimatorOfInt.addListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.recommender.core.utils.RecommenderViewAnimUtils$createAnimatorSingleAction$lambda$0$$inlined$addOnEndAnimationListener$1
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
