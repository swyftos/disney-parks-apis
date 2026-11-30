package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
final class zzio implements Runnable {
    private final /* synthetic */ zzin zza;

    zzio(zzin zzinVar) {
        this.zza = zzinVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzin zzinVar = this.zza;
        zzinVar.zza = zzinVar.zzh;
    }
}
