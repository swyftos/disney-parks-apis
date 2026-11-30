package com.disney.wdpro.recommender.services.model;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.util.Property;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import com.disney.wdpro.recommender.R;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011J&\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0007J\u0010\u0010\u0013\u001a\u00020\u00142\b\u0010\f\u001a\u0004\u0018\u00010\rJ\u001e\u0010\u0015\u001a\u00020\u00142\b\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0011H\u0007J\u0016\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u000fJ\u001e\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u000fJ&\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\r2\u0006\u0010 \u001a\u00020!2\u0006\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u000fJ\u0016\u0010\"\u001a\u00020\u00142\u0006\u0010 \u001a\u00020!2\u0006\u0010\u001f\u001a\u00020\rJL\u0010#\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\r2\u0006\u0010$\u001a\u00020\r2\u0006\u0010%\u001a\u00020\r2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010(\u001a\u00020\u000f2\b\b\u0002\u0010)\u001a\u00020\u000fH\u0007J8\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u00052\u0006\u0010/\u001a\u00020\u00052\u0006\u00100\u001a\u00020\u00052\u0006\u00101\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u000102R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000¨\u00063"}, d2 = {"Lcom/disney/wdpro/recommender/core/utils/AnimUtils;", "", "<init>", "()V", "SCALE_UP_EXTRA", "", "SCALE_UP", "SCALE_DOWN", "CART_INTERSTITIAL_TRANSITION_ANIM_TIME", "", "fadeOutAnimator", "Landroid/animation/ValueAnimator;", "view", "Landroid/view/View;", "duration", "", "animatorListener", "Landroid/animation/AnimatorListenerAdapter;", "fadeInAnimator", "snowballScaleDownAnimatorSet", "Landroid/animation/AnimatorSet;", "snowballScaleUpAnimatorSet", "listener", "getFloat", "res", "Landroid/content/res/Resources;", "resId", "resizeAnimator", "initialHeight", "finalHeight", "fadeOutViewAndExpandContainer", "primaryView", "container", "Landroid/view/ViewGroup;", "collapseContainerAndFadeInView", "crossFadeViews", "outgoingView", "incomingView", "fadeOutListener", "fadeInListener", "outgoingViewHeight", "incomingViewHeight", "translateAnimation", "Landroid/view/animation/Animation;", "context", "Landroid/content/Context;", "fromX", "toX", "fromY", "toY", "Landroid/view/animation/Animation$AnimationListener;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AnimUtils {
    public static final int $stable = 0;
    public static final long CART_INTERSTITIAL_TRANSITION_ANIM_TIME = 1000;

    @NotNull
    public static final AnimUtils INSTANCE = new AnimUtils();
    public static final float SCALE_DOWN = 0.0f;
    public static final float SCALE_UP = 1.0f;
    private static final float SCALE_UP_EXTRA = 1.05f;

    private AnimUtils() {
    }

    public static /* synthetic */ AnimatorSet crossFadeViews$default(AnimUtils animUtils, View view, View view2, View view3, AnimatorListenerAdapter animatorListenerAdapter, AnimatorListenerAdapter animatorListenerAdapter2, int i, int i2, int i3, Object obj) {
        if ((i3 & 8) != 0) {
            animatorListenerAdapter = null;
        }
        if ((i3 & 16) != 0) {
            animatorListenerAdapter2 = null;
        }
        if ((i3 & 32) != 0) {
            i = view2.getMeasuredHeight();
        }
        if ((i3 & 64) != 0) {
            i2 = view3.getMeasuredHeight();
        }
        return animUtils.crossFadeViews(view, view2, view3, animatorListenerAdapter, animatorListenerAdapter2, i, i2);
    }

    public static /* synthetic */ ValueAnimator fadeInAnimator$default(AnimUtils animUtils, View view, int i, AnimatorListenerAdapter animatorListenerAdapter, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = view.getResources().getInteger(R.integer.recommender_duration_slow);
        }
        if ((i2 & 4) != 0) {
            animatorListenerAdapter = null;
        }
        return animUtils.fadeInAnimator(view, i, animatorListenerAdapter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void resizeAnimator$lambda$0(View view, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "animation");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = iIntValue;
        view.setLayoutParams(layoutParams);
    }

    public static /* synthetic */ AnimatorSet snowballScaleUpAnimatorSet$default(AnimUtils animUtils, View view, AnimatorListenerAdapter animatorListenerAdapter, int i, Object obj) {
        if ((i & 2) != 0) {
            animatorListenerAdapter = null;
        }
        return animUtils.snowballScaleUpAnimatorSet(view, animatorListenerAdapter);
    }

    @NotNull
    public final AnimatorSet collapseContainerAndFadeInView(@NotNull ViewGroup container, @NotNull View primaryView) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(primaryView, "primaryView");
        ValueAnimator valueAnimatorResizeAnimator = resizeAnimator(container, container.getMeasuredHeight(), primaryView.getMeasuredHeight());
        ValueAnimator valueAnimatorFadeInAnimator$default = fadeInAnimator$default(this, primaryView, 0, null, 6, null);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(valueAnimatorResizeAnimator, valueAnimatorFadeInAnimator$default);
        return animatorSet;
    }

    @JvmOverloads
    @NotNull
    public final AnimatorSet crossFadeViews(@NotNull View view, @NotNull View view2, @NotNull View view3) {
        Intrinsics.checkNotNullParameter(view, "container");
        Intrinsics.checkNotNullParameter(view2, "outgoingView");
        Intrinsics.checkNotNullParameter(view3, "incomingView");
        return crossFadeViews$default(this, view, view2, view3, null, null, 0, 0, PriorityOrderConstantsGenieCards.NON_STANDARD_MULTIPLE_DAY_MULTIPLE_EXP_MULTIPLE_PARK_ORDER_LEVEL, null);
    }

    @JvmOverloads
    @NotNull
    public final ValueAnimator fadeInAnimator(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return fadeInAnimator$default(this, view, 0, null, 6, null);
    }

    @NotNull
    public final ValueAnimator fadeOutAnimator(@NotNull View view, int duration, @Nullable AnimatorListenerAdapter animatorListener) {
        Intrinsics.checkNotNullParameter(view, "view");
        Property property = View.ALPHA;
        Resources resources = view.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        float f = getFloat(resources, R.dimen.recommender_alpha_opaque);
        Resources resources2 = view.getResources();
        Intrinsics.checkNotNullExpressionValue(resources2, "getResources(...)");
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, f, getFloat(resources2, R.dimen.recommender_alpha_transparent));
        if (animatorListener != null) {
            objectAnimatorOfFloat.addListener(animatorListener);
        }
        objectAnimatorOfFloat.setDuration(duration);
        Intrinsics.checkNotNull(objectAnimatorOfFloat);
        return objectAnimatorOfFloat;
    }

    @NotNull
    public final AnimatorSet fadeOutViewAndExpandContainer(@NotNull View primaryView, @NotNull ViewGroup container, int initialHeight, int finalHeight) {
        Intrinsics.checkNotNullParameter(primaryView, "primaryView");
        Intrinsics.checkNotNullParameter(container, "container");
        ValueAnimator valueAnimatorResizeAnimator = resizeAnimator(container, initialHeight, finalHeight);
        ValueAnimator valueAnimatorFadeOutAnimator = fadeOutAnimator(primaryView, null);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(valueAnimatorFadeOutAnimator, valueAnimatorResizeAnimator);
        return animatorSet;
    }

    public final float getFloat(@NotNull Resources res, int resId) {
        Intrinsics.checkNotNullParameter(res, "res");
        TypedValue typedValue = new TypedValue();
        res.getValue(resId, typedValue, true);
        return typedValue.getFloat();
    }

    @NotNull
    public final ValueAnimator resizeAnimator(@NotNull final View view, int initialHeight, int finalHeight) {
        Intrinsics.checkNotNullParameter(view, "view");
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(initialHeight, finalHeight);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.disney.wdpro.recommender.core.utils.a
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                AnimUtils.resizeAnimator$lambda$0(view, valueAnimator);
            }
        });
        valueAnimatorOfInt.setDuration(view.getResources().getInteger(R.integer.recommender_duration_slow));
        Intrinsics.checkNotNull(valueAnimatorOfInt);
        return valueAnimatorOfInt;
    }

    @NotNull
    public final AnimatorSet snowballScaleDownAnimatorSet(@Nullable View view) {
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofFloat("scaleX", SCALE_UP_EXTRA), PropertyValuesHolder.ofFloat("scaleY", SCALE_UP_EXTRA));
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfPropertyValuesHolder, "ofPropertyValuesHolder(...)");
        ObjectAnimator objectAnimatorOfPropertyValuesHolder2 = ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofFloat("scaleX", SCALE_DOWN), PropertyValuesHolder.ofFloat("scaleY", SCALE_DOWN));
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfPropertyValuesHolder2, "ofPropertyValuesHolder(...)");
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(objectAnimatorOfPropertyValuesHolder, objectAnimatorOfPropertyValuesHolder2);
        return animatorSet;
    }

    @JvmOverloads
    @NotNull
    public final AnimatorSet snowballScaleUpAnimatorSet(@Nullable View view) {
        return snowballScaleUpAnimatorSet$default(this, view, null, 2, null);
    }

    @NotNull
    public final Animation translateAnimation(@NotNull Context context, float fromX, float toX, float fromY, float toY, @Nullable Animation.AnimationListener listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        TranslateAnimation translateAnimation = new TranslateAnimation(fromX, toX, fromY, toY);
        translateAnimation.setDuration(context.getResources().getInteger(R.integer.recommender_duration_slow));
        translateAnimation.setInterpolator(new AccelerateDecelerateInterpolator());
        if (listener != null) {
            translateAnimation.setAnimationListener(listener);
        }
        return translateAnimation;
    }

    @JvmOverloads
    @NotNull
    public final AnimatorSet crossFadeViews(@NotNull View view, @NotNull View view2, @NotNull View view3, @Nullable AnimatorListenerAdapter animatorListenerAdapter) {
        Intrinsics.checkNotNullParameter(view, "container");
        Intrinsics.checkNotNullParameter(view2, "outgoingView");
        Intrinsics.checkNotNullParameter(view3, "incomingView");
        return crossFadeViews$default(this, view, view2, view3, animatorListenerAdapter, null, 0, 0, 112, null);
    }

    @JvmOverloads
    @NotNull
    public final ValueAnimator fadeInAnimator(@NotNull View view, int i) {
        Intrinsics.checkNotNullParameter(view, "view");
        return fadeInAnimator$default(this, view, i, null, 4, null);
    }

    @JvmOverloads
    @NotNull
    public final AnimatorSet snowballScaleUpAnimatorSet(@Nullable View view, @Nullable AnimatorListenerAdapter listener) {
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofFloat("scaleX", SCALE_UP_EXTRA), PropertyValuesHolder.ofFloat("scaleY", SCALE_UP_EXTRA));
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfPropertyValuesHolder, "ofPropertyValuesHolder(...)");
        ObjectAnimator objectAnimatorOfPropertyValuesHolder2 = ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofFloat("scaleX", 1.0f), PropertyValuesHolder.ofFloat("scaleY", 1.0f));
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfPropertyValuesHolder2, "ofPropertyValuesHolder(...)");
        if (listener != null) {
            objectAnimatorOfPropertyValuesHolder2.addListener(listener);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(objectAnimatorOfPropertyValuesHolder, objectAnimatorOfPropertyValuesHolder2);
        return animatorSet;
    }

    @JvmOverloads
    @NotNull
    public final AnimatorSet crossFadeViews(@NotNull View view, @NotNull View view2, @NotNull View view3, @Nullable AnimatorListenerAdapter animatorListenerAdapter, @Nullable AnimatorListenerAdapter animatorListenerAdapter2) {
        Intrinsics.checkNotNullParameter(view, "container");
        Intrinsics.checkNotNullParameter(view2, "outgoingView");
        Intrinsics.checkNotNullParameter(view3, "incomingView");
        return crossFadeViews$default(this, view, view2, view3, animatorListenerAdapter, animatorListenerAdapter2, 0, 0, 96, null);
    }

    @JvmOverloads
    @NotNull
    public final ValueAnimator fadeInAnimator(@NotNull View view, int duration, @Nullable AnimatorListenerAdapter animatorListener) {
        Intrinsics.checkNotNullParameter(view, "view");
        Property property = View.ALPHA;
        Resources resources = view.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        float f = getFloat(resources, R.dimen.recommender_alpha_transparent);
        Resources resources2 = view.getResources();
        Intrinsics.checkNotNullExpressionValue(resources2, "getResources(...)");
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, f, getFloat(resources2, R.dimen.recommender_alpha_opaque));
        if (animatorListener != null) {
            objectAnimatorOfFloat.addListener(animatorListener);
        }
        objectAnimatorOfFloat.setDuration(duration);
        Intrinsics.checkNotNull(objectAnimatorOfFloat);
        return objectAnimatorOfFloat;
    }

    @JvmOverloads
    @NotNull
    public final AnimatorSet crossFadeViews(@NotNull View view, @NotNull View view2, @NotNull View view3, @Nullable AnimatorListenerAdapter animatorListenerAdapter, @Nullable AnimatorListenerAdapter animatorListenerAdapter2, int i) {
        Intrinsics.checkNotNullParameter(view, "container");
        Intrinsics.checkNotNullParameter(view2, "outgoingView");
        Intrinsics.checkNotNullParameter(view3, "incomingView");
        return crossFadeViews$default(this, view, view2, view3, animatorListenerAdapter, animatorListenerAdapter2, i, 0, 64, null);
    }

    @JvmOverloads
    @NotNull
    public final AnimatorSet crossFadeViews(@NotNull View container, @NotNull final View outgoingView, @NotNull View incomingView, @Nullable AnimatorListenerAdapter fadeOutListener, @Nullable AnimatorListenerAdapter fadeInListener, int outgoingViewHeight, int incomingViewHeight) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(outgoingView, "outgoingView");
        Intrinsics.checkNotNullParameter(incomingView, "incomingView");
        incomingView.setAlpha(SCALE_DOWN);
        incomingView.setVisibility(0);
        ValueAnimator valueAnimatorFadeOutAnimator = fadeOutAnimator(outgoingView, null);
        if (fadeOutListener != null) {
            valueAnimatorFadeOutAnimator.addListener(fadeOutListener);
        }
        ValueAnimator valueAnimatorFadeInAnimator$default = fadeInAnimator$default(this, incomingView, 0, null, 6, null);
        if (fadeInListener != null) {
            valueAnimatorFadeInAnimator$default.addListener(fadeInListener);
        }
        valueAnimatorFadeInAnimator$default.addListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.recommender.core.utils.AnimUtils.crossFadeViews.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                outgoingView.setVisibility(8);
            }
        });
        ValueAnimator valueAnimatorResizeAnimator = resizeAnimator(container, outgoingViewHeight, incomingViewHeight);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(valueAnimatorFadeOutAnimator, valueAnimatorResizeAnimator, valueAnimatorFadeInAnimator$default);
        animatorSet.setDuration(outgoingView.getContext().getResources().getInteger(R.integer.recommender_duration_slow));
        return animatorSet;
    }

    @NotNull
    public final ValueAnimator fadeOutAnimator(@NotNull View view, @Nullable AnimatorListenerAdapter animatorListener) {
        Intrinsics.checkNotNullParameter(view, "view");
        return fadeOutAnimator(view, view.getResources().getInteger(R.integer.recommender_duration_slow), animatorListener);
    }
}
