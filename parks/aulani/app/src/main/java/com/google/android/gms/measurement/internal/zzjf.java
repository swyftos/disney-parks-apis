package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
final class zzjf extends zzag {
    private final /* synthetic */ zzis zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzjf(zzis zzisVar, zzgz zzgzVar) {
        super(zzgzVar);
        this.zza = zzisVar;
    }

    @Override // com.google.android.gms.measurement.internal.zzag
    public final void zza() {
        this.zza.zzr().zzi().zza("Tasks have been queued for a long time");
    }
}
