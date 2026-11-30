package com.disney.wdpro.support.util.annimations;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class FlipCardAnimationUtils {
    private static final float ALPHA_PERCENTAGE = 0.4f;
    private static final float ALPHA_START_VALUE = 1.0f;
    private static final long ANIMATION_DURATION_MS = 150;
    private static final int BACK_OF_CARD_INDEX = 1;
    public static final float CARD_POSITION = 0.0f;
    private static final float CENTER_DIVIDER = 2.0f;
    private static final int FRONT_OF_CARD_INDEX = 0;
    public static final float MID_FLIP_BACK_OF_CARD_POSITION = -90.0f;
    public static final float MID_FLIP_FRONT_OF_CARD_POSITION = 90.0f;
    private static final float SCALE_X_PERCENTAGE = 0.4f;
    private static final float SCALE_Y_PERCENTAGE = 0.4f;
    private static final float TOTAL_SCALE = 1.0f;
    private final FlippedViewVisibilityNotifier flippedViewVisibilityNotifier;

    public enum CurrentVisibleSide {
        BACK,
        FRONT
    }

    private static class FlipAnimationListener extends AnimatorListenerAdapter {
        private final View back;
        private int finalHeight;
        private final FlippedViewVisibilityNotifier flippedViewVisibilityNotifier;
        private final View front;
        private int initialHeight;
        private final ViewGroup view;

        public FlipAnimationListener(ViewGroup viewGroup, FlippedViewVisibilityNotifier flippedViewVisibilityNotifier) {
            this.view = viewGroup;
            this.front = viewGroup.getChildAt(0);
            this.back = viewGroup.getChildAt(1);
            this.flippedViewVisibilityNotifier = flippedViewVisibilityNotifier;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.front.getVisibility() == 0) {
                this.front.setVisibility(8);
                this.back.setVisibility(0);
                this.back.requestFocus();
                this.view.setRotationY(-90.0f);
                FlippedViewVisibilityNotifier flippedViewVisibilityNotifier = this.flippedViewVisibilityNotifier;
                if (flippedViewVisibilityNotifier != null) {
                    flippedViewVisibilityNotifier.onViewVisibilityChanged(this.view, CurrentVisibleSide.BACK);
                }
            } else {
                this.back.setVisibility(8);
                this.front.setVisibility(0);
                this.front.requestFocus();
                this.view.setRotationY(90.0f);
                FlippedViewVisibilityNotifier flippedViewVisibilityNotifier2 = this.flippedViewVisibilityNotifier;
                if (flippedViewVisibilityNotifier2 != null) {
                    flippedViewVisibilityNotifier2.onViewVisibilityChanged(this.view, CurrentVisibleSide.FRONT);
                }
            }
            float measuredWidth = this.view.getMeasuredWidth() / 2.0f;
            float measuredHeight = this.view.getMeasuredHeight() / 2.0f;
            this.view.setPivotX(measuredWidth);
            this.view.setPivotY(measuredHeight);
            this.view.setScaleX(0.4f);
            this.view.setScaleY(0.4f);
            this.view.setAlpha(0.4f);
            final ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.view, "rotationY", 0.0f);
            objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            final ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.view, "scaleX", 1.0f);
            objectAnimatorOfFloat2.setInterpolator(new AccelerateInterpolator());
            final ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.view, "scaleY", 1.0f);
            objectAnimatorOfFloat3.setInterpolator(new AccelerateInterpolator());
            final ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.view, "alpha", 1.0f);
            objectAnimatorOfFloat4.setInterpolator(new LinearInterpolator());
            final AnimatorSet animatorSet = new AnimatorSet();
            this.initialHeight = this.view.getMeasuredHeight();
            final ViewTreeObserver viewTreeObserver = this.view.getViewTreeObserver();
            viewTreeObserver.addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener() { // from class: com.disney.wdpro.support.util.annimations.FlipCardAnimationUtils.FlipAnimationListener.1
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public boolean onPreDraw() {
                    FlipAnimationListener flipAnimationListener = FlipAnimationListener.this;
                    flipAnimationListener.finalHeight = flipAnimationListener.view.getMeasuredHeight();
                    ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(FlipAnimationListener.this.initialHeight, FlipAnimationListener.this.finalHeight);
                    valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.disney.wdpro.support.util.annimations.FlipCardAnimationUtils.FlipAnimationListener.1.1
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public void onAnimationUpdate(ValueAnimator valueAnimator) {
                            int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                            ViewGroup.LayoutParams layoutParams = FlipAnimationListener.this.view.getLayoutParams();
                            layoutParams.height = iIntValue;
                            FlipAnimationListener.this.view.setLayoutParams(layoutParams);
                        }
                    });
                    valueAnimatorOfInt.addListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.support.util.annimations.FlipCardAnimationUtils.FlipAnimationListener.1.2
                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public void onAnimationEnd(Animator animator2) {
                            ViewGroup.LayoutParams layoutParams = FlipAnimationListener.this.view.getLayoutParams();
                            layoutParams.height = -2;
                            FlipAnimationListener.this.view.setLayoutParams(layoutParams);
                        }
                    });
                    valueAnimatorOfInt.setInterpolator(new AccelerateDecelerateInterpolator());
                    animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4, valueAnimatorOfInt);
                    animatorSet.setDuration(FlipCardAnimationUtils.ANIMATION_DURATION_MS);
                    animatorSet.start();
                    viewTreeObserver.removeOnPreDrawListener(this);
                    return FlipAnimationListener.this.view.getMeasuredHeight() != FlipAnimationListener.this.finalHeight;
                }
            });
        }
    }

    public interface FlippedViewVisibilityNotifier {
        void onViewVisibilityChanged(View view, CurrentVisibleSide currentVisibleSide);
    }

    public FlipCardAnimationUtils(FlippedViewVisibilityNotifier flippedViewVisibilityNotifier) {
        this.flippedViewVisibilityNotifier = flippedViewVisibilityNotifier;
    }

    public void flipCard(float f, float f2, ViewGroup viewGroup) {
        float measuredWidth = viewGroup.getMeasuredWidth() / 2.0f;
        viewGroup.setPivotY(viewGroup.getMeasuredHeight() / 2.0f);
        viewGroup.setPivotX(measuredWidth);
        viewGroup.setScaleX(1.0f);
        viewGroup.setScaleY(1.0f);
        viewGroup.setRotationY(f);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewGroup, "rotationY", f2);
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(viewGroup, "scaleX", 0.4f);
        objectAnimatorOfFloat2.setInterpolator(new DecelerateInterpolator());
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(viewGroup, "scaleY", 0.4f);
        objectAnimatorOfFloat3.setInterpolator(new DecelerateInterpolator());
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(viewGroup, "alpha", 0.4f);
        objectAnimatorOfFloat4.setInterpolator(new LinearInterpolator());
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4);
        animatorSet.setDuration(ANIMATION_DURATION_MS).addListener(new FlipAnimationListener(viewGroup, this.flippedViewVisibilityNotifier));
        animatorSet.start();
    }
}
