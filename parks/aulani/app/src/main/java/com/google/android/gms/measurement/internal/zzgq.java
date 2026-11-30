package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
final class zzgq implements Runnable {
    private final /* synthetic */ zzkr zza;
    private final /* synthetic */ zzn zzb;
    private final /* synthetic */ zzge zzc;

    zzgq(zzge zzgeVar, zzkr zzkrVar, zzn zznVar) {
        this.zzc = zzgeVar;
        this.zza = zzkrVar;
        this.zzb = zznVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzc.zza.zzo();
        if (this.zza.zza() == null) {
            this.zzc.zza.zzb(this.zza, this.zzb);
        } else {
            this.zzc.zza.zza(this.zza, this.zzb);
        }
    }
}
