package com.braze.managers;

import android.app.ActivityManager;
import android.app.NotificationManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.telephony.TelephonyManager;
import com.braze.configuration.BrazeConfigurationProvider;
import com.braze.enums.DataStoreKey;
import com.braze.support.BrazeLogger;
import java.util.Locale;
import java.util.TimeZone;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class x implements n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f24229a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final BrazeConfigurationProvider f24230b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f24231c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.braze.storage.w0 f24232d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public PackageInfo f24233e;

    public x(Context context, BrazeConfigurationProvider configurationProvider) {
        C4448t.f(context, "context");
        C4448t.f(configurationProvider, "configurationProvider");
        this.f24229a = context;
        this.f24230b = configurationProvider;
        PackageInfo packageInfoJ = j();
        this.f24231c = packageInfoJ != null ? packageInfoJ.versionName : null;
        this.f24232d = new com.braze.storage.w0(context);
    }

    public static final String a() {
        return "App version code could not be read. Returning null";
    }

    public static final String g() {
        return "Failed to collect background restriction information from Activity Manager";
    }

    public static final String i() {
        return "Caught exception while reading the phone carrier name.";
    }

    public final com.braze.models.outgoing.h b() {
        BrazeConfigurationProvider configurationProvider = this.f24230b;
        C4448t.f(configurationProvider, "configurationProvider");
        String strValueOf = String.valueOf(Build.VERSION.SDK_INT);
        String strH = h();
        String str = Build.BRAND;
        if (str == null || Ua.s.i0(str)) {
            str = null;
        }
        String str2 = Build.MODEL;
        Locale locale = Locale.getDefault();
        C4448t.e(locale, "getDefault(...)");
        C4448t.f(locale, "locale");
        String string = locale.toString();
        C4448t.e(string, "toString(...)");
        TimeZone timeZone = TimeZone.getDefault();
        C4448t.e(timeZone, "getDefault(...)");
        return new com.braze.models.outgoing.h(configurationProvider, strValueOf, strH, str, str2, string, timeZone.getID(), Boolean.valueOf(d()), Boolean.valueOf(f()), this.f24232d.readString(DataStoreKey.GOOGLE_ADVERTISING_ID, null), this.f24232d.readBoolean(DataStoreKey.AD_TRACKING_ENABLED, null));
    }

    public final String c() {
        PackageInfo packageInfoJ = j();
        if (packageInfoJ == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.S3
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.managers.x.a();
                }
            }, 7, (Object) null);
            return null;
        }
        return packageInfoJ.getLongVersionCode() + ".0.0.0";
    }

    public final boolean d() {
        Object systemService = this.f24229a.getSystemService("notification");
        C4448t.d(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        return ((NotificationManager) systemService).areNotificationsEnabled();
    }

    public final boolean f() {
        try {
            Object systemService = this.f24229a.getSystemService("activity");
            C4448t.d(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
            return ((ActivityManager) systemService).isBackgroundRestricted();
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e10, false, new Ka.a() { // from class: L2.R3
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.managers.x.g();
                }
            }, 4, (Object) null);
            return false;
        }
    }

    public final String h() {
        try {
            Object systemService = this.f24229a.getSystemService("phone");
            C4448t.d(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
            String networkOperatorName = ((TelephonyManager) systemService).getNetworkOperatorName();
            if (networkOperatorName != null) {
                return Ua.s.d1(networkOperatorName).toString();
            }
            return null;
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e10, false, new Ka.a() { // from class: L2.Q3
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.managers.x.i();
                }
            }, 4, (Object) null);
            return null;
        }
    }

    public final PackageInfo j() {
        PackageInfo packageInfo = this.f24233e;
        if (packageInfo != null) {
            return packageInfo;
        }
        final String packageName = this.f24229a.getPackageName();
        try {
            PackageInfo packageInfo2 = Build.VERSION.SDK_INT >= 33 ? this.f24229a.getPackageManager().getPackageInfo(packageName, PackageManager.PackageInfoFlags.of(0L)) : this.f24229a.getPackageManager().getPackageInfo(packageName, 0);
            this.f24233e = packageInfo2;
            return packageInfo2;
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e10, false, new Ka.a() { // from class: L2.P3
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.managers.x.a(packageName);
                }
            }, 4, (Object) null);
            ApplicationInfo applicationInfo = this.f24229a.getApplicationInfo();
            PackageInfo packageArchiveInfo = Build.VERSION.SDK_INT >= 33 ? this.f24229a.getPackageManager().getPackageArchiveInfo(applicationInfo.sourceDir, PackageManager.PackageInfoFlags.of(0L)) : this.f24229a.getPackageManager().getPackageArchiveInfo(applicationInfo.sourceDir, 0);
            this.f24233e = packageArchiveInfo;
            return packageArchiveInfo;
        }
    }

    public static final String a(String str) {
        return "Unable to inspect package [" + str + "]";
    }
}
