package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
final class zzki extends zzko {
    private final /* synthetic */ zzkd zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private zzki(zzkd zzkdVar) {
        super(zzkdVar, null);
        this.zza = zzkdVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzko, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator<Map.Entry<K, V>> iterator() {
        return new zzkf(this.zza, null);
    }

    /* synthetic */ zzki(zzkd zzkdVar, zzkg zzkgVar) {
        this(zzkdVar);
    }
}
