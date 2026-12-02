package com.disney.messaging.mobile.android.lib.hook;

import com.disney.messaging.mobile.android.lib.config.UmConfiguration;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public class UmConfigurationHolder {
    private static UmConfiguration umConfiguration;

    public static void setUmConfigurationProvider(UmConfiguration umConfiguration2) {
        umConfiguration = umConfiguration2;
    }

    public static UmConfiguration getUmConfigurationProvider() {
        return umConfiguration;
    }
}
