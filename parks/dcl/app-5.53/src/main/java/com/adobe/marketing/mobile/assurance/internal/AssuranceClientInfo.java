package com.adobe.marketing.mobile.assurance.internal;

import android.app.Application;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.location.LocationManager;
import android.os.BatteryManager;
import android.os.Build;
import android.os.PowerManager;
import android.telephony.TelephonyManager;
import androidx.core.content.ContextCompat;
import com.adobe.marketing.mobile.Assurance;
import com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants;
import com.adobe.marketing.mobile.services.ServiceProvider;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Instrumented
final class AssuranceClientInfo {
    private static final String EVENT_TYPE_CONNECT = "connect";
    private static final String FALLBACK_KEY_APPLICATION = "application";
    private static final String FALLBACK_KEY_APPLICATION_NAME = "name";
    private static final String FALLBACK_KEY_VERSION_CODE = "versionCode";
    private static final String FALLBACK_KEY_VERSION_NAME = "versionName";
    private static final String KEY_MANIFEST = "manifest";
    private static final String KEY_PACKAGE = "package";
    private static final String MANIFEST_FILE_NAME = "AndroidManifest.xml";
    private static final String VALUE_UNKNOWN = "Unknown";
    private final JSONObject manifestData;

    private boolean isBackgroundLocationAccessGrantedByDefault() {
        return false;
    }

    private boolean isRuntimePermissionRequired() {
        return true;
    }

    AssuranceClientInfo() {
        JSONObject xMLResourceFileToJson = AssuranceIOUtils.parseXMLResourceFileToJson(MANIFEST_FILE_NAME);
        this.manifestData = validateManifestData(xMLResourceFileToJson) ? xMLResourceFileToJson : getFallbackManifestData();
    }

    Map<String, Object> getData() {
        HashMap map = new HashMap();
        map.put("version", Assurance.extensionVersion());
        map.put(AssuranceConstants.ClientInfoKeys.DEVICE_INFO, getDeviceInfo());
        map.put("type", EVENT_TYPE_CONNECT);
        map.put(AssuranceConstants.ClientInfoKeys.APP_SETTINGS, this.manifestData);
        return map;
    }

    private HashMap<String, Object> getDeviceInfo() {
        HashMap<String, Object> map = new HashMap<>();
        map.put(AssuranceConstants.DeviceInfoKeys.PLATFORM_NAME, "Android");
        map.put(AssuranceConstants.DeviceInfoKeys.DEVICE_NAME, Build.MODEL);
        map.put(AssuranceConstants.DeviceInfoKeys.DEVICE_TYPE, Build.DEVICE);
        map.put(AssuranceConstants.DeviceInfoKeys.DEVICE_MANUFACTURER, Build.MANUFACTURER);
        map.put(AssuranceConstants.DeviceInfoKeys.OPERATING_SYSTEM, "Android " + Build.VERSION.RELEASE);
        map.put(AssuranceConstants.DeviceInfoKeys.CARRIER_NAME, getMobileCarrierName());
        map.put(AssuranceConstants.DeviceInfoKeys.BATTERY_LEVEL, Integer.valueOf(getBatteryPercentage()));
        map.put(AssuranceConstants.DeviceInfoKeys.SCREEN_SIZE, getScreenSize());
        map.put(AssuranceConstants.DeviceInfoKeys.LOCATION_SERVICE_ENABLED, isLocationEnabled());
        map.put(AssuranceConstants.DeviceInfoKeys.LOCATION_AUTHORIZATION_STATUS, getCurrentLocationPermission());
        map.put(AssuranceConstants.DeviceInfoKeys.LOW_POWER_BATTERY_ENABLED, Boolean.valueOf(isPowerSaveModeEnabled()));
        return map;
    }

    private String getMobileCarrierName() {
        TelephonyManager telephonyManager;
        Context applicationContext = ServiceProvider.getInstance().getAppContextService().getApplicationContext();
        if (applicationContext == null || (telephonyManager = (TelephonyManager) applicationContext.getSystemService("phone")) == null) {
            return VALUE_UNKNOWN;
        }
        return telephonyManager.getNetworkOperatorName();
    }

    private int getBatteryPercentage() {
        Context applicationContext = ServiceProvider.getInstance().getAppContextService().getApplicationContext();
        if (applicationContext == null) {
            return -1;
        }
        return ((BatteryManager) applicationContext.getSystemService("batterymanager")).getIntProperty(4);
    }

