package com.google.android.gms.internal.measurement;

import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
final class zzfs<E> extends zzfd<E> {
    static final zzfs<Comparable> zzb = new zzfs<>(zzeq.zza(), zzfi.zza);
    private final transient zzeq<E> zzc;

    zzfs(zzeq<E> zzeqVar, Comparator<? super E> comparator) {
        super(comparator);
        this.zzc = zzeqVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzer
    final Object[] zze() {
        return this.zzc.zze();
    }

    @Override // com.google.android.gms.internal.measurement.zzer
    final int zzf() {
        return this.zzc.zzf();
    }

    @Override // com.google.android.gms.internal.measurement.zzer
    final int zzg() {
        return this.zzc.zzg();
    }

    @Override // com.google.android.gms.internal.measurement.zzer
    /* JADX INFO: renamed from: zzb */
    public final zzfz<E> iterator() {
        return (zzfz) this.zzc.iterator();
    }

    @Override // com.google.android.gms.internal.measurement.zzfd
    /* JADX INFO: renamed from: zzj */
    public final zzfz<E> descendingIterator() {
        return (zzfz) this.zzc.zzd().iterator();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.zzc.size();
    }

    @Override // com.google.android.gms.internal.measurement.zzer, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(@NullableDecl Object obj) {
        if (obj != null) {
            try {
                if (Collections.binarySearch(this.zzc, obj, this.zza) >= 0) {
                    return true;
                }
            } catch (ClassCastException unused) {
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean containsAll(Collection<?> collection) {
        if (collection instanceof zzfj) {
            collection = ((zzfj) collection).zza();
        }
        if (!zzfw.zza(comparator(), collection) || collection.size() <= 1) {
            return super.containsAll(collection);
        }
        zzfz zzfzVar = (zzfz) iterator();
        Iterator<?> it = collection.iterator();
        if (!zzfzVar.hasNext()) {
            return false;
        }
        Object next = it.next();
        E next2 = zzfzVar.next();
        while (true) {
            try {
                int iZza = zza(next2, next);
                if (iZza < 0) {
                    if (!zzfzVar.hasNext()) {
                        return false;
                    }
                    next2 = zzfzVar.next();
                } else if (iZza == 0) {
                    if (!it.hasNext()) {
                        return true;
                    }
                    next = it.next();
                } else if (iZza > 0) {
                    return false;
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzer
    final boolean zzh() {
        return this.zzc.zzh();
    }

    @Override // com.google.android.gms.internal.measurement.zzer
    final int zzb(Object[] objArr, int i) {
        return this.zzc.zzb(objArr, i);
    }

    @Override // com.google.android.gms.internal.measurement.zzey, java.util.Collection, java.util.Set
    public final boolean equals(@NullableDecl Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set = (Set) obj;
        if (size() != set.size()) {
            return false;
        }
        if (isEmpty()) {
            return true;
        }
        if (zzfw.zza(this.zza, set)) {
            Iterator<E> it = set.iterator();
            try {
                zzfz zzfzVar = (zzfz) iterator();
                while (zzfzVar.hasNext()) {
                    E next = zzfzVar.next();
                    E next2 = it.next();
                    if (next2 == null || zza(next, next2) != 0) {
                        return false;
                    }
                }
                return true;
            } catch (ClassCastException | NoSuchElementException unused) {
                return false;
            }
        }
        return containsAll(set);
    }

    @Override // com.google.android.gms.internal.measurement.zzfd, java.util.SortedSet
    public final E first() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        return this.zzc.get(0);
    }

    @Override // com.google.android.gms.internal.measurement.zzfd, java.util.SortedSet
    public final E last() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        return this.zzc.get(size() - 1);
    }

    @Override // com.google.android.gms.internal.measurement.zzfd, java.util.NavigableSet
    public final E lower(E e) {
        int iZzc = zzc(e, false) - 1;
        if (iZzc == -1) {
            return null;
        }
        return this.zzc.get(iZzc);
    }

    @Override // com.google.android.gms.internal.measurement.zzfd, java.util.NavigableSet
    public final E floor(E e) {
        int iZzc = zzc(e, true) - 1;
        if (iZzc == -1) {
            return null;
        }
        return this.zzc.get(iZzc);
    }

    @Override // com.google.android.gms.internal.measurement.zzfd, java.util.NavigableSet
    public final E ceiling(E e) {
        int iZzd = zzd(e, true);
        if (iZzd == size()) {
            return null;
        }
        return this.zzc.get(iZzd);
    }

    @Override // com.google.android.gms.internal.measurement.zzfd, java.util.NavigableSet
    public final E higher(E e) {
        int iZzd = zzd(e, false);
        if (iZzd == size()) {
            return null;
        }
        return this.zzc.get(iZzd);
    }

    @Override // com.google.android.gms.internal.measurement.zzfd
    final zzfd<E> zza(E e, boolean z) {
        return zza(0, zzc(e, z));
    }

    private final int zzc(E e, boolean z) {
        int iBinarySearch = Collections.binarySearch(this.zzc, zzdq.zza(e), comparator());
        if (iBinarySearch >= 0) {
            return z ? iBinarySearch + 1 : iBinarySearch;
        }
        return ~iBinarySearch;
    }

    @Override // com.google.android.gms.internal.measurement.zzfd
    final zzfd<E> zza(E e, boolean z, E e2, boolean z2) {
        return zzb(e, z).zza(e2, z2);
    }

    @Override // com.google.android.gms.internal.measurement.zzfd
    final zzfd<E> zzb(E e, boolean z) {
        return zza(zzd(e, z), size());
    }

    private final int zzd(E e, boolean z) {
        int iBinarySearch = Collections.binarySearch(this.zzc, zzdq.zza(e), comparator());
        if (iBinarySearch >= 0) {
            return z ? iBinarySearch : iBinarySearch + 1;
        }
        return ~iBinarySearch;
    }

    private final zzfs<E> zza(int i, int i2) {
        if (i == 0 && i2 == size()) {
            return this;
        }
        if (i < i2) {
            return new zzfs<>((zzeq) this.zzc.subList(i, i2), this.zza);
        }
        return zza(this.zza);
    }

    @Override // com.google.android.gms.internal.measurement.zzey, com.google.android.gms.internal.measurement.zzer
    public final zzeq<E> zzc() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.measurement.zzfd
    final zzfd<E> zzi() {
        Comparator comparatorReverseOrder = Collections.reverseOrder(this.zza);
        if (isEmpty()) {
            return zza(comparatorReverseOrder);
        }
        return new zzfs(this.zzc.zzd(), comparatorReverseOrder);
    }

    @Override // com.google.android.gms.internal.measurement.zzfd, java.util.NavigableSet
    public final /* synthetic */ Iterator descendingIterator() {
        return descendingIterator();
    }

    @Override // com.google.android.gms.internal.measurement.zzfd, com.google.android.gms.internal.measurement.zzey, com.google.android.gms.internal.measurement.zzer, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final /* synthetic */ Iterator iterator() {
        return iterator();
    }
}
