package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
final class zziv extends zzit {
    private static final Class<?> zza = Collections.unmodifiableList(Collections.emptyList()).getClass();

    private zziv() {
        super();
    }

    @Override // com.google.android.gms.internal.measurement.zzit
    final <L> List<L> zza(Object obj, long j) {
        return zza(obj, j, 10);
    }

    @Override // com.google.android.gms.internal.measurement.zzit
    final void zzb(Object obj, long j) {
        Object objUnmodifiableList;
        List list = (List) zzla.zzf(obj, j);
        if (list instanceof zziu) {
            objUnmodifiableList = ((zziu) list).zze();
        } else {
            if (zza.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof zzjv) && (list instanceof zzik)) {
                zzik zzikVar = (zzik) list;
                if (zzikVar.zza()) {
                    zzikVar.zzb();
                    return;
                }
                return;
            }
            objUnmodifiableList = Collections.unmodifiableList(list);
        }
        zzla.zza(obj, j, objUnmodifiableList);
    }

    private static <L> List<L> zza(Object obj, long j, int i) {
        List<L> arrayList;
        List<L> listZzc = zzc(obj, j);
        if (listZzc.isEmpty()) {
            if (listZzc instanceof zziu) {
                arrayList = new zzir(i);
            } else if ((listZzc instanceof zzjv) && (listZzc instanceof zzik)) {
                arrayList = ((zzik) listZzc).zza(i);
            } else {
                arrayList = new ArrayList<>(i);
            }
            zzla.zza(obj, j, arrayList);
            return arrayList;
        }
        if (zza.isAssignableFrom(listZzc.getClass())) {
            ArrayList arrayList2 = new ArrayList(listZzc.size() + i);
            arrayList2.addAll(listZzc);
            zzla.zza(obj, j, arrayList2);
            return arrayList2;
        }
        if (listZzc instanceof zzkv) {
            zzir zzirVar = new zzir(listZzc.size() + i);
            zzirVar.addAll((zzkv) listZzc);
            zzla.zza(obj, j, zzirVar);
            return zzirVar;
        }
        if ((listZzc instanceof zzjv) && (listZzc instanceof zzik)) {
            zzik zzikVar = (zzik) listZzc;
            if (!zzikVar.zza()) {
                zzik zzikVarZza = zzikVar.zza(listZzc.size() + i);
                zzla.zza(obj, j, zzikVarZza);
                return zzikVarZza;
            }
        }
        return listZzc;
    }

    @Override // com.google.android.gms.internal.measurement.zzit
    final <E> void zza(Object obj, Object obj2, long j) {
        List listZzc = zzc(obj2, j);
        List listZza = zza(obj, j, listZzc.size());
        int size = listZza.size();
        int size2 = listZzc.size();
        if (size > 0 && size2 > 0) {
            listZza.addAll(listZzc);
        }
        if (size > 0) {
            listZzc = listZza;
        }
        zzla.zza(obj, j, listZzc);
    }

    private static <E> List<E> zzc(Object obj, long j) {
        return (List) zzla.zzf(obj, j);
    }
}
