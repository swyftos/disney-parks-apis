package com.disney.wdpro.opp.dine.review.adapter;

import android.content.Context;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.y;
import com.disney.wdpro.opp.dine.R;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public class ReviewItemBaseAnimator extends y {
    private Animation addAnimation;
    private final AnimationListener animationListener;
    private Animation removeAnimation;

    public interface AnimationListener {
        void onRemovePromoLoaderAnimationEnd();
    }

    public ReviewItemBaseAnimator(Context context, AnimationListener animationListener) {
        this.animationListener = animationListener;
        long integer = context.getResources().getInteger(R.integer.opp_dine_duration_slow);
        DecelerateInterpolator decelerateInterpolator = new DecelerateInterpolator();
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        this.addAnimation = alphaAnimation;
        alphaAnimation.setDuration(integer);
        this.addAnimation.setInterpolator(decelerateInterpolator);
        this.addAnimation.setFillAfter(true);
        AlphaAnimation alphaAnimation2 = new AlphaAnimation(1.0f, 0.0f);
        this.removeAnimation = alphaAnimation2;
        alphaAnimation2.setInterpolator(decelerateInterpolator);
        this.removeAnimation.setDuration(integer);
        this.addAnimation.setFillAfter(true);
        setSupportsChangeAnimations(false);
    }

    private void checkAndCancelAlreadyRunningAnimation() {
        Animation animation = this.addAnimation;
        if (animation != null && !animation.hasEnded()) {
            this.addAnimation.cancel();
        }
        Animation animation2 = this.removeAnimation;
        if (animation2 == null || animation2.hasEnded()) {
            return;
        }
        this.removeAnimation.cancel();
    }

    private void performAddAnimation(final RecyclerView.g0 g0Var) {
        checkAndCancelAlreadyRunningAnimation();
        this.addAnimation.setAnimationListener(new com.disney.wdpro.support.anim.a() { // from class: com.disney.wdpro.opp.dine.review.adapter.ReviewItemBaseAnimator.1
            public void onAnimationEnd(Animation animation) {
                ReviewItemBaseAnimator.this.dispatchAddFinished(g0Var);
            }

            public void onAnimationStart(Animation animation) {
            }
        });
        g0Var.itemView.startAnimation(this.addAnimation);
    }

    private void performRemoveAnimation(final RecyclerView.g0 g0Var) {
        checkAndCancelAlreadyRunningAnimation();
        this.removeAnimation.setAnimationListener(new com.disney.wdpro.support.anim.a() { // from class: com.disney.wdpro.opp.dine.review.adapter.ReviewItemBaseAnimator.2
            public void onAnimationEnd(Animation animation) {
                ReviewItemBaseAnimator.this.dispatchRemoveFinished(g0Var);
            }

            public void onAnimationStart(Animation animation) {
            }
        });
        g0Var.itemView.startAnimation(this.removeAnimation);
    }

    public boolean animateAdd(RecyclerView.g0 g0Var) {
        if (g0Var.getItemViewType() == 4002) {
            performAddAnimation(g0Var);
            return true;
        }
        dispatchAddFinished(g0Var);
        return false;
    }

    public boolean animateChange(RecyclerView.g0 g0Var, RecyclerView.g0 g0Var2, int i, int i2, int i3, int i4) {
        return false;
    }

    public boolean animateMove(RecyclerView.g0 g0Var, int i, int i2, int i3, int i4) {
        dispatchMoveFinished(g0Var);
        return false;
    }

    public boolean animateRemove(RecyclerView.g0 g0Var) {
        if (g0Var.getItemViewType() == 4002) {
            performRemoveAnimation(g0Var);
            return true;
        }
        dispatchRemoveFinished(g0Var);
        return false;
    }

    public boolean canReuseUpdatedViewHolder(RecyclerView.g0 g0Var) {
        if (g0Var.getItemViewType() == 2011) {
            return true;
        }
        return super.canReuseUpdatedViewHolder(g0Var);
    }

    public void endAnimation(RecyclerView.g0 g0Var) {
    }

    public void endAnimations() {
    }

    public boolean isRunning() {
        return false;
    }

    public void runPendingAnimations() {
    }
}
