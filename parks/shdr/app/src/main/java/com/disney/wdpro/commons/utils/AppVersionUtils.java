package com.disney.wdpro.commons.utils;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import com.disney.wdpro.commons.config.model.RemoteConfig;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class AppVersionUtils {
    private static final int BUILD_NUMBER_FACTOR = 1000;
    private static final String BUILD_TYPE_METADATA_KEY = "MAIN_BUILD_TYPE";
    private static final String GOOGLE_PLAY_BUILD_TYPE = "releaseGoogleSignOne";
    private static final int UNKNOWN_VERSION_CODE_BASE = 1;

    private AppVersionUtils() {
    }

    public static int getAppVersionCode(Context context) {
        if (context == null) {
            return 1;
        }
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
            return 1;
        }
    }

    public static int getVersionCodeBase(int i) {
        if (i <= 1) {
            return 1;
        }
        return i / 1000;
    }

    public static int getVersionCodeBase(Context context) {
        if (context == null) {
            return 1;
        }
        return getVersionCodeBase(getAppVersionCode(context));
    }

    public static boolean isCurrentVersionAtLeast(Context context, String str) {
        if (str == null || str.isEmpty()) {
            return true;
        }
        try {
            return getVersionCodeBase(context) >= Integer.parseInt(str);
        } catch (NumberFormatException unused) {
        }
    }

    public static boolean isGooglePlayRelease(Context context) {
        if (context == null) {
            return false;
        }
        try {
            Bundle bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
            return GOOGLE_PLAY_BUILD_TYPE.equalsIgnoreCase(bundle == null ? null : bundle.getString(BUILD_TYPE_METADATA_KEY));
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    public static boolean needToForceUpgrade(RemoteConfig remoteConfig, int i) {
        if (remoteConfig != null && remoteConfig.getValues() != null) {
            RemoteConfig.Values values = remoteConfig.getValues();
            if (TextUtils.isEmpty(values.getMinAppVersionForceUpgradeAndroid())) {
                return false;
            }
            try {
                return needToForceUpgradeByVersionCode(Integer.parseInt(values.getMinAppVersionForceUpgradeAndroid()), i);
            } catch (NumberFormatException unused) {
            }
        }
        return false;
    }

    public static boolean needToForceUpgradeByVersionCode(int i, int i2) {
        return i > getVersionCodeBase(i2);
    }

    public static boolean needToUpgradeByServiceCodeBase(Context context, Integer num, Integer num2, int i) {
        if (isGooglePlayRelease(context)) {
            num = num2;
        }
        return num != null && needToForceUpgradeByVersionCode(num.intValue(), i);
    }
}
