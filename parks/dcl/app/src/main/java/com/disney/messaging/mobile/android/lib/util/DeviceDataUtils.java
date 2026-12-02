package com.disney.messaging.mobile.android.lib.util;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public class DeviceDataUtils {
    public static String getAppVersion(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getApplicationInfo().packageName, 0).versionName;
        } catch (PackageManager.NameNotFoundException e) {
            UmLog.warning(e.toString(), new Object[0]);
            return null;
        }
    }

    public static String getOSVersion() {
        return Build.VERSION.RELEASE;
    }
}
