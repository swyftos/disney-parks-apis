package com.google.android.gms.internal.measurement;

import java.util.Comparator;
import java.util.SortedSet;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
final class zzfw {
    public static boolean zza(Comparator<?> comparator, Iterable<?> iterable) {
        Object objComparator;
        zzdq.zza(comparator);
        zzdq.zza(iterable);
        if (iterable instanceof SortedSet) {
            objComparator = ((SortedSet) iterable).comparator();
            if (objComparator == null) {
                objComparator = zzfi.zza;
            }
        } else {
            if (!(iterable instanceof zzfx)) {
                return false;
            }
            objComparator = ((zzfx) iterable).comparator();
        }
        return comparator.equals(objComparator);
    }
}
