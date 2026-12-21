package com.go.disney.disneycruise.athome.views;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.athome.utils.Utils;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class StackItemContainer extends FrameLayout {
    private static final int ANIM_DURATION = 350;
    private LoadLottieAnimationView acknowledgementLottie;
    private boolean isLottieEnded;

    public interface AnimationListener {
        void onLottieAnimationEnd();

        void onOutAnimationEnd();

        void onOutAnimationStart();
    }

    public StackItemContainer(Context context) {
        super(context);
        this.isLottieEnded = true;
    }

    public StackItemContainer(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.isLottieEnded = true;
    }

    public StackItemContainer(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.isLottieEnded = true;
    }

    public void showCard() {
        ViewGroup viewGroup = (ViewGroup) getChildAt(0);
        viewGroup.setAlpha(0.0f);
        View childAt = viewGroup.getChildAt(0);
        childAt.setAlpha(0.0f);
        setVisibility(0);
        Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(getContext(), R.animator.scale_in);
        animatorLoadAnimator.setDuration(350L);
        animatorLoadAnimator.setTarget(viewGroup);
        animatorLoadAnimator.setInterpolator(new AccelerateDecelerateInterpolator());
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(childAt, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(350L);
        objectAnimatorOfFloat.setInterpolator(new AccelerateInterpolator());
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(objectAnimatorOfFloat).after(animatorLoadAnimator);
        animatorSet.start();
    }

    public void removeCard(final AnimationListener listener) {
        this.isLottieEnded = false;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, (Property<StackItemContainer, Float>) View.TRANSLATION_X, -Utils.getDeviceWidth());
        objectAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        objectAnimatorOfFloat.setDuration(350L);
        objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.go.disney.disneycruise.athome.views.StackItemContainer.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator anim) {
                super.onAnimationEnd(anim);
                listener.onOutAnimationEnd();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator anim) {
                super.onAnimationStart(anim);
                listener.onOutAnimationStart();
            }
        });
        objectAnimatorOfFloat.start();
    }

    public void showAcknowledgementLottie(final AnimationListener lottieAnimationListener) {
        final ViewGroup viewGroup = (ViewGroup) getChildAt(0);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewGroup.getChildAt(0), (Property<View, Float>) View.ALPHA, 0.0f);
        objectAnimatorOfFloat.setDuration(350L);
        objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.go.disney.disneycruise.athome.views.StackItemContainer.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                StackItemContainer.this.acknowledgementLottie = new LoadLottieAnimationView(viewGroup.getContext());
                viewGroup.addView(StackItemContainer.this.acknowledgementLottie);
                StackItemContainer.this.acknowledgementLottie.playLottie("Acknowledgement_Android.json", true);
                StackItemContainer.this.acknowledgementLottie.addAnimatorListener(new AnimatorListenerAdapter() { // from class: com.go.disney.disneycruise.athome.views.StackItemContainer.2.1
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animation2) {
                        lottieAnimationListener.onLottieAnimationEnd();
                    }
                });
            }
        });
        objectAnimatorOfFloat.start();
    }

    public void resumeLottieAnimation() {
        LoadLottieAnimationView loadLottieAnimationView = this.acknowledgementLottie;
        if (loadLottieAnimationView == null || loadLottieAnimationView.isAnimating() || !this.isLottieEnded) {
            return;
        }
        this.acknowledgementLottie.resumeAnimation();
    }
}
