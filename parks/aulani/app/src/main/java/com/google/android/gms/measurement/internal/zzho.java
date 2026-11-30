package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
final class zzho implements Runnable {
    private final /* synthetic */ zzhc zza;
    private final /* synthetic */ zzhh zzb;

    zzho(zzhh zzhhVar, zzhc zzhcVar) {
        this.zzb = zzhhVar;
        this.zza = zzhcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zza(this.zza);
    }
}
