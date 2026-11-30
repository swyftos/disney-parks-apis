package com.google.android.gms.internal.measurement;

/* JADX INFO: Add missing generic type declarations: [K] */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
final class zzee<K> extends zzei<K> {
    private final /* synthetic */ zzef zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzee(zzef zzefVar) {
        super(zzefVar, null);
        this.zza = zzefVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzei
    final K zza(int i) {
        return (K) this.zza.zzb[i];
    }
}
