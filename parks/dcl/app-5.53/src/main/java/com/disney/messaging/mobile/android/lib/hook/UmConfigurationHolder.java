package com.disney.messaging.mobile.android.lib.hook;

import com.disney.messaging.mobile.android.lib.config.UmConfiguration;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class UmConfigurationHolder {
    private static UmConfiguration umConfiguration;

    public static void setUmConfigurationProvider(UmConfiguration umConfiguration2) {
        umConfiguration = umConfiguration2;
    }

    public static UmConfiguration getUmConfigurationProvider() {
        return umConfiguration;
    }
}
