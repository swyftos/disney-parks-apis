package com.google.firebase.iid;

import android.content.Context;
import android.util.Log;

/* JADX INFO: compiled from: com.google.firebase:firebase-iid@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class t {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static t f31878c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Boolean f31879a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Boolean f31880b = null;

    private t() {
    }

    public static synchronized t a() {
        try {
            if (f31878c == null) {
                f31878c = new t();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f31878c;
    }

    boolean b(Context context) {
        if (this.f31880b == null) {
            this.f31880b = Boolean.valueOf(context.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0);
        }
        if (!this.f31879a.booleanValue() && Log.isLoggable("FirebaseInstanceId", 3)) {
            Log.d("FirebaseInstanceId", "Missing Permission: android.permission.ACCESS_NETWORK_STATE this should normally be included by the manifest merger, but may needed to be manually added to your manifest");
        }
        return this.f31880b.booleanValue();
    }

    boolean c(Context context) {
        if (this.f31879a == null) {
            this.f31879a = Boolean.valueOf(context.checkCallingOrSelfPermission("android.permission.WAKE_LOCK") == 0);
        }
        if (!this.f31879a.booleanValue() && Log.isLoggable("FirebaseInstanceId", 3)) {
            Log.d("FirebaseInstanceId", "Missing Permission: android.permission.WAKE_LOCK this should normally be included by the manifest merger, but may needed to be manually added to your manifest");
        }
        return this.f31879a.booleanValue();
    }
}
