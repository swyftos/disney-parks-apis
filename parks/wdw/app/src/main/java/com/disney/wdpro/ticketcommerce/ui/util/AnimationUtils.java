package com.disney.wdpro.ticketcommerce.ui.util;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.provider.Settings;
import android.util.Property;
import android.view.View;

/* JADX INFO: loaded from: classes28.dex */
public final class AnimationUtils {
    private static final float MAX_SCALE_SIZE = 1.2f;
    private static final int SCALE_UP_DURATION = 100;
    private static final float STARTING_SCALE_SIZE = 1.0f;

    private AnimationUtils() {
    }

    public static boolean isAnimationEnabled(View view) {
        return Settings.Global.getFloat(view.getContext().getContentResolver(), "animator_duration_scale", 0.0f) > 0.0f;
    }

    public static AnimatorSet scaleUpAnimator(View view) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_X, 1.0f, MAX_SCALE_SIZE);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, 1.0f, MAX_SCALE_SIZE);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        animatorSet.setDuration(100L);
        return animatorSet;
    }
}
