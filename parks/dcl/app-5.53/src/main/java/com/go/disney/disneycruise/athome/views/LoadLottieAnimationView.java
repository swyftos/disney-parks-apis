package com.go.disney.disneycruise.athome.views;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.airbnb.lottie.LottieAnimationView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class LoadLottieAnimationView extends LottieAnimationView {
    public LoadLottieAnimationView(Context context) {
        super(context);
    }

    public LoadLottieAnimationView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public LoadLottieAnimationView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void playLottie(String animationName, boolean scale) {
        if (scale) {
            setAdjustViewBounds(true);
            setMaxHeight(getHeight() / 4);
        }
        setAnimation(animationName);
        setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        playAnimation();
    }
}
