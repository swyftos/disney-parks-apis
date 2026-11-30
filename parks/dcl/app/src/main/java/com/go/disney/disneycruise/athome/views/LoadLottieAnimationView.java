package com.go.disney.disneycruise.athome.views;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.airbnb.lottie.LottieAnimationView;

/* JADX INFO: loaded from: classes5.dex */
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
