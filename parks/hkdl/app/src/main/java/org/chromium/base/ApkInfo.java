package org.chromium.base;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Process;
import internal.org.jni_zero.CalledByNative;
import org.apache.tika.metadata.TikaCoreProperties;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public final class ApkInfo {
    private static boolean c;
    private static PackageInfo d;
    private static volatile ApkInfo e;
    private static final Object f = new Object();
    private static String g;
    private final ApplicationInfo a;
    private final IApkInfo b;

    interface a {
        void a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, boolean z, int i);
    }

    private ApkInfo() {
        Long lValueOf;
        String strD;
        String strD2;
        String strD3;
        String strD4;
        String str;
        String str2;
        String[] packagesForUid;
        String string;
        c = true;
        IApkInfo iApkInfo = new IApkInfo();
        this.b = iApkInfo;
        Context contextD = g.d();
        String packageName = contextD.getPackageName();
        PackageManager packageManager = contextD.getPackageManager();
        iApkInfo.g = String.valueOf(ll0.a.c);
        if (e.i()) {
            e eVarC = e.c();
            strD = eVarC.d("host-package-name");
            strD2 = eVarC.d("host-package-label");
            strD3 = eVarC.d("package-name");
            strD4 = eVarC.d("package-version-name");
            String strD5 = eVarC.d("host-version-code");
            lValueOf = strD5 != null ? Long.valueOf(Long.parseLong(strD5)) : null;
        } else {
            lValueOf = null;
            strD = null;
            strD2 = null;
            strD3 = null;
            strD4 = null;
        }
        boolean z = (strD == null || strD2 == null || lValueOf == null || strD3 == null || strD4 == null) ? false : true;
        ApplicationInfo applicationInfo = contextD.getApplicationInfo();
        iApkInfo.e = (applicationInfo.flags & 2) != 0;
        if (z) {
            iApkInfo.b = (String) ll0.b.a(strD);
            iApkInfo.a = (String) ll0.b.a(strD2);
            iApkInfo.c = String.valueOf(ll0.b.a(lValueOf));
            iApkInfo.h = (String) ll0.b.a(strD4);
            iApkInfo.f = (String) ll0.b.a(strD3);
        } else {
            if (!g.g() || (packagesForUid = packageManager.getPackagesForUid(Process.myUid() - 10000)) == null || packagesForUid.length <= 0) {
                str = packageName;
                str2 = str;
            } else {
                str = packagesForUid[0];
                str2 = packageName + TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER + str;
            }
            iApkInfo.b = str2;
            iApkInfo.a = c(packageManager.getApplicationLabel(applicationInfo));
            if (d != null) {
                iApkInfo.c = String.valueOf(r.d((PackageInfo) ll0.b.a(r.c(str, 0))));
                PackageInfo packageInfo = d;
                iApkInfo.f = packageInfo.packageName;
                iApkInfo.h = c(packageInfo.versionName);
                applicationInfo = d.applicationInfo;
                d = null;
            } else {
                iApkInfo.f = packageName;
                iApkInfo.c = String.valueOf(ll0.a.c);
                iApkInfo.h = ho0.a.a();
            }
            packageName = str;
        }
        this.a = applicationInfo;
        iApkInfo.d = c(packageManager.getInstallerPackageName(packageName));
        if (ll0.a.b != 0) {
            try {
                string = g.d().getString(ll0.a.b);
            } catch (Exception unused) {
                string = "Not found";
            }
        } else {
            string = "Not Enabled";
        }
        IApkInfo iApkInfo2 = this.b;
        iApkInfo2.i = string;
        iApkInfo2.j = applicationInfo.targetSdkVersion;
    }

    public static String a() {
        return b().b.b;
    }

    public static ApkInfo b() {
        if (ll0.a.d) {
            return new ApkInfo();
        }
        if (e == null) {
            synchronized (f) {
                try {
                    if (e == null) {
                        e = new ApkInfo();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return e;
    }

    private static String c(CharSequence charSequence) {
        return charSequence == null ? "" : charSequence.toString();
    }

    public static void d(IApkInfo iApkInfo) {
        d.b().a(iApkInfo.b, iApkInfo.c, iApkInfo.a, iApkInfo.g, iApkInfo.h, iApkInfo.f, iApkInfo.i, iApkInfo.d, iApkInfo.e, iApkInfo.j);
    }

    @CalledByNative
    public static String getHostSigningCertSha256() {
        String strB;
        synchronized (f) {
            try {
                strB = g;
                if (strB == null) {
                    strB = r.b(a());
                    if (strB == null) {
                        strB = "";
                    }
                    g = strB;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return strB;
    }

    @CalledByNative
    private static void nativeReadyForFields() {
        d(b().b);
    }
}
