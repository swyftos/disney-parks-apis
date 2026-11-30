package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
final class zziy extends zzit {
    private zziy() {
        super();
    }

    @Override // com.google.android.gms.internal.measurement.zzit
    final <L> List<L> zza(Object obj, long j) {
        zzik zzikVarZzc = zzc(obj, j);
        if (zzikVarZzc.zza()) {
            return zzikVarZzc;
        }
        int size = zzikVarZzc.size();
        zzik zzikVarZza = zzikVarZzc.zza(size == 0 ? 10 : size << 1);
        zzla.zza(obj, j, zzikVarZza);
        return zzikVarZza;
    }

    @Override // com.google.android.gms.internal.measurement.zzit
    final void zzb(Object obj, long j) {
        zzc(obj, j).zzb();
    }

    @Override // com.google.android.gms.internal.measurement.zzit
    final <E> void zza(Object obj, Object obj2, long j) {
        zzik zzikVarZzc = zzc(obj, j);
        zzik zzikVarZzc2 = zzc(obj2, j);
        int size = zzikVarZzc.size();
        int size2 = zzikVarZzc2.size();
        if (size > 0 && size2 > 0) {
            if (!zzikVarZzc.zza()) {
                zzikVarZzc = zzikVarZzc.zza(size2 + size);
            }
            zzikVarZzc.addAll(zzikVarZzc2);
        }
        if (size > 0) {
            zzikVarZzc2 = zzikVarZzc;
        }
        zzla.zza(obj, j, zzikVarZzc2);
    }

    private static <E> zzik<E> zzc(Object obj, long j) {
        return (zzik) zzla.zzf(obj, j);
    }
}
