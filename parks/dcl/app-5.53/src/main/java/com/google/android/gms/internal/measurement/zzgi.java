package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@17.4.3 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
final class zzgi extends zzgg {
    private static final Class<?> zza = Collections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    private zzgi() {
        super();
    }

    @Override // com.google.android.gms.internal.measurement.zzgg
    final <L> List<L> zza(Object obj, long j) {
        return zza(obj, j, 10);
    }

    @Override // com.google.android.gms.internal.measurement.zzgg
    final void zzb(Object obj, long j) {
        Object objUnmodifiableList;
        List list = (List) zzin.zzf(obj, j);
        if (list instanceof zzgh) {
            objUnmodifiableList = ((zzgh) list).zze();
        } else {
            if (zza.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof zzhi) && (list instanceof zzfx)) {
                zzfx zzfxVar = (zzfx) list;
                if (zzfxVar.zza()) {
                    zzfxVar.zzb();
                    return;
                }
                return;
            }
            objUnmodifiableList = Collections.unmodifiableList(list);
        }
        zzin.zza(obj, j, objUnmodifiableList);
    }

    private static <L> List<L> zza(Object obj, long j, int i) {
        List<L> arrayList;
        List<L> listZzc = zzc(obj, j);
        if (listZzc.isEmpty()) {
            if (listZzc instanceof zzgh) {
                arrayList = new zzge(i);
            } else if ((listZzc instanceof zzhi) && (listZzc instanceof zzfx)) {
                arrayList = ((zzfx) listZzc).zza(i);
            } else {
                arrayList = new ArrayList<>(i);
            }
            zzin.zza(obj, j, arrayList);
            return arrayList;
        }
        if (zza.isAssignableFrom(listZzc.getClass())) {
            ArrayList arrayList2 = new ArrayList(listZzc.size() + i);
            arrayList2.addAll(listZzc);
            zzin.zza(obj, j, arrayList2);
            return arrayList2;
        }
        if (listZzc instanceof zzii) {
            zzge zzgeVar = new zzge(listZzc.size() + i);
            zzgeVar.addAll((zzii) listZzc);
            zzin.zza(obj, j, zzgeVar);
            return zzgeVar;
        }
        if ((listZzc instanceof zzhi) && (listZzc instanceof zzfx)) {
            zzfx zzfxVar = (zzfx) listZzc;
            if (!zzfxVar.zza()) {
                zzfx zzfxVarZza = zzfxVar.zza(listZzc.size() + i);
                zzin.zza(obj, j, zzfxVarZza);
                return zzfxVarZza;
            }
        }
        return listZzc;
    }

    @Override // com.google.android.gms.internal.measurement.zzgg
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
        zzin.zza(obj, j, listZzc);
    }

    private static <E> List<E> zzc(Object obj, long j) {
        return (List) zzin.zzf(obj, j);
    }
}
