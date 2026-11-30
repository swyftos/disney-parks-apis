package com.google.firebase.messaging;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: compiled from: com.google.firebase:firebase-messaging@@20.2.1 */
/* JADX INFO: loaded from: classes6.dex */
@Instrumented
final class zzac extends BroadcastReceiver {
    final /* synthetic */ zzad zza;
    private zzad zzb;

    public zzac(zzad zzadVar, zzad zzadVar2) {
        this.zza = zzadVar;
        this.zzb = zzadVar2;
    }

    @Override // android.content.BroadcastReceiver
    public final synchronized void onReceive(Context context, Intent intent) {
        try {
            zzad zzadVar = this.zzb;
            if (zzadVar == null) {
                return;
            }
            if (zzadVar.zzb()) {
                if (zzad.zzc()) {
                    LogInstrumentation.d("FirebaseMessaging", "Connectivity changed. Starting background sync.");
                }
                this.zzb.zzd.zza(this.zzb, 0L);
                context.unregisterReceiver(this);
                this.zzb = null;
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
