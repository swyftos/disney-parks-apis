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
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class x implements n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f14751a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final BrazeConfigurationProvider f14752b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f14753c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.braze.storage.w0 f14754d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public PackageInfo f14755e;

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public x(Context context, BrazeConfigurationProvider brazeConfigurationProvider) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(context, "context");
        kotlin.jvm.internal.t.f(brazeConfigurationProvider, "configurationProvider");
        this.f14751a = context;
        this.f14752b = brazeConfigurationProvider;
        PackageInfo packageInfoJ = j();
        this.f14753c = packageInfoJ != null ? packageInfoJ.versionName : null;
        this.f14754d = new com.braze.storage.w0(context);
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

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final com.braze.models.outgoing.h b() throws NoWhenBranchMatchedException {
        BrazeConfigurationProvider brazeConfigurationProvider = this.f14752b;
        kotlin.jvm.internal.t.f(brazeConfigurationProvider, "configurationProvider");
        String strValueOf = String.valueOf(Build.VERSION.SDK_INT);
        String strH = h();
        String str = Build.BRAND;
        if (str == null || Ua.s.i0(str)) {
            str = null;
        }
        String str2 = Build.MODEL;
        Locale locale = Locale.getDefault();
        kotlin.jvm.internal.t.e(locale, "getDefault(...)");
        kotlin.jvm.internal.t.f(locale, "locale");
        String string = locale.toString();
        kotlin.jvm.internal.t.e(string, "toString(...)");
        TimeZone timeZone = TimeZone.getDefault();
        kotlin.jvm.internal.t.e(timeZone, "getDefault(...)");
        return new com.braze.models.outgoing.h(brazeConfigurationProvider, strValueOf, strH, str, str2, string, timeZone.getID(), Boolean.valueOf(d()), Boolean.valueOf(f()), this.f14754d.readString(DataStoreKey.GOOGLE_ADVERTISING_ID, null), this.f14754d.readBoolean(DataStoreKey.AD_TRACKING_ENABLED, null));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final String c() throws NoWhenBranchMatchedException {
        PackageInfo packageInfoJ = j();
        if (packageInfoJ == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.S3
                public final Object invoke() {
                    return com.braze.managers.x.a();
                }
            }, 7, (Object) null);
            return null;
        }
        return packageInfoJ.getLongVersionCode() + ".0.0.0";
    }

    public final boolean d() {
        Object systemService = this.f14751a.getSystemService("notification");
        kotlin.jvm.internal.t.d(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        return ((NotificationManager) systemService).areNotificationsEnabled();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean f() throws NoWhenBranchMatchedException {
        try {
            Object systemService = this.f14751a.getSystemService("activity");
            kotlin.jvm.internal.t.d(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
            return ((ActivityManager) systemService).isBackgroundRestricted();
        } catch (Exception e5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: M2.R3
                public final Object invoke() {
                    return com.braze.managers.x.g();
                }
            }, 4, (Object) null);
            return false;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final String h() throws NoWhenBranchMatchedException {
        try {
            Object systemService = this.f14751a.getSystemService("phone");
            kotlin.jvm.internal.t.d(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
            String networkOperatorName = ((TelephonyManager) systemService).getNetworkOperatorName();
            if (networkOperatorName != null) {
                return Ua.s.d1(networkOperatorName).toString();
            }
            return null;
        } catch (Exception e5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: M2.Q3
                public final Object invoke() {
                    return com.braze.managers.x.i();
                }
            }, 4, (Object) null);
            return null;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final PackageInfo j() throws NoWhenBranchMatchedException {
        PackageInfo packageInfo = this.f14755e;
        if (packageInfo != null) {
            return packageInfo;
        }
        final String packageName = this.f14751a.getPackageName();
        try {
            PackageInfo packageInfo2 = Build.VERSION.SDK_INT >= 33 ? this.f14751a.getPackageManager().getPackageInfo(packageName, PackageManager.PackageInfoFlags.of(0L)) : this.f14751a.getPackageManager().getPackageInfo(packageName, 0);
            this.f14755e = packageInfo2;
            return packageInfo2;
        } catch (Exception e5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: M2.P3
                public final Object invoke() {
                    return com.braze.managers.x.a(packageName);
                }
            }, 4, (Object) null);
            ApplicationInfo applicationInfo = this.f14751a.getApplicationInfo();
            PackageInfo packageArchiveInfo = Build.VERSION.SDK_INT >= 33 ? this.f14751a.getPackageManager().getPackageArchiveInfo(applicationInfo.sourceDir, PackageManager.PackageInfoFlags.of(0L)) : this.f14751a.getPackageManager().getPackageArchiveInfo(applicationInfo.sourceDir, 0);
            this.f14755e = packageArchiveInfo;
            return packageArchiveInfo;
        }
    }

    public static final String a(String str) {
        return "Unable to inspect package [" + str + "]";
    }
}
