package com.microblink.blinkcard.fragment.overlay.blinkcard.reticleui;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.content.Context;
import android.widget.ImageView;
import com.microblink.blinkcard.fragment.overlay.reticle.AnimationEndListener;
import com.microblink.blinkcard.library.R;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
class CardFlipAnimator implements CardAnimator {
    private AnimatorSet llIIlIlIIl;

    CardFlipAnimator() {
    }

    @Override // com.microblink.blinkcard.fragment.overlay.blinkcard.reticleui.CardAnimator
    public void cancel() {
        AnimatorSet animatorSet = this.llIIlIlIIl;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            this.llIIlIlIIl.end();
            this.llIIlIlIIl.cancel();
        }
    }

    @Override // com.microblink.blinkcard.fragment.overlay.blinkcard.reticleui.CardAnimator
    public void start(final ImageView imageView, final BlinkCardReticleOverlayResources blinkCardReticleOverlayResources) {
        final Context context = imageView.getContext();
        imageView.setVisibility(0);
        imageView.setImageDrawable(blinkCardReticleOverlayResources.lIIIIIllll);
        imageView.setRotationX(0.0f);
        imageView.setRotationY(0.0f);
        AnimatorSet animatorSet = (AnimatorSet) AnimatorInflater.loadAnimator(context, R.animator.mb_card_flip_1);
        this.llIIlIlIIl = animatorSet;
        animatorSet.setTarget(imageView);
        this.llIIlIlIIl.start();
        this.llIIlIlIIl.addListener(new AnimationEndListener() { // from class: com.microblink.blinkcard.fragment.overlay.blinkcard.reticleui.CardFlipAnimator.1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                CardFlipAnimator.this.llIIlIlIIl.removeAllListeners();
                imageView.setImageDrawable(blinkCardReticleOverlayResources.lllIIIlIlI);
                CardFlipAnimator.this.llIIlIlIIl = (AnimatorSet) AnimatorInflater.loadAnimator(context, R.animator.mb_card_flip_2);
                CardFlipAnimator.this.llIIlIlIIl.setTarget(imageView);
                CardFlipAnimator.this.llIIlIlIIl.start();
            }
        });
    }
}
