package com.google.firebase.messaging;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.PowerManager;
import android.util.Log;
import com.google.firebase.iid.zzao;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.firebase:firebase-messaging@@20.2.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Instrumented
final class zzad implements Runnable {
    private static final Object zzf = new Object();
    private static Boolean zzg;
    private static Boolean zzh;
    private final Context zza;
    private final zzao zzb;
    private final PowerManager.WakeLock zzc;
    private final zzab zzd;
    private final long zze;

    zzad(zzab zzabVar, Context context, zzao zzaoVar, long j) {
        this.zzd = zzabVar;
        this.zza = context;
        this.zze = j;
        this.zzb = zzaoVar;
        this.zzc = ((PowerManager) context.getSystemService("power")).newWakeLock(1, "wake:com.google.firebase.messaging");
    }

    @Override // java.lang.Runnable
    @SuppressLint({"Wakelock"})
    public final void run() {
        boolean zZza;
        if (zza(this.zza)) {
            this.zzc.acquire(zzd.zza);
        }
        try {
            this.zzd.zza(true);
            if (!this.zzb.zza()) {
                this.zzd.zza(false);
            } else {
                if (zzb(this.zza) && !zzb()) {
                    zzac zzacVar = new zzac(this, this);
                    if (Log.isLoggable("FirebaseMessaging", 3)) {
                        LogInstrumentation.d("FirebaseMessaging", "Connectivity change received registered");
                    }
                    zzacVar.zza.zza.registerReceiver(zzacVar, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                    if (zZza) {
                        try {
                            return;
                        } catch (RuntimeException unused) {
                            return;
                        }
                    }
                    return;
                }
                if (this.zzd.zzb()) {
                    this.zzd.zza(false);
                } else {
                    this.zzd.zza(this.zze);
                }
            }
        } catch (IOException e) {
            String strValueOf = String.valueOf(e.getMessage());
            LogInstrumentation.e("FirebaseMessaging", strValueOf.length() != 0 ? "Failed to sync topics. Won't retry sync. ".concat(strValueOf) : new String("Failed to sync topics. Won't retry sync. "));
            this.zzd.zza(false);
        } finally {
            if (zza(this.zza)) {
                try {
                    this.zzc.release();
                } catch (RuntimeException unused2) {
                    LogInstrumentation.i("FirebaseMessaging", "TopicsSyncTask's wakelock was already released due to timeout.");
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized boolean zzb() {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) this.zza.getSystemService("connectivity");
            NetworkInfo activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
            return activeNetworkInfo != null && activeNetworkInfo.isConnected();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean zzc() {
        return Log.isLoggable("FirebaseMessaging", 3);
    }

    private static boolean zza(Context context) {
        boolean zBooleanValue;
        synchronized (zzf) {
            try {
                Boolean bool = zzg;
                if (bool == null) {
                    zBooleanValue = zza(context, "android.permission.WAKE_LOCK", bool);
                } else {
                    zBooleanValue = bool.booleanValue();
                }
                zzg = Boolean.valueOf(zBooleanValue);
            } catch (Throwable th) {
                throw th;
            }
        }
        return zBooleanValue;
    }

    private static boolean zzb(Context context) {
        boolean zBooleanValue;
        synchronized (zzf) {
            try {
                Boolean bool = zzh;
                if (bool == null) {
                    zBooleanValue = zza(context, "android.permission.ACCESS_NETWORK_STATE", bool);
                } else {
                    zBooleanValue = bool.booleanValue();
                }
                zzh = Boolean.valueOf(zBooleanValue);
            } catch (Throwable th) {
                throw th;
            }
        }
        return zBooleanValue;
    }

    private static boolean zza(Context context, String str, Boolean bool) {
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean z = context.checkCallingOrSelfPermission(str) == 0;
        if (!z && Log.isLoggable("FirebaseMessaging", 3)) {
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 142);
            sb.append("Missing Permission: ");
            sb.append(str);
            sb.append(". This permission should normally be included by the manifest merger, but may needed to be manually added to your manifest");
            LogInstrumentation.d("FirebaseMessaging", sb.toString());
        }
        return z;
    }
}
