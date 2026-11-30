package com.google.firebase.iid;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.google.android.gms.common.util.VisibleForTesting;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: compiled from: com.google.firebase:firebase-iid@@20.2.1 */
/* JADX INFO: loaded from: classes6.dex */
@VisibleForTesting
@Instrumented
final class zzba extends BroadcastReceiver {
    private zzbb zza;

    public zzba(zzbb zzbbVar) {
        this.zza = zzbbVar;
    }

    public final void zza() {
        if (FirebaseInstanceId.zzd()) {
            LogInstrumentation.d("FirebaseInstanceId", "Connectivity change received registered");
        }
        this.zza.zza().registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        zzbb zzbbVar = this.zza;
        if (zzbbVar != null && zzbbVar.zzb()) {
            if (FirebaseInstanceId.zzd()) {
                LogInstrumentation.d("FirebaseInstanceId", "Connectivity changed. Starting background sync.");
            }
            FirebaseInstanceId.zza(this.zza, 0L);
            this.zza.zza().unregisterReceiver(this);
            this.zza = null;
        }
    }
}