    private String getScreenSize() {
        int i = Resources.getSystem().getDisplayMetrics().heightPixels;
        return String.format(Locale.US, "%dx%d", Integer.valueOf(Resources.getSystem().getDisplayMetrics().widthPixels), Integer.valueOf(i));
    }

    private Boolean isLocationEnabled() {
        Context applicationContext = ServiceProvider.getInstance().getAppContextService().getApplicationContext();
        if (applicationContext == null) {
            return Boolean.FALSE;
        }
        return Boolean.valueOf(((LocationManager) applicationContext.getSystemService("location")).isLocationEnabled());
    }

    private String getCurrentLocationPermission() {
        if (!isRuntimePermissionRequired()) {
            return "Always";
        }
        Context applicationContext = ServiceProvider.getInstance().getAppContextService().getApplicationContext();
        if (applicationContext == null) {
            return VALUE_UNKNOWN;
        }
        int iCheckSelfPermission = ContextCompat.checkSelfPermission(applicationContext, "android.permission.ACCESS_FINE_LOCATION");
        if (iCheckSelfPermission == 0) {
            return (isBackgroundLocationAccessGrantedByDefault() || isBackgroundPermissionGranted()) ? "Always" : "When in use";
        }
        if (iCheckSelfPermission == -1) {
            return "Denied";
        }
        return AnalyticsConstants.ANALYTICS_REQUEST_PRIVACY_MODE_UNKNOWN;
    }

    private boolean isBackgroundPermissionGranted() {
        if (!isRuntimePermissionRequired()) {
            return true;
        }
        Context applicationContext = ServiceProvider.getInstance().getAppContextService().getApplicationContext();
        if (applicationContext != null && ContextCompat.checkSelfPermission(applicationContext, "android.permission.ACCESS_FINE_LOCATION") == 0) {
            return isBackgroundLocationAccessGrantedByDefault() || ContextCompat.checkSelfPermission(applicationContext, "android.permission.ACCESS_BACKGROUND_LOCATION") == 0;
        }
        return false;
    }

    private boolean isPowerSaveModeEnabled() {
        PowerManager powerManager;
        Context applicationContext = ServiceProvider.getInstance().getAppContextService().getApplicationContext();
        if (applicationContext == null || (powerManager = (PowerManager) applicationContext.getSystemService("power")) == null) {
            return false;
        }
        return powerManager.isPowerSaveMode();
    }

    boolean validateManifestData(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject(KEY_MANIFEST)) == null) {
            return false;
        }
        String strOptString = jSONObjectOptJSONObject.optString(KEY_PACKAGE, "");
        Application application = ServiceProvider.getInstance().getAppContextService().getApplication();
        return application != null && strOptString.equals(application.getPackageName());
    }

    JSONObject getFallbackManifestData() {
        Application application = ServiceProvider.getInstance().getAppContextService().getApplication();
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        if (application == null) {
            return jSONObject2;
        }
        try {
            String packageName = application.getPackageName();
            jSONObject2.put(KEY_PACKAGE, packageName);
            try {
                PackageInfo packageInfo = application.getApplicationContext().getPackageManager().getPackageInfo(packageName, 4096);
                String str = packageInfo.versionName;
                String strValueOf = String.valueOf(packageInfo.versionCode);
                jSONObject2.put(FALLBACK_KEY_VERSION_NAME, str);
                jSONObject2.put(FALLBACK_KEY_VERSION_CODE, strValueOf);
            } catch (PackageManager.NameNotFoundException unused) {
                LogInstrumentation.d("Assurance", "Failed to get package info for " + packageName);
            }
            ApplicationInfo applicationInfo = application.getApplicationInfo();
            if (applicationInfo != null) {
                String str2 = applicationInfo.name;
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put(FALLBACK_KEY_APPLICATION_NAME, str2);
                jSONObject2.put(FALLBACK_KEY_APPLICATION, jSONObject3);
            }
            jSONObject.put(KEY_MANIFEST, jSONObject2);
        } catch (JSONException unused2) {
            LogInstrumentation.d("Assurance", "Failed to put version details into fallbackManifestData");
        }
        return jSONObject;
    }
}
