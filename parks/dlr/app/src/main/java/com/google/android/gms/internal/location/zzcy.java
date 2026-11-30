package com.google.android.gms.internal.location;

import com.google.android.gms.common.api.internal.ListenerHolder;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
final class zzcy implements ListenerHolder.Notifier {
    final /* synthetic */ zzcz zza;

    zzcy(zzcz zzczVar) {
        this.zza = zzczVar;
    }

    public final /* bridge */ /* synthetic */ void notifyListener(Object obj) {
        this.zza.zza.zzb();
    }

    public final void onNotifyListenerFailed() {
    }
}
