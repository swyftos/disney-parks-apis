package com.google.android.gms.measurement.internal;

import android.content.ComponentName;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.3 */
/* JADX INFO: loaded from: classes5.dex */
final class zzjk implements Runnable {
    private final /* synthetic */ ComponentName zza;
    private final /* synthetic */ zzji zzb;

    zzjk(zzji zzjiVar, ComponentName componentName) {
        this.zzb = zzjiVar;
        this.zza = componentName;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zza.zza(this.zza);
    }
}
