package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.3 */
/* JADX INFO: loaded from: classes5.dex */
final class zzhn implements Runnable {
    private final /* synthetic */ zzhb zza;
    private final /* synthetic */ zzhc zzb;

    zzhn(zzhc zzhcVar, zzhb zzhbVar) {
        this.zzb = zzhcVar;
        this.zza = zzhbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zza(this.zza);
    }
}
