package com.google.android.gms.measurement.internal;

import android.os.Bundle;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
final class zzim implements Runnable {
    private final /* synthetic */ Bundle zza;
    private final /* synthetic */ zzik zzb;
    private final /* synthetic */ zzik zzc;
    private final /* synthetic */ long zzd;
    private final /* synthetic */ zzin zze;

    zzim(zzin zzinVar, Bundle bundle, zzik zzikVar, zzik zzikVar2, long j) {
        this.zze = zzinVar;
        this.zza = bundle;
        this.zzb = zzikVar;
        this.zzc = zzikVar2;
        this.zzd = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zze.zza(this.zza, this.zzb, this.zzc, this.zzd);
    }
}
