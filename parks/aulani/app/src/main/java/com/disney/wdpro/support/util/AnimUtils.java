package com.disney.wdpro.support.util;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.provider.Settings;
import android.util.Property;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import com.disney.wdpro.support.R;
import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class AnimUtils {
    public static final float ALPHA_ONE = 1.0f;
    public static final String ALPHA_PROPERTY_NAME = "alpha";
    public static final float ALPHA_ZERO = 0.0f;
    public static final int ANIMATION_FADE_IN = 1550;
    public static final int ANIMATION_FADE_OUT = 4500;
    public static final int DEGREE_0 = 0;
    public static final int DEGREE_45 = 45;
    public static final int DURATION_LONG = 500;
    public static final int DURATION_NORMAL = 350;
    public static final float ORIGIN_TRANSLATION = 0.0f;
    public static final int SECONDARY_VIEW_ANIMATION_DELAY = 500;

    private AnimUtils() {
        throw new IllegalStateException("Utility class");
    }

    public static ValueAnimator createExpandHeightAnimation(final View view) {
        view.measure(-1, -2);
        return createExpandHeightAnimation(view, view.getMeasuredHeight());
    }

    public static ValueAnimator createExpandHeightAnimation(final View view, int height) {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, height);
        valueAnimatorOfInt.setInterpolator(new LinearInterpolator());
        valueAnimatorOfInt.setDuration(350L);
        valueAnimatorOfInt.addUpdateListener(new OnUpdateHeightAnimationListener(view));
        return valueAnimatorOfInt;
    }

    public static ValueAnimator createCollapseHeightAnimation(final View view) {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(view.getMeasuredHeight(), 0);
        valueAnimatorOfInt.setInterpolator(new LinearInterpolator());
        valueAnimatorOfInt.setDuration(350L);
        valueAnimatorOfInt.addUpdateListener(new OnUpdateHeightAnimationListener(view));
        return valueAnimatorOfInt;
    }

    public static AnimatorSet animateRevealDownAnimationWithOthers(final View mainView, final Animator.AnimatorListener mainViewEndAnimatorLister, final View... secondaryViewsToMoveAlong) {
        mainView.setVisibility(0);
        mainView.measure(mainView.getLayoutParams().width, mainView.getLayoutParams().height);
        AnimatorSet animatorSet = new AnimatorSet();
        float measuredHeight = mainView.getMeasuredHeight();
        float dimension = mainView.getResources().getDimension(R.dimen.additional_reveal_animation_translation);
        float f = -measuredHeight;
        AnimatorSet.Builder builderPlay = animatorSet.play(createBouncingTranslationYAnimation(mainView, f, 0.0f, dimension, 500, mainViewEndAnimatorLister));
        for (View view : secondaryViewsToMoveAlong) {
            builderPlay.with(createBouncingTranslationYAnimation(view, f, 0.0f, dimension, 500, null));
        }
        return animatorSet;
    }

    public static AnimatorSet animateHideUpAnimationWithOthers(final View mainView, final Animator.AnimatorListener mainViewEndAnimatorLister, final View... secondaryViewsToMoveAlong) {
        AnimatorSet animatorSet = new AnimatorSet();
        float measuredHeight = mainView.getMeasuredHeight();
        float dimension = mainView.getResources().getDimension(R.dimen.additional_reveal_animation_translation);
        AnimatorSet.Builder builderPlay = animatorSet.play(createBouncingTranslationYAnimation(mainView, 0.0f, -measuredHeight, dimension, 500, mainViewEndAnimatorLister));
        for (View view : secondaryViewsToMoveAlong) {
            builderPlay.with(createBouncingTranslationYAnimation(view, 0.0f, 0.0f, dimension, 500, null)).after(500L);
        }
        return animatorSet;
    }

    public static ValueAnimator createBouncingTranslationYAnimation(final View view, final float startingPoint, final float endPoint, final float additionalBounce, final int duration, final Animator.AnimatorListener listener) {
        view.setTranslationY(startingPoint);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, additionalBounce);
        objectAnimatorOfFloat.setDuration((int) (((double) duration) * 0.8d));
        objectAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.support.util.AnimUtils.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, endPoint);
                objectAnimatorOfFloat2.setDuration((int) (((double) duration) * 0.2d));
                objectAnimatorOfFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
                Animator.AnimatorListener animatorListener = listener;
                if (animatorListener != null) {
                    objectAnimatorOfFloat2.addListener(animatorListener);
                }
                objectAnimatorOfFloat2.start();
            }
        });
        return objectAnimatorOfFloat;
    }

    public static AnimatorSet createExpandByFadingInAnimation(final View target) {
        target.measure(-1, -2);
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, target.getMeasuredHeight());
        valueAnimatorOfInt.setDuration(350L);
        valueAnimatorOfInt.setInterpolator(new LinearInterpolator());
        valueAnimatorOfInt.addUpdateListener(new OnUpdateHeightAnimationListener(target));
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(target, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.support.util.AnimUtils.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animation) {
                super.onAnimationStart(animation);
                target.setVisibility(0);
                target.setAlpha(0.0f);
            }
        });
        animatorSet.play(objectAnimatorOfFloat).after(valueAnimatorOfInt);
        return animatorSet;
    }

    public static AnimatorSet createCollapseByFadingOutAnimation(final View target) {
        target.measure(-1, -2);
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(target.getMeasuredHeight(), 0);
        valueAnimatorOfInt.setDuration(350L);
        valueAnimatorOfInt.setInterpolator(new LinearInterpolator());
        valueAnimatorOfInt.addUpdateListener(new OnUpdateHeightAnimationListener(target));
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(target, (Property<View, Float>) View.ALPHA, 1.0f, 0.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.support.util.AnimUtils.3
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                super.onAnimationEnd(animation);
                target.setVisibility(8);
            }
        });
        animatorSet.play(valueAnimatorOfInt).after(objectAnimatorOfFloat);
        return animatorSet;
    }

    public static class OnUpdateHeightAnimationListener implements ValueAnimator.AnimatorUpdateListener {
        private View viewToAnimate;

        public OnUpdateHeightAnimationListener(View viewToAnimate) {
            this.viewToAnimate = viewToAnimate;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator animation) {
            int iIntValue = ((Integer) animation.getAnimatedValue()).intValue();
            ViewGroup.LayoutParams layoutParams = this.viewToAnimate.getLayoutParams();
            layoutParams.height = iIntValue;
            this.viewToAnimate.setLayoutParams(layoutParams);
            ((ViewGroup) this.viewToAnimate.getParent()).getLayoutParams().height = -2;
            this.viewToAnimate.setLayoutParams(layoutParams);
        }
    }

    public static ObjectAnimator createFadeInObjectAnimator(Object target, Animator.AnimatorListener listener) {
        return createObjectAnimator(target, 0.0f, 1.0f, listener);
    }

    public static ObjectAnimator createFadeOutObjectAnimator(Object target, Animator.AnimatorListener listener) {
        return createObjectAnimator(target, 1.0f, 0.0f, listener);
    }

    private static ObjectAnimator createObjectAnimator(Object target, float fromAlpha, float toAlpha, Animator.AnimatorListener listener) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(target, ALPHA_PROPERTY_NAME, fromAlpha, toAlpha);
        objectAnimatorOfFloat.setDuration(350L);
        objectAnimatorOfFloat.addListener(listener);
        return objectAnimatorOfFloat;
    }

    public static Boolean isSystemAnimationDurationEnabled(Context context) {
        return Boolean.valueOf(getSystemAnimationValue(context, "animator_duration_scale") > 0.0f);
    }

    public static Boolean isSystemAnimationTransitionEnabled(Context context) {
        return Boolean.valueOf(getSystemAnimationValue(context, "transition_animation_scale") > 0.0f);
    }

    public static Boolean isSystemWindowAnimationEnabled(Context context) {
        return Boolean.valueOf(getSystemAnimationValue(context, "window_animation_scale") > 0.0f);
    }

    private static float getSystemAnimationValue(Context context, String propertyName) {
        Preconditions.checkNotNull(context, "The context should not be null");
        return Settings.Global.getFloat(context.getContentResolver(), propertyName, 1.0f);
    }

    public static ValueAnimator fadeOutAnimator(final View view) {
        return ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, getFloat(view.getResources(), R.dimen.alpha_opaque).floatValue(), getFloat(view.getResources(), R.dimen.alpha_transparent).floatValue());
    }

    public static ValueAnimator fadeInAnimator(final View view) {
        return ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, getFloat(view.getResources(), R.dimen.alpha_transparent).floatValue(), getFloat(view.getResources(), R.dimen.alpha_opaque).floatValue());
    }

    public static ValueAnimator fadeInAndVisibleAnimator(final View view) {
        ValueAnimator valueAnimatorFadeInAnimator = fadeInAnimator(view);
        valueAnimatorFadeInAnimator.addListener(new Animator.AnimatorListener() { // from class: com.disney.wdpro.support.util.AnimUtils.4
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animation) {
                view.setVisibility(0);
            }
        });
        return valueAnimatorFadeInAnimator;
    }

    public static ValueAnimator fadeOutAndGoneAnimator(final View view) {
        ValueAnimator valueAnimatorFadeOutAnimator = fadeOutAnimator(view);
        valueAnimatorFadeOutAnimator.addListener(new Animator.AnimatorListener() { // from class: com.disney.wdpro.support.util.AnimUtils.5
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                view.setVisibility(8);
            }
        });
        return valueAnimatorFadeOutAnimator;
    }

    public static ValueAnimator scaleToOriginalSizeAnimator(View view) {
        return ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, getFloat(view.getResources(), R.dimen.original_size_scale).floatValue());
    }

    public static void rotate(View view, float fromDegree, float toDegree, int speed) {
        rotate(view, fromDegree, toDegree, speed, null);
    }

    public static void rotate(View view, float fromDegree, float toDegree, int speed, Animation.AnimationListener listener) {
        RotateAnimation rotateAnimation = new RotateAnimation(fromDegree, toDegree, 1, 0.5f, 1, 0.5f);
        rotateAnimation.setDuration(speed);
        rotateAnimation.setFillAfter(true);
        rotateAnimation.setAnimationListener(listener);
        rotateAnimation.reset();
        view.clearAnimation();
        view.startAnimation(rotateAnimation);
    }

    public static void animate(Context context, int animResId, View view) {
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, animResId);
        if (animationLoadAnimation != null) {
            animationLoadAnimation.reset();
            view.clearAnimation();
            view.startAnimation(animationLoadAnimation);
        }
    }

    public static void animate(Context context, int animResId, View view, Animation.AnimationListener listener) {
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, animResId);
        if (animationLoadAnimation != null) {
            animationLoadAnimation.setAnimationListener(listener);
            animationLoadAnimation.reset();
            view.clearAnimation();
            view.startAnimation(animationLoadAnimation);
        }
    }

    public static void slideDown(View v, Context context) {
        animate(context, R.anim.slide_down, v);
    }

    public static void slideUp(final View v, Context context, int delayGone) {
        animate(context, R.anim.slide_up, v);
        v.postDelayed(new Runnable() { // from class: com.disney.wdpro.support.util.AnimUtils$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                v.setVisibility(8);
            }
        }, delayGone);
    }

    public static ObjectAnimator getFadeOutDisableObjectAnimator(View view, Resources res) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, getFloat(res, R.dimen.alpha_opaque).floatValue(), getFloat(res, R.dimen.alpha_medium).floatValue());
        objectAnimatorOfFloat.setDuration(res.getInteger(R.integer.anim_speed_medium));
        return objectAnimatorOfFloat;
    }

    public static ObjectAnimator getFadeInEnableObjectAnimator(View view, Resources res) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, getFloat(res, R.dimen.alpha_medium).floatValue(), getFloat(res, R.dimen.alpha_opaque).floatValue());
        objectAnimatorOfFloat.setDuration(res.getInteger(R.integer.anim_speed_medium));
        return objectAnimatorOfFloat;
    }

    public static float resetTranslationToOrigin(Resources res) {
        return getFloat(res, R.dimen.translation_origin).floatValue();
    }

    public static void fadeIn(final View view, Context context) {
        setVisibility(0, view);
        animate(context, android.R.anim.fade_in, view);
    }

    public static void fadeOut(final View view, Context context) {
        animate(context, android.R.anim.fade_out, view);
    }

    private static void setVisibility(int nextState, View v) {
        if (nextState == 0) {
            v.setVisibility(0);
        }
    }

    private static Float getFloat(Resources res, int resId) {
        TypedValue typedValue = new TypedValue();
        res.getValue(resId, typedValue, true);
        return Float.valueOf(typedValue.getFloat());
    }

    public static void setAlphaAnimation(final View v) {
        v.setAlpha(0.0f);
        v.setVisibility(0);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(v, ALPHA_PROPERTY_NAME, 1.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(4500L);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(v, ALPHA_PROPERTY_NAME, 0.0f, 1.0f);
        objectAnimatorOfFloat2.setDuration(1550L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(objectAnimatorOfFloat).after(objectAnimatorOfFloat2);
        animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.support.util.AnimUtils.6
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                super.onAnimationEnd(animation);
                v.setVisibility(8);
            }
        });
        animatorSet.start();
    }

    public static void setAlphaAnimation(final View v, int timeInMs) {
        v.setAlpha(0.0f);
        v.setVisibility(0);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(v, ALPHA_PROPERTY_NAME, 1.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(timeInMs);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(v, ALPHA_PROPERTY_NAME, 0.0f, 1.0f);
        objectAnimatorOfFloat2.setDuration(1550L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(objectAnimatorOfFloat).after(objectAnimatorOfFloat2);
        animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.support.util.AnimUtils.7
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                super.onAnimationEnd(animation);
                v.setVisibility(8);
            }
        });
        animatorSet.start();
    }
}
