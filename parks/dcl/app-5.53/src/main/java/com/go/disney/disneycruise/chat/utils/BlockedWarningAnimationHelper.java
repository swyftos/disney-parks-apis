package com.go.disney.disneycruise.chat.utils;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import com.go.disney.disneycruise.chat.R$dimen;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class BlockedWarningAnimationHelper {
    private View animatedView;
    private ValueAnimator valueAnimator;

    public BlockedWarningAnimationHelper(View view) {
        this.animatedView = view;
    }

    public void animate() {
        this.animatedView.setVisibility(0);
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.animatedView.getContext().getResources().getDimensionPixelSize(R$dimen.contact_blocked_warning_container), 0);
        this.valueAnimator = valueAnimatorOfInt;
        valueAnimatorOfInt.setDuration(500L);
        this.valueAnimator.setStartDelay(3000L);
        this.valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.go.disney.disneycruise.chat.utils.BlockedWarningAnimationHelper.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator animation) {
                int iIntValue = ((Integer) BlockedWarningAnimationHelper.this.valueAnimator.getAnimatedValue()).intValue();
                ViewGroup.LayoutParams layoutParams = BlockedWarningAnimationHelper.this.animatedView.getLayoutParams();
                layoutParams.height = iIntValue;
                BlockedWarningAnimationHelper.this.animatedView.setLayoutParams(layoutParams);
            }
        });
        this.valueAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.go.disney.disneycruise.chat.utils.BlockedWarningAnimationHelper.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                super.onAnimationEnd(animation);
                BlockedWarningAnimationHelper.this.animatedView.setVisibility(8);
            }
        });
        this.valueAnimator.start();
    }
}
