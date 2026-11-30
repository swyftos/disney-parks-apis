package com.google.android.gms.measurement.internal;

import android.os.Bundle;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
final class zzip implements Runnable {
    private final /* synthetic */ zzik zza;
    private final /* synthetic */ zzik zzb;
    private final /* synthetic */ long zzc;
    private final /* synthetic */ boolean zzd;
    private final /* synthetic */ zzin zze;

    zzip(zzin zzinVar, zzik zzikVar, zzik zzikVar2, long j, boolean z) {
        this.zze = zzinVar;
        this.zza = zzikVar;
        this.zzb = zzikVar2;
        this.zzc = j;
        this.zzd = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zze.zza(this.zza, this.zzb, this.zzc, this.zzd, (Bundle) null);
    }
}
