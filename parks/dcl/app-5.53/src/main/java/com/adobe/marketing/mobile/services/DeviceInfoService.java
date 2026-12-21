package com.adobe.marketing.mobile.services;

import android.app.Activity;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.net.ConnectivityManager;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants;
import com.adobe.marketing.mobile.internal.util.NetworkUtils;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.Locale;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
class DeviceInfoService implements DeviceInforming {
    private static final String ANDROID_OS_STRING = "Android";
    private static final String CANONICAL_PLATFORM_NAME = "android";
    private static final String LOG_TAG = "DeviceInfoService";
    private static final String UNEXPECTED_NULL_VALUE = "Unexpected Null Value";

    @Override // com.adobe.marketing.mobile.services.DeviceInforming
    public boolean registerOneTimeNetworkConnectionActiveListener(DeviceInforming.NetworkConnectionActiveListener networkConnectionActiveListener) {
        return false;
    }

    DeviceInfoService() {
    }

    @Override // com.adobe.marketing.mobile.services.DeviceInforming
    public Locale getActiveLocale() {
        Context applicationContext = getApplicationContext();
        if (applicationContext == null) {
            return null;
        }
        return getLocaleFromResources(applicationContext.getResources());
    }

    @Override // com.adobe.marketing.mobile.services.DeviceInforming
    public Locale getSystemLocale() {
        return getLocaleFromResources(Resources.getSystem());
    }

    @Override // com.adobe.marketing.mobile.services.DeviceInforming
    public DeviceInforming.DisplayInformation getDisplayInformation() {
        Resources resources;
        Context applicationContext = getApplicationContext();
        if (applicationContext == null || (resources = applicationContext.getResources()) == null) {
            return null;
        }
        return new DisplayInfoService(resources.getDisplayMetrics());
    }

    @Override // com.adobe.marketing.mobile.services.DeviceInforming
    public int getCurrentOrientation() {
        Activity currentActivity = getCurrentActivity();
        if (currentActivity == null) {
            return 0;
        }
        return currentActivity.getResources().getConfiguration().orientation;
    }

    @Override // com.adobe.marketing.mobile.services.DeviceInforming
    public String getCanonicalPlatformName() {
        return CANONICAL_PLATFORM_NAME;
    }

    @Override // com.adobe.marketing.mobile.services.DeviceInforming
    public String getOperatingSystemName() {
        return ANDROID_OS_STRING;
    }

    @Override // com.adobe.marketing.mobile.services.DeviceInforming
    public String getOperatingSystemVersion() {
        return Build.VERSION.RELEASE;
    }

    @Override // com.adobe.marketing.mobile.services.DeviceInforming
    public String getDeviceBrand() {
        return Build.BRAND;
    }

    @Override // com.adobe.marketing.mobile.services.DeviceInforming
    public String getDeviceManufacturer() {
        return Build.MANUFACTURER;
    }

    @Override // com.adobe.marketing.mobile.services.DeviceInforming
    public String getDeviceName() {
        return Build.MODEL;
    }

    @Override // com.adobe.marketing.mobile.services.DeviceInforming
    public String getDevice() {
        return Build.DEVICE;
    }

    @Override // com.adobe.marketing.mobile.services.DeviceInforming
    public DeviceInforming.DeviceType getDeviceType() {
        Context applicationContext = getApplicationContext();
        if (applicationContext == null) {
            return DeviceInforming.DeviceType.UNKNOWN;
        }
        Resources resources = applicationContext.getResources();
        if (resources == null) {
            return DeviceInforming.DeviceType.UNKNOWN;
        }
        if ((resources.getConfiguration().uiMode & 15) == 6) {
            return DeviceInforming.DeviceType.WATCH;
        }
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        float f = displayMetrics.heightPixels / displayMetrics.ydpi;
        float f2 = displayMetrics.widthPixels / displayMetrics.xdpi;
        if (Math.sqrt((f2 * f2) + (f * f)) >= 6.5d) {
            return DeviceInforming.DeviceType.TABLET;
        }
        return DeviceInforming.DeviceType.PHONE;
    }

    @Override // com.adobe.marketing.mobile.services.DeviceInforming
    public String getDeviceBuildId() {
        return Build.ID;
    }

    @Override // com.adobe.marketing.mobile.services.DeviceInforming
    public String getMobileCarrierName() {
        TelephonyManager telephonyManager;
        Context applicationContext = getApplicationContext();
        if (applicationContext == null || (telephonyManager = (TelephonyManager) applicationContext.getSystemService("phone")) == null) {
            return null;
        }
        return telephonyManager.getNetworkOperatorName();
    }

