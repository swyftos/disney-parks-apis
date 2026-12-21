package com.airbnb.lottie.model.animatable;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public class AnimatableTextProperties {

    @Nullable
    public final AnimatableTextRangeSelector rangeSelector;

    @Nullable
    public final AnimatableTextStyle textStyle;

    public AnimatableTextProperties(@Nullable AnimatableTextStyle animatableTextStyle, @Nullable AnimatableTextRangeSelector animatableTextRangeSelector) {
        this.textStyle = animatableTextStyle;
        this.rangeSelector = animatableTextRangeSelector;
    }
}
