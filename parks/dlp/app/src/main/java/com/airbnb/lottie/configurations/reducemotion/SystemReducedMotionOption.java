package com.airbnb.lottie.configurations.reducemotion;

import android.content.Context;
import androidx.annotation.Nullable;
import com.airbnb.lottie.utils.Utils;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public class SystemReducedMotionOption implements ReducedMotionOption {
    @Override // com.airbnb.lottie.configurations.reducemotion.ReducedMotionOption
    public ReducedMotionMode getCurrentReducedMotionMode(@Nullable Context context) {
        if (context == null || Utils.getAnimationScale(context) != 0.0f) {
            return ReducedMotionMode.STANDARD_MOTION;
        }
        return ReducedMotionMode.REDUCED_MOTION;
    }
}
