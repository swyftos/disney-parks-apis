package com.google.android.gms.internal.measurement;

import java.util.Map;

/* JADX INFO: Add missing generic type declarations: [V, K] */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
final class zzeh<K, V> extends zzei<Map.Entry<K, V>> {
    private final /* synthetic */ zzef zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzeh(zzef zzefVar) {
        super(zzefVar, null);
        this.zza = zzefVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzei
    final /* synthetic */ Object zza(int i) {
        return new zzek(this.zza, i);
    }
}
