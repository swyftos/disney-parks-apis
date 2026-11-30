package com.disney.wdpro.scanner.zxing.client.camera;

import android.os.Bundle;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public enum FrontLightMode {
    MANUAL,
    ON,
    AUTO,
    OFF;

    private static FrontLightMode parse(String str) {
        try {
            return str == null ? OFF : valueOf(str);
        } catch (IllegalArgumentException unused) {
            return OFF;
        }
    }

    public static FrontLightMode readPref(Bundle bundle) {
        String string = bundle.getString("preferences_front_light_mode");
        if (string != null) {
            return parse(string);
        }
        FrontLightMode frontLightMode = (FrontLightMode) bundle.getSerializable("preferences_front_light_mode");
        return frontLightMode == null ? OFF : frontLightMode;
    }
}
