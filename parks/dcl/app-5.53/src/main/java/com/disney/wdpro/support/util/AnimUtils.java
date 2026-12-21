package com.disney.wdpro.support.util;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.provider.Settings;
import android.view.View;
import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class AnimUtils {
    private AnimUtils() {
        throw new IllegalStateException("Utility class");
    }

    public static Boolean isSystemAnimationDurationEnabled(Context context) {
        return Boolean.valueOf(getSystemAnimationValue(context, "animator_duration_scale") > 0.0f);
    }

    public static Boolean isSystemAnimationTransitionEnabled(Context context) {
        return Boolean.valueOf(getSystemAnimationValue(context, "transition_animation_scale") > 0.0f);
    }

    private static float getSystemAnimationValue(Context context, String propertyName) {
        Preconditions.checkNotNull(context, "The context should not be null");
        return Settings.Global.getFloat(context.getContentResolver(), propertyName, 1.0f);
    }

    public static void setAlphaAnimation(final View v, int timeInMs) {
        v.setAlpha(0.0f);
        v.setVisibility(0);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(v, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(timeInMs);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(v, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat2.setDuration(1550L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(objectAnimatorOfFloat).after(objectAnimatorOfFloat2);
        animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.support.util.AnimUtils.7
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                super.onAnimationEnd(animation);
                v.setVisibility(8);
            }
        });
        animatorSet.start();
    }
}
