package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
final class zzkj extends zzag {
    private final /* synthetic */ zzkk zza;
    private final /* synthetic */ zzkg zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzkj(zzkg zzkgVar, zzgz zzgzVar, zzkk zzkkVar) {
        super(zzgzVar);
        this.zzb = zzkgVar;
        this.zza = zzkkVar;
    }

    @Override // com.google.android.gms.measurement.internal.zzag
    public final void zza() {
        this.zzb.zzf();
        this.zzb.zzr().zzx().zza("Starting upload from DelayedRunnable");
        this.zza.zzl();
    }
}