    @Override // com.adobe.marketing.mobile.services.DeviceInforming
    public DeviceInforming.ConnectionStatus getNetworkConnectionStatus() {
        ConnectivityManager connectivityManager = ServiceProvider.getInstance().getAppContextService().getConnectivityManager();
        if (connectivityManager == null) {
            return DeviceInforming.ConnectionStatus.UNKNOWN;
        }
        if (NetworkUtils.isInternetAvailable(connectivityManager)) {
            return DeviceInforming.ConnectionStatus.CONNECTED;
        }
        return DeviceInforming.ConnectionStatus.DISCONNECTED;
    }

    @Override // com.adobe.marketing.mobile.services.DeviceInforming
    public String getRunMode() {
        return "Application";
    }

    @Override // com.adobe.marketing.mobile.services.DeviceInforming
    public String getDeviceUniqueId() {
        Context applicationContext = getApplicationContext();
        if (applicationContext == null) {
            return null;
        }
        return Settings.Secure.getString(applicationContext.getContentResolver(), "android_id");
    }

    @Override // com.adobe.marketing.mobile.services.DeviceInforming
    public String getDefaultUserAgent() {
        String str = getOperatingSystemName() + " " + getOperatingSystemVersion();
        boolean zIsNullOrEmpty = isNullOrEmpty(str);
        String deviceBuildId = AnalyticsConstants.ANALYTICS_REQUEST_PRIVACY_MODE_UNKNOWN;
        if (zIsNullOrEmpty) {
            str = AnalyticsConstants.ANALYTICS_REQUEST_PRIVACY_MODE_UNKNOWN;
        }
        String localeString = getLocaleString();
        if (isNullOrEmpty(localeString)) {
            localeString = AnalyticsConstants.ANALYTICS_REQUEST_PRIVACY_MODE_UNKNOWN;
        }
        String deviceName = isNullOrEmpty(getDeviceName()) ? AnalyticsConstants.ANALYTICS_REQUEST_PRIVACY_MODE_UNKNOWN : getDeviceName();
        if (!isNullOrEmpty(getDeviceBuildId())) {
            deviceBuildId = getDeviceBuildId();
        }
        return String.format("Mozilla/5.0 (Linux; U; %s; %s; %s Build/%s)", str, localeString, deviceName, deviceBuildId);
    }

    @Override // com.adobe.marketing.mobile.services.DeviceInforming
    public File getApplicationCacheDir() {
        Context applicationContext = getApplicationContext();
        if (applicationContext == null) {
            return null;
        }
        return applicationContext.getCacheDir();
    }

    @Override // com.adobe.marketing.mobile.services.DeviceInforming
    public InputStream getAsset(String str) {
        Context applicationContext = getApplicationContext();
        if (!isNullOrEmpty(str) && applicationContext != null) {
            Resources resources = applicationContext.getResources();
            if (resources == null) {
                Log.debug(ServiceConstants.LOG_TAG, LOG_TAG, String.format("%s (Resources), unable to read (%s) from the the assets folder.", "Unexpected Null Value", str), new Object[0]);
                return null;
            }
            AssetManager assets = resources.getAssets();
            if (assets == null) {
                Log.debug(ServiceConstants.LOG_TAG, LOG_TAG, String.format("%s (AssetManager), unable to read (%s) from the the assets folder.", "Unexpected Null Value", str), new Object[0]);
                return null;
            }
            try {
                return assets.open(str);
            } catch (IOException e) {
                Log.debug(ServiceConstants.LOG_TAG, LOG_TAG, String.format("Unable to read (%s) from the the assets folder. (%s)", str, e), new Object[0]);
            }
        }
        return null;
    }

    @Override // com.adobe.marketing.mobile.services.DeviceInforming
    public String getPropertyFromManifest(String str) {
        Context applicationContext = getApplicationContext();
        if (!isNullOrEmpty(str) && applicationContext != null) {
            PackageManager packageManager = applicationContext.getPackageManager();
            if (packageManager == null) {
                Log.debug(ServiceConstants.LOG_TAG, LOG_TAG, String.format("%s (Package Manager), unable to read property for key (%s).", "Unexpected Null Value", str), new Object[0]);
                return null;
            }
            try {
                ApplicationInfo applicationInfo = packageManager.getApplicationInfo(applicationContext.getPackageName(), 128);
                if (applicationInfo == null) {
                    Log.debug(ServiceConstants.LOG_TAG, LOG_TAG, String.format("%s (Application info), unable to read property for key (%s).", "Unexpected Null Value", str), new Object[0]);
                    return null;
                }
                Bundle bundle = applicationInfo.metaData;
                if (bundle == null) {
                    Log.debug(ServiceConstants.LOG_TAG, LOG_TAG, String.format("%s (ApplicationInfo's metaData), unable to read property for key (%s).", "Unexpected Null Value", str), new Object[0]);
                    return null;
                }
                return bundle.getString(str);
            } catch (Exception e) {
                Log.debug(ServiceConstants.LOG_TAG, LOG_TAG, String.format("Unable to read property for key (%s). Exception - (%s)", str, e), new Object[0]);
            }
        }
        return null;
    }

