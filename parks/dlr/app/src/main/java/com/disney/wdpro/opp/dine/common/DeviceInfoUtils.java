package com.disney.wdpro.opp.dine.common;

import android.os.Build;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public class DeviceInfoUtils {
    private static final String ANDROID_OS_NAME = "ANDROID";

    public static String getDeviceMake() {
        return String.format("%s %s", Build.MANUFACTURER, Build.PRODUCT).toUpperCase();
    }

    public static String getOsVersion() {
        return String.format("%s %s", ANDROID_OS_NAME, Build.VERSION.RELEASE);
    }
}
