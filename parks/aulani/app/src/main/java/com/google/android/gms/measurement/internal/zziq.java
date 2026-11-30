package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
final class zziq implements Runnable {
    private final /* synthetic */ zzik zza;
    private final /* synthetic */ long zzb;
    private final /* synthetic */ zzin zzc;

    zziq(zzin zzinVar, zzik zzikVar, long j) {
        this.zzc = zzinVar;
        this.zza = zzikVar;
        this.zzb = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzc.zza(this.zza, false, this.zzb);
        this.zzc.zza = null;
        this.zzc.zzh().zza((zzik) null);
    }
}
