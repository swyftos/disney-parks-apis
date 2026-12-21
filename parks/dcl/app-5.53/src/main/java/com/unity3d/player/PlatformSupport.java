package com.unity3d.player;

import android.os.Build;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class PlatformSupport {
    static final boolean MARSHMALLOW_SUPPORT;
    static final boolean NOUGAT_SUPPORT;
    static final boolean PIE_SUPPORT;
    static final boolean RED_VELVET_CAKE_SUPPORT;
    static final boolean SNOW_CONE_SUPPORT;
    static final boolean TIRAMISU_SUPPORT;
    static final boolean UPSIDE_DOWN_CAKE_SUPPORT;
    static final boolean VANILLA_ICE_CREAM_SUPPORT;

    static {
        int i = Build.VERSION.SDK_INT;
        MARSHMALLOW_SUPPORT = true;
        NOUGAT_SUPPORT = true;
        PIE_SUPPORT = true;
        RED_VELVET_CAKE_SUPPORT = true;
        SNOW_CONE_SUPPORT = true;
        TIRAMISU_SUPPORT = true;
        UPSIDE_DOWN_CAKE_SUPPORT = true;
        VANILLA_ICE_CREAM_SUPPORT = i >= 35;
    }
}
