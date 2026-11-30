package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
final class zzgf implements Runnable {
    private final /* synthetic */ zzhe zza;
    private final /* synthetic */ zzgd zzb;

    zzgf(zzgd zzgdVar, zzhe zzheVar) {
        this.zzb = zzgdVar;
        this.zza = zzheVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zza(this.zza);
        this.zzb.zza();
    }
}
