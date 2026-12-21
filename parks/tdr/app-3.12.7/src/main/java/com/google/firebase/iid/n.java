package com.google.firebase.iid;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.util.Log;
import java.util.List;

/* JADX INFO: compiled from: com.google.firebase:firebase-iid@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f31866a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f31867b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f31868c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f31869d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f31870e = 0;

    public n(Context context) {
        this.f31866a = context;
    }

    public static String c(com.google.firebase.e eVar) {
        String strD = eVar.m().d();
        if (strD != null) {
            return strD;
        }
        String strC = eVar.m().c();
        if (!strC.startsWith("1:")) {
            return strC;
        }
        String[] strArrSplit = strC.split(":");
        if (strArrSplit.length < 2) {
            return null;
        }
        String str = strArrSplit[1];
        if (str.isEmpty()) {
            return null;
        }
        return str;
    }

    private PackageInfo f(String str) {
        try {
            return this.f31866a.getPackageManager().getPackageInfo(str, 0);
        } catch (PackageManager.NameNotFoundException e10) {
            String strValueOf = String.valueOf(e10);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 23);
            sb2.append("Failed to find package ");
            sb2.append(strValueOf);
            Log.w("FirebaseInstanceId", sb2.toString());
            return null;
        }
    }

    private synchronized void h() {
        PackageInfo packageInfoF = f(this.f31866a.getPackageName());
        if (packageInfoF != null) {
            this.f31867b = Integer.toString(packageInfoF.versionCode);
            this.f31868c = packageInfoF.versionName;
        }
    }

    public synchronized String a() {
        try {
            if (this.f31867b == null) {
                h();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f31867b;
    }

    public synchronized String b() {
        try {
            if (this.f31868c == null) {
                h();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f31868c;
    }

    public synchronized int d() {
        PackageInfo packageInfoF;
        try {
            if (this.f31869d == 0 && (packageInfoF = f("com.google.android.gms")) != null) {
                this.f31869d = packageInfoF.versionCode;
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f31869d;
    }

    public synchronized int e() {
        int i10 = this.f31870e;
        if (i10 != 0) {
            return i10;
        }
        PackageManager packageManager = this.f31866a.getPackageManager();
        if (packageManager.checkPermission("com.google.android.c2dm.permission.SEND", "com.google.android.gms") == -1) {
            Log.e("FirebaseInstanceId", "Google Play services missing or without correct permission.");
            return 0;
        }
        int i11 = 1;
        if (!A4.l.h()) {
            Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
            intent.setPackage("com.google.android.gms");
            List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intent, 0);
            if (listQueryIntentServices != null && listQueryIntentServices.size() > 0) {
                this.f31870e = 1;
                return 1;
            }
        }
        Intent intent2 = new Intent("com.google.iid.TOKEN_REQUEST");
        intent2.setPackage("com.google.android.gms");
        List<ResolveInfo> listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent2, 0);
        if (listQueryBroadcastReceivers != null && listQueryBroadcastReceivers.size() > 0) {
            this.f31870e = 2;
            return 2;
        }
        Log.w("FirebaseInstanceId", "Failed to resolve IID implementation package, falling back");
        if (A4.l.h()) {
            this.f31870e = 2;
            i11 = 2;
        } else {
            this.f31870e = 1;
        }
        return i11;
    }

    public boolean g() {
        return e() != 0;
    }
}
