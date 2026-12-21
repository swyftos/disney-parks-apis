package com.google.firebase.messaging;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.PowerManager;
import android.util.Log;
import java.io.IOException;

/* JADX INFO: compiled from: TopicsSyncTask.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
class h0 implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Object f32067f = new Object();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static Boolean f32068g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static Boolean f32069h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f32070a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final M f32071b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final PowerManager.WakeLock f32072c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final g0 f32073d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f32074e;

    /* JADX INFO: compiled from: TopicsSyncTask.java */
    class a extends BroadcastReceiver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private h0 f32075a;

        public a(h0 h0Var) {
            this.f32075a = h0Var;
        }

        public void a() {
            if (h0.j()) {
                Log.d("FirebaseMessaging", "Connectivity change received registered");
            }
            h0.this.f32070a.registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        }

        @Override // android.content.BroadcastReceiver
        public synchronized void onReceive(Context context, Intent intent) {
            try {
                h0 h0Var = this.f32075a;
                if (h0Var == null) {
                    return;
                }
                if (h0Var.i()) {
                    if (h0.j()) {
                        Log.d("FirebaseMessaging", "Connectivity changed. Starting background sync.");
                    }
                    this.f32075a.f32073d.l(this.f32075a, 0L);
                    context.unregisterReceiver(this);
                    this.f32075a = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    h0(g0 g0Var, Context context, M m10, long j10) {
        this.f32073d = g0Var;
        this.f32070a = context;
        this.f32074e = j10;
        this.f32071b = m10;
        this.f32072c = ((PowerManager) context.getSystemService("power")).newWakeLock(1, "wake:com.google.firebase.messaging");
    }

    private static String e(String str) {
        return "Missing Permission: " + str + ". This permission should normally be included by the manifest merger, but may needed to be manually added to your manifest";
    }

    private static boolean f(Context context) {
        boolean zBooleanValue;
        synchronized (f32067f) {
            try {
                Boolean bool = f32069h;
                Boolean boolValueOf = Boolean.valueOf(bool == null ? g(context, "android.permission.ACCESS_NETWORK_STATE", bool) : bool.booleanValue());
                f32069h = boolValueOf;
                zBooleanValue = boolValueOf.booleanValue();
            } catch (Throwable th) {
                throw th;
            }
        }
        return zBooleanValue;
    }

    private static boolean g(Context context, String str, Boolean bool) {
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean z10 = context.checkCallingOrSelfPermission(str) == 0;
        if (!z10 && Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", e(str));
        }
        return z10;
    }

    private static boolean h(Context context) {
        boolean zBooleanValue;
        synchronized (f32067f) {
            try {
                Boolean bool = f32068g;
                Boolean boolValueOf = Boolean.valueOf(bool == null ? g(context, "android.permission.WAKE_LOCK", bool) : bool.booleanValue());
                f32068g = boolValueOf;
                zBooleanValue = boolValueOf.booleanValue();
            } catch (Throwable th) {
                throw th;
            }
        }
        return zBooleanValue;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized boolean i() {
        NetworkInfo activeNetworkInfo;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) this.f32070a.getSystemService("connectivity");
            activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
        } catch (Throwable th) {
            throw th;
        }
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean j() {
        return Log.isLoggable("FirebaseMessaging", 3);
    }

    @Override // java.lang.Runnable
    @SuppressLint({"Wakelock"})
    public void run() {
        PowerManager.WakeLock wakeLock;
        if (h(this.f32070a)) {
            this.f32072c.acquire(C3240d.f32035a);
        }
        try {
            try {
                try {
                    this.f32073d.n(true);
                    if (!this.f32071b.g()) {
                        this.f32073d.n(false);
                        if (!h(this.f32070a)) {
                            return;
                        } else {
                            wakeLock = this.f32072c;
                        }
                    } else if (!f(this.f32070a) || i()) {
                        if (this.f32073d.r()) {
                            this.f32073d.n(false);
                        } else {
                            this.f32073d.s(this.f32074e);
                        }
                        if (!h(this.f32070a)) {
                            return;
                        } else {
                            wakeLock = this.f32072c;
                        }
                    } else {
                        new a(this).a();
                        if (!h(this.f32070a)) {
                            return;
                        } else {
                            wakeLock = this.f32072c;
                        }
                    }
                    wakeLock.release();
                } catch (RuntimeException unused) {
                    Log.i("FirebaseMessaging", "TopicsSyncTask's wakelock was already released due to timeout.");
                }
            } catch (IOException e10) {
                Log.e("FirebaseMessaging", "Failed to sync topics. Won't retry sync. " + e10.getMessage());
                this.f32073d.n(false);
                if (h(this.f32070a)) {
                    this.f32072c.release();
                }
            }
        } catch (Throwable th) {
            if (h(this.f32070a)) {
                try {
                    this.f32072c.release();
                } catch (RuntimeException unused2) {
                    Log.i("FirebaseMessaging", "TopicsSyncTask's wakelock was already released due to timeout.");
                }
            }
            throw th;
        }
    }
}
