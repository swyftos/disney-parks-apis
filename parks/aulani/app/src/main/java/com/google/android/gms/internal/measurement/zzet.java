package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
final class zzet<E> extends zzdy<E> {
    private final zzeq<E> zza;

    zzet(zzeq<E> zzeqVar, int i) {
        super(zzeqVar.size(), i);
        this.zza = zzeqVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzdy
    protected final E zza(int i) {
        return this.zza.get(i);
    }
}
