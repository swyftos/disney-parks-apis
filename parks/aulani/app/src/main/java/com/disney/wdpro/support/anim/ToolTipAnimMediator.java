package com.disney.wdpro.support.anim;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.ScaleAnimation;
import android.view.animation.Transformation;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class ToolTipAnimMediator {
    public static final int DURATION_CLOSING = 300;
    public static final int DURATION_SCALE = 250;
    public static final float PIVOT_Y = 1.0f;
    public static final float SCALE_FROM_X = 1.0f;
    public static final float SCALE_FROM_Y = 1.0f;
    public static final float SCALE_TO_X = 0.0f;
    public static final float SCALE_TO_Y = 0.0f;
    private final View tooltipView;

    private ToolTipAnimMediator(View tooltipView) {
        this.tooltipView = tooltipView;
    }

    public static ToolTipAnimMediator with(View tooltipView) {
        return new ToolTipAnimMediator(tooltipView);
    }

    public void fadeOutArrow(Animation.AnimationListener animationListener) {
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setInterpolator(new AccelerateInterpolator());
        alphaAnimation.setDuration(300L);
        alphaAnimation.setAnimationListener(animationListener);
        this.tooltipView.startAnimation(alphaAnimation);
    }

    public void animateTooltip(float pivotX, Animation.AnimationListener animationListener) {
        AnimationSet animationSet = new AnimationSet(true);
        animationSet.addAnimation(scaleAnimation(pivotX));
        animationSet.addAnimation(slideUpAnimation());
        animationSet.setAnimationListener(animationListener);
        this.tooltipView.startAnimation(animationSet);
    }

    private Animation scaleAnimation(float pivotX) {
        ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 0.0f, 1.0f, 0.0f, 1, pivotX, 1, 1.0f);
        scaleAnimation.setInterpolator(new AccelerateDecelerateInterpolator());
        scaleAnimation.setDuration(250L);
        return scaleAnimation;
    }

    private Animation slideUpAnimation() {
        final int measuredHeight = this.tooltipView.getMeasuredHeight();
        Animation animation = new Animation() { // from class: com.disney.wdpro.support.anim.ToolTipAnimMediator.1
            @Override // android.view.animation.Animation
            public boolean willChangeBounds() {
                return true;
            }

            @Override // android.view.animation.Animation
            protected void applyTransformation(float interpolatedTime, Transformation t) {
                if (interpolatedTime == 1.0f) {
                    ToolTipAnimMediator.this.tooltipView.setVisibility(8);
                    return;
                }
                ViewGroup.LayoutParams layoutParams = ToolTipAnimMediator.this.tooltipView.getLayoutParams();
                int i = measuredHeight;
                layoutParams.height = i - ((int) (i * interpolatedTime));
                ToolTipAnimMediator.this.tooltipView.requestLayout();
            }
        };
        long j = this.tooltipView.getLayoutParams().height + DURATION_CLOSING;
        animation.setDuration(j);
        animation.setStartOffset(j);
        return animation;
    }
}