    @Override // com.adobe.marketing.mobile.services.DeviceInforming
    public String getApplicationName() {
        ApplicationInfo applicationInfo;
        Context applicationContext = getApplicationContext();
        if (applicationContext == null) {
            return null;
        }
        try {
            PackageManager packageManager = applicationContext.getPackageManager();
            if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(applicationContext.getPackageName(), 0)) == null) {
                return null;
            }
            return (String) packageManager.getApplicationLabel(applicationInfo);
        } catch (Exception e) {
            Log.debug(ServiceConstants.LOG_TAG, LOG_TAG, String.format("PackageManager couldn't find application name (%s)", e), new Object[0]);
            return null;
        }
    }

    @Override // com.adobe.marketing.mobile.services.DeviceInforming
    public String getApplicationPackageName() {
        Context applicationContext = getApplicationContext();
        if (applicationContext == null) {
            return null;
        }
        return applicationContext.getPackageName();
    }

    @Override // com.adobe.marketing.mobile.services.DeviceInforming
    public String getApplicationVersion() {
        PackageInfo packageInfo = getPackageInfo();
        if (packageInfo != null) {
            return packageInfo.versionName;
        }
        return null;
    }

    @Override // com.adobe.marketing.mobile.services.DeviceInforming
    public String getApplicationVersionCode() {
        int iLongValue;
        PackageInfo packageInfo = getPackageInfo();
        if (packageInfo == null) {
            return null;
        }
        Locale locale = Locale.US;
        try {
            iLongValue = (int) ((Long) packageInfo.getClass().getDeclaredMethod("getLongVersionCode", null).invoke(packageInfo, null)).longValue();
        } catch (Exception e) {
            Log.debug(ServiceConstants.LOG_TAG, LOG_TAG, String.format("Failed to get app version code, (%s)", e), new Object[0]);
            iLongValue = 0;
        }
        if (iLongValue > 0) {
            return String.format(locale, "%d", Integer.valueOf(iLongValue));
        }
        return null;
    }

    @Override // com.adobe.marketing.mobile.services.DeviceInforming
    public File getApplicationBaseDir() {
        Context applicationContext = getApplicationContext();
        if (applicationContext == null || applicationContext.getApplicationInfo() == null) {
            return null;
        }
        return new File(applicationContext.getApplicationInfo().dataDir);
    }

    @Override // com.adobe.marketing.mobile.services.DeviceInforming
    public String getLocaleString() {
        Locale activeLocale = getActiveLocale();
        if (activeLocale == null) {
            activeLocale = Locale.US;
        }
        String language = activeLocale.getLanguage();
        String country = activeLocale.getCountry();
        if (country.isEmpty()) {
            return language;
        }
        return language + "-" + country;
    }

    private Locale getLocaleFromResources(Resources resources) {
        Configuration configuration;
        if (resources == null || (configuration = resources.getConfiguration()) == null) {
            return null;
        }
        return configuration.getLocales().get(0);
    }

    private boolean isNullOrEmpty(String str) {
        return str == null || str.trim().isEmpty();
    }

    private Context getApplicationContext() {
        return ServiceProvider.getInstance().getAppContextService().getApplicationContext();
    }

    private Activity getCurrentActivity() {
        return ServiceProvider.getInstance().getAppContextService().getCurrentActivity();
    }

    private PackageInfo getPackageInfo() {
        Context applicationContext = getApplicationContext();
        if (applicationContext == null) {
            return null;
        }
        try {
            PackageManager packageManager = applicationContext.getPackageManager();
            if (packageManager == null) {
                return null;
            }
            return packageManager.getPackageInfo(applicationContext.getPackageName(), 0);
        } catch (Exception e) {
            Log.debug(ServiceConstants.LOG_TAG, LOG_TAG, String.format("PackageManager couldn't find application version (%s)", e.getLocalizedMessage()), new Object[0]);
            return null;
        }
    }
}
