package com.disney.wdpro.base_sales_ui_lib.utils;

import android.animation.Animator;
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

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class FlipCardAnimationUtils {
    private static final int BACK_OF_CARD_INDEX = 1;
    private static final float CERO_POINT_FOUR = 0.4f;
    private static final long DURATION_MILLIS = 150;
    private static final int FRONT_OF_CARD_INDEX = 0;
    private final FlippedViewVisibilityNotifier flippedViewVisibilityNotifier;

    public enum CurrentVisibleSide {
        BACK,
        FRONT
    }

    private static class FlipAnimationListener implements Animator.AnimatorListener {
        private final View back;
        private int finalHeight;
        private final FlippedViewVisibilityNotifier flippedViewVisibilityNotifier;
        private final View front;
        private int initialHeight;
        private final ViewGroup view;

        FlipAnimationListener(ViewGroup viewGroup, FlippedViewVisibilityNotifier flippedViewVisibilityNotifier) {
            this.view = viewGroup;
            this.front = viewGroup.getChildAt(0);
            this.back = viewGroup.getChildAt(1);
            this.flippedViewVisibilityNotifier = flippedViewVisibilityNotifier;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.front.getVisibility() == 0) {
                this.front.setVisibility(8);
                this.back.setVisibility(0);
                this.back.requestFocus();
                this.view.setRotationY(FlipDegrees.MID_FLIP_BACK_OF_CARD_POSITION.getDegrees());
                FlippedViewVisibilityNotifier flippedViewVisibilityNotifier = this.flippedViewVisibilityNotifier;
                if (flippedViewVisibilityNotifier != null) {
                    flippedViewVisibilityNotifier.onViewVisibilityChanged(this.view, CurrentVisibleSide.BACK);
                }
            } else {
                this.back.setVisibility(8);
                this.front.setVisibility(0);
                this.front.requestFocus();
                this.view.setRotationY(FlipDegrees.MID_FLIP_FRONT_OF_CARD_POSITION.getDegrees());
                FlippedViewVisibilityNotifier flippedViewVisibilityNotifier2 = this.flippedViewVisibilityNotifier;
                if (flippedViewVisibilityNotifier2 != null) {
                    flippedViewVisibilityNotifier2.onViewVisibilityChanged(this.view, CurrentVisibleSide.FRONT);
                }
            }
            this.view.setPivotX(this.view.getMeasuredWidth() / 2.0f);
            this.view.setScaleX(FlipCardAnimationUtils.CERO_POINT_FOUR);
            this.view.setScaleY(FlipCardAnimationUtils.CERO_POINT_FOUR);
            this.view.setAlpha(FlipCardAnimationUtils.CERO_POINT_FOUR);
            final ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.view, "rotationY", FlipDegrees.CARD_POSITION.getDegrees());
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
            viewTreeObserver.addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener() { // from class: com.disney.wdpro.base_sales_ui_lib.utils.FlipCardAnimationUtils.FlipAnimationListener.1
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public boolean onPreDraw() {
                    FlipAnimationListener flipAnimationListener = FlipAnimationListener.this;
                    flipAnimationListener.finalHeight = flipAnimationListener.view.getMeasuredHeight();
                    ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(FlipAnimationListener.this.initialHeight, FlipAnimationListener.this.finalHeight);
                    valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.disney.wdpro.base_sales_ui_lib.utils.FlipCardAnimationUtils.FlipAnimationListener.1.1
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public void onAnimationUpdate(ValueAnimator valueAnimator) {
                            int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                            ViewGroup.LayoutParams layoutParams = FlipAnimationListener.this.view.getLayoutParams();
                            layoutParams.height = iIntValue;
                            FlipAnimationListener.this.view.setLayoutParams(layoutParams);
                        }
                    });
                    valueAnimatorOfInt.addListener(new Animator.AnimatorListener() { // from class: com.disney.wdpro.base_sales_ui_lib.utils.FlipCardAnimationUtils.FlipAnimationListener.1.2
                        @Override // android.animation.Animator.AnimatorListener
                        public void onAnimationCancel(Animator animator2) {
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public void onAnimationEnd(Animator animator2) {
                            ViewGroup.LayoutParams layoutParams = FlipAnimationListener.this.view.getLayoutParams();
                            layoutParams.height = -2;
                            FlipAnimationListener.this.view.setLayoutParams(layoutParams);
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public void onAnimationRepeat(Animator animator2) {
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public void onAnimationStart(Animator animator2) {
                        }
                    });
                    valueAnimatorOfInt.setInterpolator(new AccelerateDecelerateInterpolator());
                    animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4, valueAnimatorOfInt);
                    animatorSet.setDuration(FlipCardAnimationUtils.DURATION_MILLIS);
                    animatorSet.start();
                    viewTreeObserver.removeOnPreDrawListener(this);
                    return FlipAnimationListener.this.view.getMeasuredHeight() != FlipAnimationListener.this.finalHeight;
                }
            });
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    public enum FlipDegrees {
        CARD_POSITION(0.0f),
        MID_FLIP_FRONT_OF_CARD_POSITION(90.0f),
        MID_FLIP_BACK_OF_CARD_POSITION(-90.0f);

        private final float degrees;

        FlipDegrees(float f) {
            this.degrees = f;
        }

        public float getDegrees() {
            return this.degrees;
        }
    }

    public interface FlippedViewVisibilityNotifier {
        void onViewVisibilityChanged(View view, CurrentVisibleSide currentVisibleSide);
    }

    public FlipCardAnimationUtils(FlippedViewVisibilityNotifier flippedViewVisibilityNotifier) {
        this.flippedViewVisibilityNotifier = flippedViewVisibilityNotifier;
    }

    public void flipCard(float f, float f2, ViewGroup viewGroup) {
        viewGroup.setPivotX(viewGroup.getMeasuredWidth() / 2.0f);
        viewGroup.setScaleX(1.0f);
        viewGroup.setScaleY(1.0f);
        viewGroup.setRotationY(f);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewGroup, "rotationY", f2);
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(viewGroup, "scaleX", CERO_POINT_FOUR);
        objectAnimatorOfFloat2.setInterpolator(new DecelerateInterpolator());
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(viewGroup, "scaleY", CERO_POINT_FOUR);
        objectAnimatorOfFloat3.setInterpolator(new DecelerateInterpolator());
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(viewGroup, "alpha", CERO_POINT_FOUR);
        objectAnimatorOfFloat4.setInterpolator(new LinearInterpolator());
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4);
        animatorSet.setDuration(DURATION_MILLIS).addListener(new FlipAnimationListener(viewGroup, this.flippedViewVisibilityNotifier));
        animatorSet.start();
    }
}
