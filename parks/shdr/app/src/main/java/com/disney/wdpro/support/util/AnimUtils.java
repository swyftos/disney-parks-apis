package com.disney.wdpro.support.util;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import com.disney.wdpro.support.R;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class AnimUtils {
    public static final int DEGREE_0 = 0;
    public static final int DEGREE_45 = 45;
    public static final int DURATION_LONG = 500;
    public static final int DURATION_NORMAL = 350;
    public static final float ORIGIN_TRANSLATION = 0.0f;
    public static final int SECONDARY_VIEW_ANIMATION_DELAY = 500;

    public static class OnUpdateHeightAnimationListener implements ValueAnimator.AnimatorUpdateListener {
        private View viewToAnimate;

        public OnUpdateHeightAnimationListener(View view) {
            this.viewToAnimate = view;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            ViewGroup.LayoutParams layoutParams = this.viewToAnimate.getLayoutParams();
            layoutParams.height = iIntValue;
            this.viewToAnimate.setLayoutParams(layoutParams);
            ((ViewGroup) this.viewToAnimate.getParent()).getLayoutParams().height = -2;
            this.viewToAnimate.setLayoutParams(layoutParams);
        }
    }

    public static AnimatorSet animateHideUpAnimationWithOthers(View view, Animator.AnimatorListener animatorListener, View... viewArr) {
        AnimatorSet animatorSet = new AnimatorSet();
        float measuredHeight = view.getMeasuredHeight();
        float dimension = view.getResources().getDimension(R.dimen.additional_reveal_animation_translation);
        AnimatorSet.Builder builderPlay = animatorSet.play(createBouncingTranslationYAnimation(view, 0.0f, -measuredHeight, dimension, 500, animatorListener));
        for (View view2 : viewArr) {
            builderPlay.with(createBouncingTranslationYAnimation(view2, 0.0f, 0.0f, dimension, 500, null)).after(500L);
        }
        return animatorSet;
    }

    public static AnimatorSet animateRevealDownAnimationWithOthers(View view, Animator.AnimatorListener animatorListener, View... viewArr) {
        view.setVisibility(0);
        view.measure(view.getLayoutParams().width, view.getLayoutParams().height);
        AnimatorSet animatorSet = new AnimatorSet();
        float measuredHeight = view.getMeasuredHeight();
        float dimension = view.getResources().getDimension(R.dimen.additional_reveal_animation_translation);
        float f = -measuredHeight;
        AnimatorSet.Builder builderPlay = animatorSet.play(createBouncingTranslationYAnimation(view, f, 0.0f, dimension, 500, animatorListener));
        for (View view2 : viewArr) {
            builderPlay.with(createBouncingTranslationYAnimation(view2, f, 0.0f, dimension, 500, null));
        }
        return animatorSet;
    }

    public static ValueAnimator createBouncingTranslationYAnimation(final View view, float f, final float f2, float f3, final int i, final Animator.AnimatorListener animatorListener) {
        view.setTranslationY(f);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, f3);
        objectAnimatorOfFloat.setDuration((int) (((double) i) * 0.8d));
        objectAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.support.util.AnimUtils.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, f2);
                objectAnimatorOfFloat2.setDuration((int) (((double) i) * 0.2d));
                objectAnimatorOfFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
                Animator.AnimatorListener animatorListener2 = animatorListener;
                if (animatorListener2 != null) {
                    objectAnimatorOfFloat2.addListener(animatorListener2);
                }
                objectAnimatorOfFloat2.start();
            }
        });
        return objectAnimatorOfFloat;
    }

    public static ValueAnimator createCollapseHeightAnimation(View view) {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(view.getMeasuredHeight(), 0);
        valueAnimatorOfInt.setInterpolator(new LinearInterpolator());
        valueAnimatorOfInt.setDuration(350L);
        valueAnimatorOfInt.addUpdateListener(new OnUpdateHeightAnimationListener(view));
        return valueAnimatorOfInt;
    }

    public static ValueAnimator createExpandHeightAnimation(View view) {
        view.measure(-1, -2);
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, view.getMeasuredHeight());
        valueAnimatorOfInt.setInterpolator(new LinearInterpolator());
        valueAnimatorOfInt.setDuration(350L);
        valueAnimatorOfInt.addUpdateListener(new OnUpdateHeightAnimationListener(view));
        return valueAnimatorOfInt;
    }

    public static void rotate(View view, float f, float f2, int i) {
        rotate(view, f, f2, i, null);
    }

    public static void rotate(View view, float f, float f2, int i, Animation.AnimationListener animationListener) {
        RotateAnimation rotateAnimation = new RotateAnimation(f, f2, 1, 0.5f, 1, 0.5f);
        rotateAnimation.setDuration(i);
        rotateAnimation.setFillAfter(true);
        rotateAnimation.setAnimationListener(animationListener);
        rotateAnimation.reset();
        view.clearAnimation();
        view.startAnimation(rotateAnimation);
    }
}
