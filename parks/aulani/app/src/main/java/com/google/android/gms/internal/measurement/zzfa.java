package com.google.android.gms.internal.measurement;

import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class zzfa<K, V> extends zzez<K, V> {
    public final zzfb<K, V> zza() {
        Set<Map.Entry<K, Collection<V>>> setEntrySet = this.zza.entrySet();
        if (setEntrySet.isEmpty()) {
            return zzep.zza;
        }
        zzex zzexVar = new zzex(setEntrySet.size());
        int size = 0;
        for (Map.Entry<K, Collection<V>> entry : setEntrySet) {
            K key = entry.getKey();
            zzey zzeyVarZza = zzey.zza(entry.getValue());
            if (!zzeyVarZza.isEmpty()) {
                int i = (zzexVar.zzb + 1) << 1;
                if (i > zzexVar.zza.length) {
                    Object[] objArr = zzexVar.zza;
                    int length = zzexVar.zza.length;
                    if (i < 0) {
                        throw new AssertionError("cannot store more than MAX_VALUE elements");
                    }
                    int iHighestOneBit = length + (length >> 1) + 1;
                    if (iHighestOneBit < i) {
                        iHighestOneBit = Integer.highestOneBit(i - 1) << 1;
                    }
                    if (iHighestOneBit < 0) {
                        iHighestOneBit = Integer.MAX_VALUE;
                    }
                    zzexVar.zza = Arrays.copyOf(objArr, iHighestOneBit);
                    zzexVar.zzc = false;
                }
                zzec.zza(key, zzeyVarZza);
                zzexVar.zza[zzexVar.zzb * 2] = key;
                zzexVar.zza[(zzexVar.zzb * 2) + 1] = zzeyVarZza;
                zzexVar.zzb++;
                size += zzeyVarZza.size();
            }
        }
        zzexVar.zzc = true;
        return new zzfb<>(zzfm.zza(zzexVar.zzb, zzexVar.zza), size, null);
    }
}
