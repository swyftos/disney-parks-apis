package com.google.firebase.messaging;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.util.Log;
import java.util.List;

/* JADX INFO: compiled from: Metadata.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
class M {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f31967a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f31968b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f31969c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f31970d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f31971e = 0;

    M(Context context) {
        this.f31967a = context;
    }

    static String c(com.google.firebase.e eVar) {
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
            return this.f31967a.getPackageManager().getPackageInfo(str, 0);
        } catch (PackageManager.NameNotFoundException e10) {
            Log.w("FirebaseMessaging", "Failed to find package " + e10);
            return null;
        }
    }

    private synchronized void h() {
        PackageInfo packageInfoF = f(this.f31967a.getPackageName());
        if (packageInfoF != null) {
            this.f31968b = Integer.toString(packageInfoF.versionCode);
            this.f31969c = packageInfoF.versionName;
        }
    }

    synchronized String a() {
        try {
            if (this.f31968b == null) {
                h();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f31968b;
    }

    synchronized String b() {
        try {
            if (this.f31969c == null) {
                h();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f31969c;
    }

    synchronized int d() {
        PackageInfo packageInfoF;
        try {
            if (this.f31970d == 0 && (packageInfoF = f("com.google.android.gms")) != null) {
                this.f31970d = packageInfoF.versionCode;
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f31970d;
    }

    synchronized int e() {
        int i10 = this.f31971e;
        if (i10 != 0) {
            return i10;
        }
        PackageManager packageManager = this.f31967a.getPackageManager();
        if (packageManager.checkPermission("com.google.android.c2dm.permission.SEND", "com.google.android.gms") == -1) {
            Log.e("FirebaseMessaging", "Google Play services missing or without correct permission.");
            return 0;
        }
        if (!A4.l.h()) {
            Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
            intent.setPackage("com.google.android.gms");
            List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intent, 0);
            if (listQueryIntentServices != null && listQueryIntentServices.size() > 0) {
                this.f31971e = 1;
                return 1;
            }
        }
        Intent intent2 = new Intent("com.google.iid.TOKEN_REQUEST");
        intent2.setPackage("com.google.android.gms");
        List<ResolveInfo> listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent2, 0);
        if (listQueryBroadcastReceivers != null && listQueryBroadcastReceivers.size() > 0) {
            this.f31971e = 2;
            return 2;
        }
        Log.w("FirebaseMessaging", "Failed to resolve IID implementation package, falling back");
        if (A4.l.h()) {
            this.f31971e = 2;
        } else {
            this.f31971e = 1;
        }
        return this.f31971e;
    }

    boolean g() {
        return e() != 0;
    }
}
