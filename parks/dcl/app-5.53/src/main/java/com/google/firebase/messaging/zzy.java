package com.google.firebase.messaging;

import android.content.Context;
import android.content.SharedPreferences;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.firebase:firebase-messaging@@20.2.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
final class zzy {
    private static WeakReference<zzy> zza;
    private final SharedPreferences zzb;
    private zzx zzc;
    private final Executor zzd;

    private zzy(SharedPreferences sharedPreferences, Executor executor) {
        this.zzd = executor;
        this.zzb = sharedPreferences;
    }

    private final synchronized void zzb() {
        this.zzc = zzx.zza(this.zzb, "topic_operation_queue", ",", this.zzd);
    }

    public static synchronized zzy zza(Context context, Executor executor) {
        zzy zzyVar;
        try {
            WeakReference<zzy> weakReference = zza;
            zzyVar = weakReference != null ? weakReference.get() : null;
            if (zzyVar == null) {
                zzyVar = new zzy(context.getSharedPreferences("com.google.android.gms.appid", 0), executor);
                zzyVar.zzb();
                zza = new WeakReference<>(zzyVar);
            }
        } catch (Throwable th) {
            throw th;
        }
        return zzyVar;
    }

    final synchronized zzz zza() {
        return zzz.zzc(this.zzc.zza());
    }

    final synchronized boolean zza(zzz zzzVar) {
        return this.zzc.zza(zzzVar.zzc());
    }

    final synchronized boolean zzb(zzz zzzVar) {
        return this.zzc.zza((Object) zzzVar.zzc());
    }
}
