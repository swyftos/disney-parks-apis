package com.disney.wdpro.support.util.animation;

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
import com.disney.wdpro.support.util.AnimUtils;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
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

    public interface FlippedViewVisibilityNotifier {
        void onViewVisibilityChanged(View selectedView, CurrentVisibleSide newVisibleSide);
    }

    public FlipCardAnimationUtils(FlippedViewVisibilityNotifier notifier) {
        this.flippedViewVisibilityNotifier = notifier;
    }

    public void flipCard(float start, float end, final ViewGroup viewGroup) {
        viewGroup.setPivotX(viewGroup.getMeasuredWidth() / 2.0f);
        viewGroup.setScaleX(1.0f);
        viewGroup.setScaleY(1.0f);
        viewGroup.setRotationY(start);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewGroup, "rotationY", end);
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(viewGroup, "scaleX", 0.4f);
        objectAnimatorOfFloat2.setInterpolator(new DecelerateInterpolator());
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(viewGroup, "scaleY", 0.4f);
        objectAnimatorOfFloat3.setInterpolator(new DecelerateInterpolator());
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(viewGroup, AnimUtils.ALPHA_PROPERTY_NAME, 0.4f);
        objectAnimatorOfFloat4.setInterpolator(new LinearInterpolator());
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4);
        animatorSet.setDuration(ANIMATION_DURATION_MS).addListener(new FlipAnimationListener(viewGroup, this.flippedViewVisibilityNotifier));
        animatorSet.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class FlipAnimationListener extends AnimatorListenerAdapter {
        private final View back;
        private int finalHeight;
        private final FlippedViewVisibilityNotifier flippedViewVisibilityNotifier;
        private final View front;
        private int initialHeight;
        private final ViewGroup view;

        public FlipAnimationListener(ViewGroup view, FlippedViewVisibilityNotifier flippedViewNotifier) {
            this.view = view;
            this.front = view.getChildAt(0);
            this.back = view.getChildAt(1);
            this.flippedViewVisibilityNotifier = flippedViewNotifier;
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
            this.view.setPivotX(this.view.getMeasuredWidth() / 2.0f);
            this.view.setScaleX(0.4f);
            this.view.setScaleY(0.4f);
            this.view.setAlpha(0.4f);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.view, "rotationY", 0.0f);
            objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.view, "scaleX", 1.0f);
            objectAnimatorOfFloat2.setInterpolator(new AccelerateInterpolator());
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.view, "scaleY", 1.0f);
            objectAnimatorOfFloat3.setInterpolator(new AccelerateInterpolator());
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.view, AnimUtils.ALPHA_PROPERTY_NAME, 1.0f);
            objectAnimatorOfFloat4.setInterpolator(new LinearInterpolator());
            AnimatorSet animatorSet = new AnimatorSet();
            this.initialHeight = this.view.getMeasuredHeight();
            ViewTreeObserver viewTreeObserver = this.view.getViewTreeObserver();
            viewTreeObserver.addOnPreDrawListener(new AnonymousClass1(animatorSet, objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4, viewTreeObserver));
        }

        /* JADX INFO: renamed from: com.disney.wdpro.support.util.animation.FlipCardAnimationUtils$FlipAnimationListener$1, reason: invalid class name */
        class AnonymousClass1 implements ViewTreeObserver.OnPreDrawListener {
            final /* synthetic */ ObjectAnimator val$alpha;
            final /* synthetic */ ViewTreeObserver val$observer;
            final /* synthetic */ ObjectAnimator val$rotation;
            final /* synthetic */ ObjectAnimator val$scaleX;
            final /* synthetic */ ObjectAnimator val$scaleY;
            final /* synthetic */ AnimatorSet val$set;

            AnonymousClass1(final AnimatorSet val$set, final ObjectAnimator val$rotation, final ObjectAnimator val$scaleX, final ObjectAnimator val$scaleY, final ObjectAnimator val$alpha, final ViewTreeObserver val$observer) {
                this.val$set = val$set;
                this.val$rotation = val$rotation;
                this.val$scaleX = val$scaleX;
                this.val$scaleY = val$scaleY;
                this.val$alpha = val$alpha;
                this.val$observer = val$observer;
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                FlipAnimationListener flipAnimationListener = FlipAnimationListener.this;
                flipAnimationListener.finalHeight = flipAnimationListener.view.getMeasuredHeight();
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(FlipAnimationListener.this.initialHeight, FlipAnimationListener.this.finalHeight);
                valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.disney.wdpro.support.util.animation.FlipCardAnimationUtils$FlipAnimationListener$1$$ExternalSyntheticLambda0
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        this.f$0.m137x23f26ce7(valueAnimator);
                    }
                });
                valueAnimatorOfInt.addListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.support.util.animation.FlipCardAnimationUtils.FlipAnimationListener.1.1
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        ViewGroup.LayoutParams layoutParams = FlipAnimationListener.this.view.getLayoutParams();
                        layoutParams.height = -2;
                        FlipAnimationListener.this.view.setLayoutParams(layoutParams);
                    }
                });
                valueAnimatorOfInt.setInterpolator(new AccelerateDecelerateInterpolator());
                this.val$set.playTogether(this.val$rotation, this.val$scaleX, this.val$scaleY, this.val$alpha, valueAnimatorOfInt);
                this.val$set.setDuration(FlipCardAnimationUtils.ANIMATION_DURATION_MS);
                this.val$set.start();
                this.val$observer.removeOnPreDrawListener(this);
                return FlipAnimationListener.this.view.getMeasuredHeight() != FlipAnimationListener.this.finalHeight;
            }

            /* JADX INFO: renamed from: lambda$onPreDraw$0$com-disney-wdpro-support-util-animation-FlipCardAnimationUtils$FlipAnimationListener$1, reason: not valid java name */
            /* synthetic */ void m137x23f26ce7(ValueAnimator valueAnimator) {
                int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ViewGroup.LayoutParams layoutParams = FlipAnimationListener.this.view.getLayoutParams();
                layoutParams.height = iIntValue;
                FlipAnimationListener.this.view.setLayoutParams(layoutParams);
            }
        }
    }
}
