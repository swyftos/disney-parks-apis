package com.deploygate.sdk;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;

/* JADX INFO: compiled from: HostApp.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f25589a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f25590b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f25591c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f25592d;

    i(Context context) {
        ApplicationInfo applicationInfo;
        this.f25589a = context.getPackageName();
        try {
            applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
        } catch (PackageManager.NameNotFoundException unused) {
            applicationInfo = null;
        }
        if (applicationInfo == null) {
            this.f25591c = false;
            this.f25590b = false;
            this.f25592d = 0;
        } else {
            this.f25591c = (applicationInfo.flags & 2) != 0;
            this.f25590b = true;
            this.f25592d = applicationInfo.metaData.getInt("com.deploygate.sdk.version", 0);
        }
    }
}
