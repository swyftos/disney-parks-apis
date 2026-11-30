package com.google.android.gms.internal.measurement;

/* JADX INFO: Add missing generic type declarations: [V] */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
final class zzeg<V> extends zzei<V> {
    private final /* synthetic */ zzef zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzeg(zzef zzefVar) {
        super(zzefVar, null);
        this.zza = zzefVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzei
    final V zza(int i) {
        return (V) this.zza.zzc[i];
    }
}
