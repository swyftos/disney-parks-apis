package com.disney.wdpro.opp.dine.ui.util;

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
import com.disney.wdpro.opp.dine.R;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public final class AnimUtils {
    public static final long CART_INTERSTITIAL_TRANSITION_ANIM_TIME = 1000;
    public static final float SCALE_DOWN = 0.0f;
    public static final float SCALE_UP = 1.0f;
    private static final float SCALE_UP_EXTRA = 1.05f;

    private AnimUtils() {
    }

    public static AnimatorSet collapseContainerAndFadeInView(ViewGroup viewGroup, View view) {
        ValueAnimator valueAnimatorResizeAnimator = resizeAnimator(viewGroup, viewGroup.getMeasuredHeight(), view.getMeasuredHeight());
        ValueAnimator valueAnimatorFadeInAnimator = fadeInAnimator(view);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(valueAnimatorResizeAnimator, valueAnimatorFadeInAnimator);
        return animatorSet;
    }

    public static AnimatorSet crossFadeViews(View view, View view2, View view3) {
        return crossFadeViews(view, view2, view3, null, null, view2.getMeasuredHeight(), view3.getMeasuredHeight());
    }

    public static ValueAnimator fadeInAnimator(View view, int i, AnimatorListenerAdapter animatorListenerAdapter) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, getFloat(view.getResources(), R.dimen.opp_alpha_transparent), getFloat(view.getResources(), R.dimen.opp_alpha_opaque));
        if (animatorListenerAdapter != null) {
            objectAnimatorOfFloat.addListener(animatorListenerAdapter);
        }
        objectAnimatorOfFloat.setDuration(i);
        return objectAnimatorOfFloat;
    }

    public static ValueAnimator fadeOutAnimator(View view, int i, AnimatorListenerAdapter animatorListenerAdapter) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, getFloat(view.getResources(), R.dimen.opp_alpha_opaque), getFloat(view.getResources(), R.dimen.opp_alpha_transparent));
        if (animatorListenerAdapter != null) {
            objectAnimatorOfFloat.addListener(animatorListenerAdapter);
        }
        objectAnimatorOfFloat.setDuration(i);
        return objectAnimatorOfFloat;
    }

    public static AnimatorSet fadeOutViewAndExpandContainer(View view, ViewGroup viewGroup, int i, int i2) {
        ValueAnimator valueAnimatorResizeAnimator = resizeAnimator(viewGroup, i, i2);
        ValueAnimator valueAnimatorFadeOutAnimator = fadeOutAnimator(view, null);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(valueAnimatorFadeOutAnimator, valueAnimatorResizeAnimator);
        return animatorSet;
    }

    public static float getFloat(Resources resources, int i) {
        TypedValue typedValue = new TypedValue();
        resources.getValue(i, typedValue, true);
        return typedValue.getFloat();
    }

    public static ValueAnimator resizeAnimator(final View view, int i, int i2) {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i, i2);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.disney.wdpro.opp.dine.ui.util.AnimUtils.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                layoutParams.height = iIntValue;
                view.setLayoutParams(layoutParams);
            }
        });
        valueAnimatorOfInt.setDuration(view.getResources().getInteger(R.integer.opp_dine_duration_slow));
        return valueAnimatorOfInt;
    }

    public static AnimatorSet snowballScaleDownAnimatorSet(View view) {
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofFloat("scaleX", SCALE_UP_EXTRA), PropertyValuesHolder.ofFloat("scaleY", SCALE_UP_EXTRA));
        ObjectAnimator objectAnimatorOfPropertyValuesHolder2 = ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofFloat("scaleX", SCALE_DOWN), PropertyValuesHolder.ofFloat("scaleY", SCALE_DOWN));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(objectAnimatorOfPropertyValuesHolder, objectAnimatorOfPropertyValuesHolder2);
        return animatorSet;
    }

    public static AnimatorSet snowballScaleUpAnimatorSet(View view) {
        return snowballScaleUpAnimatorSet(view, null);
    }

    public static Animation translateAnimation(Context context, float f, float f2, float f3, float f4, Animation.AnimationListener animationListener) {
        TranslateAnimation translateAnimation = new TranslateAnimation(f, f2, f3, f4);
        translateAnimation.setDuration(context.getResources().getInteger(R.integer.opp_dine_duration_slow));
        translateAnimation.setInterpolator(new AccelerateDecelerateInterpolator());
        if (animationListener != null) {
            translateAnimation.setAnimationListener(animationListener);
        }
        return translateAnimation;
    }

    public static AnimatorSet snowballScaleUpAnimatorSet(View view, AnimatorListenerAdapter animatorListenerAdapter) {
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofFloat("scaleX", SCALE_UP_EXTRA), PropertyValuesHolder.ofFloat("scaleY", SCALE_UP_EXTRA));
        ObjectAnimator objectAnimatorOfPropertyValuesHolder2 = ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofFloat("scaleX", 1.0f), PropertyValuesHolder.ofFloat("scaleY", 1.0f));
        if (animatorListenerAdapter != null) {
            objectAnimatorOfPropertyValuesHolder2.addListener(animatorListenerAdapter);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(objectAnimatorOfPropertyValuesHolder, objectAnimatorOfPropertyValuesHolder2);
        return animatorSet;
    }

    public static AnimatorSet crossFadeViews(View view, final View view2, View view3, AnimatorListenerAdapter animatorListenerAdapter, AnimatorListenerAdapter animatorListenerAdapter2, int i, int i2) {
        view3.setAlpha(SCALE_DOWN);
        view3.setVisibility(0);
        ValueAnimator valueAnimatorFadeOutAnimator = fadeOutAnimator(view2, null);
        if (animatorListenerAdapter != null) {
            valueAnimatorFadeOutAnimator.addListener(animatorListenerAdapter);
        }
        ValueAnimator valueAnimatorFadeInAnimator = fadeInAnimator(view3);
        if (animatorListenerAdapter2 != null) {
            valueAnimatorFadeInAnimator.addListener(animatorListenerAdapter2);
        }
        valueAnimatorFadeInAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.opp.dine.ui.util.AnimUtils.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                view2.setVisibility(8);
            }
        });
        ValueAnimator valueAnimatorResizeAnimator = resizeAnimator(view, i, i2);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(valueAnimatorFadeOutAnimator, valueAnimatorResizeAnimator, valueAnimatorFadeInAnimator);
        animatorSet.setDuration(view2.getContext().getResources().getInteger(R.integer.opp_dine_duration_slow));
        return animatorSet;
    }

    public static ValueAnimator fadeInAnimator(View view) {
        return fadeInAnimator(view, view.getResources().getInteger(R.integer.opp_dine_duration_slow), null);
    }

    public static ValueAnimator fadeOutAnimator(View view, AnimatorListenerAdapter animatorListenerAdapter) {
        return fadeOutAnimator(view, view.getResources().getInteger(R.integer.opp_dine_duration_slow), animatorListenerAdapter);
    }
}
