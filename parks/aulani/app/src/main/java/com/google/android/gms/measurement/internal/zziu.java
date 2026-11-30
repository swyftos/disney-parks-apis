package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
final class zziu implements Runnable {
    private final /* synthetic */ boolean zza;
    private final /* synthetic */ zzkr zzb;
    private final /* synthetic */ zzn zzc;
    private final /* synthetic */ zzis zzd;

    zziu(zzis zzisVar, boolean z, zzkr zzkrVar, zzn zznVar) {
        this.zzd = zzisVar;
        this.zza = z;
        this.zzb = zzkrVar;
        this.zzc = zznVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzer zzerVar = this.zzd.zzb;
        if (zzerVar == null) {
            this.zzd.zzr().zzf().zza("Discarding data. Failed to set user property");
        } else {
            this.zzd.zza(zzerVar, this.zza ? null : this.zzb, this.zzc);
            this.zzd.zzak();
        }
    }
}
