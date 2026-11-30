package com.google.android.gms.internal.vision;

import com.couchbase.lite.Defaults;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.SortedSet;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class zzel<K, V> extends zzek<K, V> {
    /* JADX WARN: Code duplicated, block: B:16:0x004c  */
    /* JADX WARN: Code duplicated, block: B:18:0x0053 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x0055  */
    /* JADX WARN: Code duplicated, block: B:21:0x0062  */
    /* JADX WARN: Code duplicated, block: B:25:0x0082  */
    /* JADX WARN: Code duplicated, block: B:27:0x0088 A[LOOP:3: B:22:0x0070->B:27:0x0088, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:32:0x009d  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a5 A[LOOP:1: B:17:0x0051->B:34:0x00a5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:37:0x00af  */
    /* JADX WARN: Code duplicated, block: B:67:0x00a7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x00c5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x00bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x0095 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x008b A[EDGE_INSN: B:73:0x008b->B:28:0x008b BREAK  A[LOOP:3: B:22:0x0070->B:27:0x0088], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x0078 A[SYNTHETIC] */
    public final zzem<K, V> zza() {
        Object[] array;
        int length;
        boolean z;
        zzeb zzexVar;
        int iZza;
        Object[] objArr;
        int i;
        int i2;
        int i3;
        int i4;
        int length2;
        Object objZza;
        int iHashCode;
        int iZza2;
        int i5;
        Object obj;
        Set<Map.Entry<K, Collection<V>>> setEntrySet = this.zza.entrySet();
        if (setEntrySet.isEmpty()) {
            return zzdz.zza;
        }
        zzei zzeiVar = new zzei(setEntrySet.size());
        int size = 0;
        for (Map.Entry<K, Collection<V>> entry : setEntrySet) {
            K key = entry.getKey();
            Collection<V> value = entry.getValue();
            if (!(value instanceof zzej) || (value instanceof SortedSet)) {
                array = value.toArray();
                length = array.length;
                while (true) {
                    if (length != 0) {
                        z = false;
                        zzexVar = zzev.zza;
                        break;
                    }
                    if (length != 1) {
                        z = false;
                        zzexVar = new zzex(array[0]);
                        break;
                    }
                    iZza = zzej.zza(length);
                    objArr = new Object[iZza];
                    i = iZza - 1;
                    i3 = 0;
                    i4 = 0;
                    while (i2 < length) {
                        objZza = zzeq.zza(array[i2], i2);
                        iHashCode = objZza.hashCode();
                        iZza2 = zzec.zza(iHashCode);
                        while (true) {
                            i5 = iZza2 & i;
                            obj = objArr[i5];
                            if (obj == null) {
                                array[i4] = objZza;
                                objArr[i5] = objZza;
                                i3 += iHashCode;
                                i4++;
                                break;
                            }
                            if (!obj.equals(objZza)) {
                                break;
                            }
                            iZza2++;
                        }
                    }
                    z = false;
                    Arrays.fill(array, i4, length, (Object) null);
                    if (i4 == 1) {
                        zzexVar = new zzex(array[0], i3);
                        break;
                    }
                    if (zzej.zza(i4) < iZza / 2) {
                        length2 = array.length;
                        if (i4 < (length2 >> 1) + (length2 >> 2)) {
                            array = Arrays.copyOf(array, i4);
                        }
                        zzexVar = new zzev(array, i3, objArr, i, i4);
                        break;
                    }
                    length = i4;
                }
            } else {
                zzexVar = (zzej) value;
                if (zzexVar.zzf()) {
                    array = value.toArray();
                    length = array.length;
                    while (true) {
                        if (length != 0) {
                            z = false;
                            zzexVar = zzev.zza;
                            break;
                        }
                        if (length != 1) {
                            z = false;
                            zzexVar = new zzex(array[0]);
                            break;
                        }
                        iZza = zzej.zza(length);
                        objArr = new Object[iZza];
                        i = iZza - 1;
                        i3 = 0;
                        i4 = 0;
                        for (i2 = 0; i2 < length; i2++) {
                            objZza = zzeq.zza(array[i2], i2);
                            iHashCode = objZza.hashCode();
                            iZza2 = zzec.zza(iHashCode);
                            while (true) {
                                i5 = iZza2 & i;
                                obj = objArr[i5];
                                if (obj == null) {
                                    array[i4] = objZza;
                                    objArr[i5] = objZza;
                                    i3 += iHashCode;
                                    i4++;
                                    break;
                                    break;
                                }
                                if (!obj.equals(objZza)) {
                                    break;
                                    break;
                                }
                                iZza2++;
                            }
                        }
                        z = false;
                        Arrays.fill(array, i4, length, (Object) null);
                        if (i4 == 1) {
                            zzexVar = new zzex(array[0], i3);
                            break;
                        }
                        if (zzej.zza(i4) < iZza / 2) {
                            length2 = array.length;
                            if (i4 < (length2 >> 1) + (length2 >> 2)) {
                                array = Arrays.copyOf(array, i4);
                            }
                            zzexVar = new zzev(array, i3, objArr, i, i4);
                            break;
                        }
                        length = i4;
                    }
                } else {
                    z = false;
                }
            }
            if (!zzexVar.isEmpty()) {
                int i6 = (zzeiVar.zzb + 1) << 1;
                Object[] objArr2 = zzeiVar.zza;
                if (i6 > objArr2.length) {
                    int length3 = objArr2.length;
                    if (i6 < 0) {
                        throw new AssertionError("cannot store more than MAX_VALUE elements");
                    }
                    int iHighestOneBit = length3 + (length3 >> 1) + 1;
                    if (iHighestOneBit < i6) {
                        iHighestOneBit = Integer.highestOneBit(i6 - 1) << 1;
                    }
                    if (iHighestOneBit < 0) {
                        iHighestOneBit = Defaults.Replicator.MAX_ATTEMPTS_CONTINUOUS;
                    }
                    zzeiVar.zza = Arrays.copyOf(objArr2, iHighestOneBit);
                    zzeiVar.zzc = z;
                }
                zzdq.zza(key, zzexVar);
                Object[] objArr3 = zzeiVar.zza;
                int i7 = zzeiVar.zzb;
                objArr3[i7 * 2] = key;
                objArr3[(i7 * 2) + 1] = zzexVar;
                zzeiVar.zzb = i7 + 1;
                size += zzexVar.size();
            }
        }
        zzeiVar.zzc = true;
        return new zzem<>(zzes.zza(zzeiVar.zzb, zzeiVar.zza), size, null);
    }
}
