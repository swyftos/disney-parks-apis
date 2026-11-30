package ed;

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

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class i implements j {
    i() {
    }

    private PackageInfo A() {
        Context contextX = x();
        if (contextX == null) {
            return null;
        }
        try {
            PackageManager packageManager = contextX.getPackageManager();
            if (packageManager == null) {
                return null;
            }
            return packageManager.getPackageInfo(contextX.getPackageName(), 0);
        } catch (Exception e) {
            t.a("Services", "DeviceInfoService", String.format("PackageManager couldn't find application version (%s)", e.getLocalizedMessage()), new Object[0]);
            return null;
        }
    }

    private boolean B(String str) {
        return str == null || str.trim().isEmpty();
    }

    private Context x() {
        return k0.f().a().getApplicationContext();
    }

    private Activity y() {
        return k0.f().a().c();
    }

    private Locale z(Resources resources) {
        Configuration configuration;
        if (resources == null || (configuration = resources.getConfiguration()) == null) {
            return null;
        }
        return configuration.getLocales().get(0);
    }

    @Override // ed.j
    public j.a a() {
        Resources resources;
        Context contextX = x();
        if (contextX != null && (resources = contextX.getResources()) != null) {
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

    @Override // ed.j
    public String b() {
        ApplicationInfo applicationInfo;
        Context contextX = x();
        if (contextX == null) {
            return null;
        }
        try {
            PackageManager packageManager = contextX.getPackageManager();
            if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(contextX.getPackageName(), 0)) == null) {
                return null;
            }
            return (String) packageManager.getApplicationLabel(applicationInfo);
        } catch (Exception e) {
            t.a("Services", "DeviceInfoService", String.format("PackageManager couldn't find application name (%s)", e), new Object[0]);
            return null;
        }
    }

    @Override // ed.j
    public String c() {
        Context contextX = x();
        if (contextX == null) {
            return null;
        }
        return contextX.getPackageName();
    }

    @Override // ed.j
    public String d() {
        return Build.ID;
    }

    @Override // ed.j
    public String e() {
        PackageInfo packageInfoA = A();
        if (packageInfoA != null) {
            return packageInfoA.versionName;
        }
        return null;
    }

    @Override // ed.j
    public Locale f() {
        return z(Resources.getSystem());
    }

    @Override // ed.j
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

    @Override // ed.j
    public InputStream getAsset(String str) {
        Context contextX = x();
        if (!B(str) && contextX != null) {
            Resources resources = contextX.getResources();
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

    @Override // ed.j
    public String getDevice() {
        return Build.DEVICE;
    }

    @Override // ed.j
    public String h() {
        return "Application";
    }

    @Override // ed.j
    public String i() {
        return "android";
    }

    @Override // ed.j
    public j.b j() {
        Resources resources;
        Context contextX = x();
        if (contextX == null || (resources = contextX.getResources()) == null) {
            return null;
        }
        return new k(resources.getDisplayMetrics());
    }

    @Override // ed.j
    public String k() {
        return Build.MANUFACTURER;
    }

    @Override // ed.j
    public String l() {
        return Build.BRAND;
    }

    @Override // ed.j
    public String m() {
        String str = p() + " " + q();
        if (B(str)) {
            str = "unknown";
        }
        String strG = g();
        if (B(strG)) {
            strG = "unknown";
        }
        return String.format("Mozilla/5.0 (Linux; U; %s; %s; %s Build/%s)", str, strG, B(u()) ? "unknown" : u(), B(d()) ? "unknown" : d());
    }

    @Override // ed.j
    public Locale n() {
        Context contextX = x();
        if (contextX == null) {
            return null;
        }
        return z(contextX.getResources());
    }

    @Override // ed.j
    public int o() {
        Activity activityY = y();
        if (activityY == null) {
            return 0;
        }
        return activityY.getResources().getConfiguration().orientation;
    }

    @Override // ed.j
    public String p() {
        return "Android";
    }

    @Override // ed.j
    public String q() {
        return Build.VERSION.RELEASE;
    }

    @Override // ed.j
    public String r() {
        TelephonyManager telephonyManager;
        Context contextX = x();
        if (contextX == null || (telephonyManager = (TelephonyManager) contextX.getSystemService("phone")) == null) {
            return null;
        }
        return telephonyManager.getNetworkOperatorName();
    }

    @Override // ed.j
    public File s() {
        Context contextX = x();
        if (contextX == null) {
            return null;
        }
        return contextX.getCacheDir();
    }

    @Override // ed.j
    public String t() {
        Context contextX = x();
        if (contextX == null) {
            return null;
        }
        return Settings.Secure.getString(contextX.getContentResolver(), "android_id");
    }

    @Override // ed.j
    public String u() {
        return Build.MODEL;
    }

    @Override // ed.j
    public String v() {
        int iLongValue;
        PackageInfo packageInfoA = A();
        if (packageInfoA == null) {
            return null;
        }
        Locale locale = Locale.US;
        try {
            iLongValue = (int) ((Long) packageInfoA.getClass().getDeclaredMethod("getLongVersionCode", null).invoke(packageInfoA, null)).longValue();
        } catch (Exception e) {
            t.a("Services", "DeviceInfoService", String.format("Failed to get app version code, (%s)", e), new Object[0]);
            iLongValue = 0;
        }
        if (iLongValue > 0) {
            return String.format(locale, "%d", Integer.valueOf(iLongValue));
        }
        return null;
    }

    @Override // ed.j
    public String w(String str) {
        Context contextX = x();
        if (!B(str) && contextX != null) {
            PackageManager packageManager = contextX.getPackageManager();
            if (packageManager == null) {
                t.a("Services", "DeviceInfoService", String.format("%s (Package Manager), unable to read property for key (%s).", "Unexpected Null Value", str), new Object[0]);
                return null;
            }
            try {
                ApplicationInfo applicationInfo = packageManager.getApplicationInfo(contextX.getPackageName(), 128);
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
