package com.google.android.gms.common;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.util.Log;
import com.google.android.gms.common.internal.C2608m;
import com.google.errorprone.annotations.RestrictedInheritance;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@RestrictedInheritance(allowedOnPath = ".*java.*/com/google/android/gms/common/testing/.*", explanation = "Sub classing of GMS Core's APIs are restricted to testing fakes.", link = "go/gmscore-restrictedinheritance")
public class h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static h f26588c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f26589a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile String f26590b;

    public h(Context context) {
        this.f26589a = context.getApplicationContext();
    }

    public static h a(Context context) {
        C2608m.l(context);
        synchronized (h.class) {
            try {
                if (f26588c == null) {
                    p.d(context);
                    f26588c = new h(context);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f26588c;
    }

    static final zzj d(PackageInfo packageInfo, zzj... zzjVarArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr != null) {
            if (signatureArr.length != 1) {
                Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
                return null;
            }
            zzk zzkVar = new zzk(packageInfo.signatures[0].toByteArray());
            for (int i10 = 0; i10 < zzjVarArr.length; i10++) {
                if (zzjVarArr[i10].equals(zzkVar)) {
                    return zzjVarArr[i10];
                }
            }
        }
        return null;
    }

    public static final boolean e(PackageInfo packageInfo, boolean z10) {
        PackageInfo packageInfo2;
        if (!z10) {
            packageInfo2 = packageInfo;
        } else if (packageInfo != null) {
            if ("com.android.vending".equals(packageInfo.packageName) || "com.google.android.gms".equals(packageInfo.packageName)) {
                ApplicationInfo applicationInfo = packageInfo.applicationInfo;
                z10 = (applicationInfo == null || (applicationInfo.flags & 129) == 0) ? false : true;
            }
            packageInfo2 = packageInfo;
        } else {
            packageInfo2 = null;
        }
        if (packageInfo != null && packageInfo2.signatures != null) {
            if ((z10 ? d(packageInfo2, o.f26819a) : d(packageInfo2, o.f26819a[0])) != null) {
                return true;
            }
        }
        return false;
    }

    @SuppressLint({"PackageManagerGetSignatures"})
    private final z f(String str, boolean z10, boolean z11) {
        z zVarC;
        ApplicationInfo applicationInfo;
        if (str == null) {
            return z.c("null pkg");
        }
        if (str.equals(this.f26590b)) {
            return z.b();
        }
        if (p.e()) {
            zVarC = p.b(str, g.e(this.f26589a), false, false);
        } else {
            try {
                PackageInfo packageInfo = this.f26589a.getPackageManager().getPackageInfo(str, 64);
                boolean zE = g.e(this.f26589a);
                if (packageInfo == null) {
                    zVarC = z.c("null pkg");
                } else {
                    Signature[] signatureArr = packageInfo.signatures;
                    if (signatureArr == null || signatureArr.length != 1) {
                        zVarC = z.c("single cert required");
                    } else {
                        zzk zzkVar = new zzk(packageInfo.signatures[0].toByteArray());
                        String str2 = packageInfo.packageName;
                        z zVarA = p.a(str2, zzkVar, zE, false);
                        zVarC = (!zVarA.f26843a || (applicationInfo = packageInfo.applicationInfo) == null || (applicationInfo.flags & 2) == 0 || !p.a(str2, zzkVar, false, true).f26843a) ? zVarA : z.c("debuggable release cert app rejected");
                    }
                }
            } catch (PackageManager.NameNotFoundException e10) {
                return z.d("no pkg ".concat(str), e10);
            }
        }
        if (zVarC.f26843a) {
            this.f26590b = str;
        }
        return zVarC;
    }

    public boolean b(PackageInfo packageInfo) {
        if (packageInfo == null) {
            return false;
        }
        if (e(packageInfo, false)) {
            return true;
        }
        if (e(packageInfo, true)) {
            if (g.e(this.f26589a)) {
                return true;
            }
            Log.w("GoogleSignatureVerifier", "Test-keys aren't accepted on this build.");
        }
        return false;
    }

    public boolean c(int i10) {
        z zVarC;
        String[] packagesForUid = this.f26589a.getPackageManager().getPackagesForUid(i10);
        if (packagesForUid == null || (packagesForUid.length) == 0) {
            zVarC = z.c("no pkgs");
        } else {
            zVarC = null;
            for (String str : packagesForUid) {
                zVarC = f(str, false, false);
                if (!zVarC.f26843a) {
                }
            }
            C2608m.l(zVarC);
        }
        zVarC.e();
        return zVarC.f26843a;
    }
}
