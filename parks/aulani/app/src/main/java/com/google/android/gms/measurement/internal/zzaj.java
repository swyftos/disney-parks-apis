package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
final class zzaj implements Runnable {
    private final /* synthetic */ zzgz zza;
    private final /* synthetic */ zzag zzb;

    zzaj(zzag zzagVar, zzgz zzgzVar) {
        this.zzb = zzagVar;
        this.zza = zzgzVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzu();
        if (zzx.zza()) {
            this.zza.zzq().zza(this);
            return;
        }
        boolean zZzb = this.zzb.zzb();
        zzag.zza(this.zzb, 0L);
        if (zZzb) {
            this.zzb.zza();
        }
    }
}
