package com.airbnb.lottie.model.content;

import androidx.core.graphics.BlendModeCompat;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
public enum LBlendMode {
    NORMAL,
    MULTIPLY,
    SCREEN,
    OVERLAY,
    DARKEN,
    LIGHTEN,
    COLOR_DODGE,
    COLOR_BURN,
    HARD_LIGHT,
    SOFT_LIGHT,
    DIFFERENCE,
    EXCLUSION,
    HUE,
    SATURATION,
    COLOR,
    LUMINOSITY,
    ADD,
    HARD_MIX;

    public BlendModeCompat toNativeBlendMode() {
        int iOrdinal = ordinal();
        if (iOrdinal == 1) {
            return BlendModeCompat.MODULATE;
        }
        if (iOrdinal == 2) {
            return BlendModeCompat.SCREEN;
        }
        if (iOrdinal == 3) {
            return BlendModeCompat.OVERLAY;
        }
        if (iOrdinal == 4) {
            return BlendModeCompat.DARKEN;
        }
        if (iOrdinal == 5) {
            return BlendModeCompat.LIGHTEN;
        }
        if (iOrdinal != 16) {
            return null;
        }
        return BlendModeCompat.PLUS;
    }
}
