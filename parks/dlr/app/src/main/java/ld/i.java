package ld;

import android.app.Activity;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.Locale;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
class i implements j {
    i() {
    }

    private boolean A(String str) {
        return str == null || str.trim().isEmpty();
    }

    private Context w() {
        return k0.f().a().getApplicationContext();
    }

    private Activity x() {
        return k0.f().a().c();
    }

    private Locale y(Resources resources) {
        Configuration configuration;
        if (resources == null || (configuration = resources.getConfiguration()) == null) {
            return null;
        }
        return configuration.getLocales().get(0);
    }

    private PackageInfo z() {
        Context contextW = w();
        if (contextW == null) {
            return null;
        }
        try {
            PackageManager packageManager = contextW.getPackageManager();
            if (packageManager == null) {
                return null;
            }
            return packageManager.getPackageInfo(contextW.getPackageName(), 0);
        } catch (Exception e) {
            t.a("Services", "DeviceInfoService", String.format("PackageManager couldn't find application version (%s)", e.getLocalizedMessage()), new Object[0]);
            return null;
        }
    }

    @Override // ld.j
    public String a() {
        ApplicationInfo applicationInfo;
        Context contextW = w();
        if (contextW == null) {
            return null;
        }
        try {
            PackageManager packageManager = contextW.getPackageManager();
            if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(contextW.getPackageName(), 0)) == null) {
                return null;
            }
            return (String) packageManager.getApplicationLabel(applicationInfo);
        } catch (Exception e) {
            t.a("Services", "DeviceInfoService", String.format("PackageManager couldn't find application name (%s)", e), new Object[0]);
            return null;
        }
    }

    @Override // ld.j
    public String b() {
        return Build.MODEL;
    }

    @Override // ld.j
    public String c() {
        Context contextW = w();
        if (contextW == null) {
            return null;
        }
        return contextW.getPackageName();
    }

    @Override // ld.j
    public String d() {
        return Build.ID;
    }

    @Override // ld.j
    public String e() {
        PackageInfo packageInfoZ = z();
        if (packageInfoZ != null) {
            return packageInfoZ.versionName;
        }
        return null;
    }

    @Override // ld.j
    public Locale f() {
        return y(Resources.getSystem());
    }

    @Override // ld.j
    public String g() {
        Locale localeN = n();
        if (localeN == null) {
            localeN = Locale.US;
        }
        String language = localeN.getLanguage();
        String country = localeN.getCountry();
        if (country.isEmpty()) {
            return language;
        }
        return language + "-" + country;
    }

    @Override // ld.j
    public InputStream getAsset(String str) {
        Context contextW = w();
        if (!A(str) && contextW != null) {
            Resources resources = contextW.getResources();
            if (resources == null) {
                t.a("Services", "DeviceInfoService", String.format("%s (Resources), unable to read (%s) from the the assets folder.", "Unexpected Null Value", str), new Object[0]);
                return null;
            }
            AssetManager assets = resources.getAssets();
            if (assets == null) {
                t.a("Services", "DeviceInfoService", String.format("%s (AssetManager), unable to read (%s) from the the assets folder.", "Unexpected Null Value", str), new Object[0]);
                return null;
            }
            try {
                return assets.open(str);
            } catch (IOException e) {
                t.a("Services", "DeviceInfoService", String.format("Unable to read (%s) from the the assets folder. (%s)", str, e), new Object[0]);
            }
        }
        return null;
    }

    @Override // ld.j
    public String getDevice() {
        return Build.DEVICE;
    }

    @Override // ld.j
    public j.a getDeviceType() {
        Resources resources;
        Context contextW = w();
        if (contextW != null && (resources = contextW.getResources()) != null) {
            if ((resources.getConfiguration().uiMode & 15) == 6) {
                return j.a.WATCH;
            }
            DisplayMetrics displayMetrics = resources.getDisplayMetrics();
            float f = displayMetrics.heightPixels / displayMetrics.ydpi;
            float f2 = displayMetrics.widthPixels / displayMetrics.xdpi;
            return Math.sqrt((double) ((f2 * f2) + (f * f))) >= 6.5d ? j.a.TABLET : j.a.PHONE;
        }
        return j.a.UNKNOWN;
    }

    @Override // ld.j
    public String h() {
        return "Application";
    }

    @Override // ld.j
    public String i() {
        return "android";
    }

    @Override // ld.j
    public j.b j() {
        Resources resources;
        Context contextW = w();
        if (contextW == null || (resources = contextW.getResources()) == null) {
            return null;
        }
        return new k(resources.getDisplayMetrics());
    }

    @Override // ld.j
    public String k() {
        return Build.MANUFACTURER;
    }

    @Override // ld.j
    public String l() {
        return Build.BRAND;
    }

    @Override // ld.j
    public String m() {
        String str = p() + " " + q();
        if (A(str)) {
            str = "unknown";
        }
        String strG = g();
        if (A(strG)) {
            strG = "unknown";
        }
        return String.format("Mozilla/5.0 (Linux; U; %s; %s; %s Build/%s)", str, strG, A(b()) ? "unknown" : b(), A(d()) ? "unknown" : d());
    }

    @Override // ld.j
    public Locale n() {
        Context contextW = w();
        if (contextW == null) {
            return null;
        }
        return y(contextW.getResources());
    }

    @Override // ld.j
    public int o() {
        Activity activityX = x();
        if (activityX == null) {
            return 0;
        }
        return activityX.getResources().getConfiguration().orientation;
    }

    @Override // ld.j
    public String p() {
        return "Android";
    }

    @Override // ld.j
    public String q() {
        return Build.VERSION.RELEASE;
    }

    @Override // ld.j
    public String r() {
        TelephonyManager telephonyManager;
        Context contextW = w();
        if (contextW == null || (telephonyManager = (TelephonyManager) contextW.getSystemService("phone")) == null) {
            return null;
        }
        return telephonyManager.getNetworkOperatorName();
    }

    @Override // ld.j
    public File s() {
        Context contextW = w();
        if (contextW == null) {
            return null;
        }
        return contextW.getCacheDir();
    }

    @Override // ld.j
    public String t() {
        Context contextW = w();
        if (contextW == null) {
            return null;
        }
        return Settings.Secure.getString(contextW.getContentResolver(), "android_id");
    }

    @Override // ld.j
    public String u() {
        int iLongValue;
        PackageInfo packageInfoZ = z();
        if (packageInfoZ == null) {
            return null;
        }
        Locale locale = Locale.US;
        try {
            iLongValue = (int) ((Long) packageInfoZ.getClass().getDeclaredMethod("getLongVersionCode", null).invoke(packageInfoZ, null)).longValue();
        } catch (Exception e) {
            t.a("Services", "DeviceInfoService", String.format("Failed to get app version code, (%s)", e), new Object[0]);
            iLongValue = 0;
        }
        if (iLongValue > 0) {
            return String.format(locale, "%d", Integer.valueOf(iLongValue));
        }
        return null;
    }

    @Override // ld.j
    public String v(String str) {
        Context contextW = w();
        if (!A(str) && contextW != null) {
            PackageManager packageManager = contextW.getPackageManager();
            if (packageManager == null) {
                t.a("Services", "DeviceInfoService", String.format("%s (Package Manager), unable to read property for key (%s).", "Unexpected Null Value", str), new Object[0]);
                return null;
            }
            try {
                ApplicationInfo applicationInfo = packageManager.getApplicationInfo(contextW.getPackageName(), 128);
                if (applicationInfo == null) {
                    t.a("Services", "DeviceInfoService", String.format("%s (Application info), unable to read property for key (%s).", "Unexpected Null Value", str), new Object[0]);
                    return null;
                }
                Bundle bundle = applicationInfo.metaData;
                if (bundle != null) {
                    return bundle.getString(str);
                }
                t.a("Services", "DeviceInfoService", String.format("%s (ApplicationInfo's metaData), unable to read property for key (%s).", "Unexpected Null Value", str), new Object[0]);
                return null;
            } catch (Exception e) {
                t.a("Services", "DeviceInfoService", String.format("Unable to read property for key (%s). Exception - (%s)", str, e), new Object[0]);
            }
        }
        return null;
    }
}
