package com.microblink.blinkcard.fragment.overlay;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.microblink.blinkcard.library.R;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class TooltipManager {
    private final CountDownTimer IlIllIlIIl;
    private AnimatorSet IllIIIIllI;
    private boolean lIlIIIIlIl;
    private AnimatorSet llIIIlllll;
    private final View llIIlIlIIl;
    private final Handler IllIIIllII = new Handler(Looper.getMainLooper());
    private final Runnable llIIlIIlll = new Runnable() { // from class: com.microblink.blinkcard.fragment.overlay.TooltipManager.5
        @Override // java.lang.Runnable
        public void run() {
            TooltipManager.this.lIlIIIIlIl = true;
            TooltipManager.this.showTooltip();
        }
    };

    public TooltipManager(View view, long j) {
        this.llIIlIlIIl = view;
        this.IlIllIlIIl = new CountDownTimer(j, j) { // from class: com.microblink.blinkcard.fragment.overlay.TooltipManager.1
            @Override // android.os.CountDownTimer
            public void onFinish() {
                TooltipManager.this.IllIIIllII.post(new Runnable() { // from class: com.microblink.blinkcard.fragment.overlay.TooltipManager.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        TooltipManager.this.hideTooltip();
                    }
                });
            }

            @Override // android.os.CountDownTimer
            public void onTick(long j2) {
            }
        };
    }

    public void cancelDelayedTooltip() {
        this.IllIIIllII.removeCallbacks(this.llIIlIIlll);
    }

    public void hideTooltip() {
        if (this.IllIIIIllI == null) {
            AnimatorSet animatorSetLlIIlIlIIl = llIIlIlIIl(true);
            animatorSetLlIIlIlIIl.addListener(new Animator.AnimatorListener() { // from class: com.microblink.blinkcard.fragment.overlay.TooltipManager.4
                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    TooltipManager.this.llIIlIlIIl.setVisibility(4);
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                }
            });
            this.IllIIIIllI = animatorSetLlIIlIlIIl;
        }
        this.IllIIIllII.post(new Runnable() { // from class: com.microblink.blinkcard.fragment.overlay.TooltipManager.3
            @Override // java.lang.Runnable
            public void run() {
                if (TooltipManager.this.llIIlIlIIl.getVisibility() != 4) {
                    TooltipManager.this.IllIIIIllI.start();
                }
            }
        });
    }

    public void showTooltip() {
        this.IlIllIlIIl.cancel();
        this.IlIllIlIIl.start();
        cancelDelayedTooltip();
        if (this.llIIIlllll == null) {
            this.llIIIlllll = llIIlIlIIl(false);
        }
        this.IllIIIllII.post(new Runnable() { // from class: com.microblink.blinkcard.fragment.overlay.TooltipManager.2
            @Override // java.lang.Runnable
            public void run() {
                if (TooltipManager.this.llIIlIlIIl.getVisibility() != 0) {
                    TooltipManager.this.llIIlIlIIl.setVisibility(0);
                    TooltipManager.this.llIIIlllll.start();
                }
            }
        });
    }

    public void showTooltipDelayed(long j, boolean z) {
        if (z && this.lIlIIIIlIl) {
            return;
        }
        cancelDelayedTooltip();
        this.IllIIIllII.postDelayed(this.llIIlIIlll, j);
    }

    private AnimatorSet llIIlIlIIl(boolean z) {
        Float fValueOf = Float.valueOf(0.2f);
        Float fValueOf2 = Float.valueOf(1.0f);
        Float fValueOf3 = Float.valueOf(0.0f);
        int measuredWidth = this.llIIlIlIIl.getMeasuredWidth();
        int measuredHeight = this.llIIlIlIIl.getMeasuredHeight();
        float dimension = (measuredWidth / 2.0f) - ((int) this.llIIlIlIIl.getContext().getResources().getDimension(R.dimen.mb_reticle_overlay_onboarding_tooltip_margin_end));
        float f = measuredHeight / 2.0f;
        return !z ? llIIlIlIIl(new Pair(fValueOf, fValueOf2), new Pair(Float.valueOf(dimension), fValueOf3), new Pair(Float.valueOf(f), fValueOf3), new Pair(fValueOf3, fValueOf2)) : llIIlIlIIl(new Pair(fValueOf2, fValueOf), new Pair(fValueOf3, Float.valueOf(dimension)), new Pair(fValueOf3, Float.valueOf(f)), new Pair(fValueOf2, fValueOf3));
    }

    private AnimatorSet llIIlIlIIl(Pair pair, Pair pair2, Pair pair3, Pair pair4) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.llIIlIlIIl, "scaleX", ((Float) pair.first).floatValue(), ((Float) pair.second).floatValue());
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.llIIlIlIIl, "scaleY", ((Float) pair.first).floatValue(), ((Float) pair.second).floatValue());
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.llIIlIlIIl, "translationX", ((Float) pair2.first).floatValue(), ((Float) pair2.second).floatValue());
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.llIIlIlIIl, "translationY", ((Float) pair3.first).floatValue(), ((Float) pair3.second).floatValue());
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(this.llIIlIlIIl, "alpha", ((Float) pair4.first).floatValue(), ((Float) pair4.second).floatValue());
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4, objectAnimatorOfFloat5);
        animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
        animatorSet.setDuration(200L);
        return animatorSet;
    }
}
