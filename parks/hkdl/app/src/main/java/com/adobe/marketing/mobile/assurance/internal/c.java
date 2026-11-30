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
import com.adobe.marketing.mobile.Assurance;
import com.apptentive.android.sdk.Version;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Instrumented
final class c {
    private final JSONObject a;

    c() {
        JSONObject jSONObjectB = n.b("AndroidManifest.xml");
        this.a = m(jSONObjectB) ? jSONObjectB : e();
    }

    private int a() {
        Context applicationContext = ed.k0.f().a().getApplicationContext();
        if (applicationContext == null) {
            return -1;
        }
        return ((BatteryManager) applicationContext.getSystemService("batterymanager")).getIntProperty(4);
    }

    private String b() {
        if (!l()) {
            return "Always";
        }
        Context applicationContext = ed.k0.f().a().getApplicationContext();
        if (applicationContext == null) {
            return "Unknown";
        }
        int iCheckSelfPermission = androidx.core.content.a.checkSelfPermission(applicationContext, "android.permission.ACCESS_FINE_LOCATION");
        if (iCheckSelfPermission == 0) {
            return (h() || i()) ? "Always" : "When in use";
        }
        return iCheckSelfPermission == -1 ? "Denied" : "unknown";
    }

    private HashMap<String, Object> d() {
        HashMap<String, Object> map = new HashMap<>();
        map.put("Canonical platform name", "Android");
        map.put("Device name", Build.MODEL);
        map.put("Device type", Build.DEVICE);
        map.put("Device manufacturer", Build.MANUFACTURER);
        map.put("Operating system", "Android " + Build.VERSION.RELEASE);
        map.put("Carrier name", f());
        map.put("Battery level", Integer.valueOf(a()));
        map.put("Screen size", g());
        map.put("Location service enabled", j());
        map.put("Location authorization status", b());
        map.put("Low power mode enabled", Boolean.valueOf(k()));
        return map;
    }

    private String f() {
        TelephonyManager telephonyManager;
        Context applicationContext = ed.k0.f().a().getApplicationContext();
        return (applicationContext == null || (telephonyManager = (TelephonyManager) applicationContext.getSystemService("phone")) == null) ? "Unknown" : telephonyManager.getNetworkOperatorName();
    }

    private String g() {
        int i = Resources.getSystem().getDisplayMetrics().heightPixels;
        return String.format(Locale.US, "%dx%d", Integer.valueOf(Resources.getSystem().getDisplayMetrics().widthPixels), Integer.valueOf(i));
    }

    private boolean h() {
        return false;
    }

    private boolean i() {
        if (!l()) {
            return true;
        }
        Context applicationContext = ed.k0.f().a().getApplicationContext();
        if (applicationContext != null && androidx.core.content.a.checkSelfPermission(applicationContext, "android.permission.ACCESS_FINE_LOCATION") == 0) {
            return h() || androidx.core.content.a.checkSelfPermission(applicationContext, "android.permission.ACCESS_BACKGROUND_LOCATION") == 0;
        }
        return false;
    }

    private Boolean j() {
        Context applicationContext = ed.k0.f().a().getApplicationContext();
        return applicationContext == null ? Boolean.FALSE : Boolean.valueOf(((LocationManager) applicationContext.getSystemService("location")).isLocationEnabled());
    }

    private boolean k() {
        PowerManager powerManager;
        Context applicationContext = ed.k0.f().a().getApplicationContext();
        if (applicationContext == null || (powerManager = (PowerManager) applicationContext.getSystemService("power")) == null) {
            return false;
        }
        return powerManager.isPowerSaveMode();
    }

    private boolean l() {
        return true;
    }

    Map<String, Object> c() {
        HashMap map = new HashMap();
        map.put(Version.TYPE, Assurance.a());
        map.put("deviceInfo", d());
        map.put("type", "connect");
        map.put("appSettings", this.a);
        return map;
    }

    JSONObject e() {
        Application applicationB = ed.k0.f().a().b();
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        if (applicationB == null) {
            return jSONObject2;
        }
        try {
            String packageName = applicationB.getPackageName();
            jSONObject2.put("package", packageName);
            try {
                PackageInfo packageInfo = applicationB.getApplicationContext().getPackageManager().getPackageInfo(packageName, 4096);
                String str = packageInfo.versionName;
                String strValueOf = String.valueOf(packageInfo.versionCode);
                jSONObject2.put("versionName", str);
                jSONObject2.put("versionCode", strValueOf);
            } catch (PackageManager.NameNotFoundException unused) {
                LogInstrumentation.d("Assurance", "Failed to get package info for " + packageName);
            }
            ApplicationInfo applicationInfo = applicationB.getApplicationInfo();
            if (applicationInfo != null) {
                String str2 = applicationInfo.name;
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("name", str2);
                jSONObject2.put("application", jSONObject3);
            }
            jSONObject.put("manifest", jSONObject2);
        } catch (JSONException unused2) {
            LogInstrumentation.d("Assurance", "Failed to put version details into fallbackManifestData");
        }
        return jSONObject;
    }

    boolean m(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("manifest")) == null) {
            return false;
        }
        String strOptString = jSONObjectOptJSONObject.optString("package", "");
        Application applicationB = ed.k0.f().a().b();
        return applicationB != null && strOptString.equals(applicationB.getPackageName());
    }
}
