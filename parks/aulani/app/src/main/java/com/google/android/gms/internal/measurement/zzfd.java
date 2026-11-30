package com.google.android.gms.internal.measurement;

import java.util.Comparator;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.SortedSet;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public abstract class zzfd<E> extends zzfc<E> implements zzfx<E>, NavigableSet<E> {
    final transient Comparator<? super E> zza;
    private transient zzfd<E> zzb;

    static <E> zzfs<E> zza(Comparator<? super E> comparator) {
        return zzfi.zza.equals(comparator) ? (zzfs<E>) zzfs.zzb : new zzfs<>(zzeq.zza(), comparator);
    }

    abstract zzfd<E> zza(E e, boolean z);

    abstract zzfd<E> zza(E e, boolean z, E e2, boolean z2);

    abstract zzfd<E> zzb(E e, boolean z);

    abstract zzfd<E> zzi();

    @Override // java.util.NavigableSet
    /* JADX INFO: renamed from: zzj, reason: merged with bridge method [inline-methods] */
    public abstract zzfz<E> descendingIterator();

    final int zza(Object obj, Object obj2) {
        return this.zza.compare(obj, obj2);
    }

    zzfd(Comparator<? super E> comparator) {
        this.zza = comparator;
    }

    @Override // com.google.android.gms.internal.measurement.zzfx, java.util.SortedSet
    public Comparator<? super E> comparator() {
        return this.zza;
    }

    @Override // java.util.NavigableSet
    public E lower(E e) {
        return (E) zzfe.zza((zzfz) ((zzfd) headSet(e, false)).descendingIterator(), null);
    }

    @Override // java.util.NavigableSet
    public E floor(E e) {
        return (E) zzfe.zza((zzfz) ((zzfd) headSet(e, true)).descendingIterator(), null);
    }

    @Override // java.util.NavigableSet
    public E ceiling(E e) {
        return (E) zzff.zza((zzfd) tailSet(e, true), null);
    }

    @Override // java.util.NavigableSet
    public E higher(E e) {
        return (E) zzff.zza((zzfd) tailSet(e, false), null);
    }

    @Override // java.util.SortedSet
    public E first() {
        return ((zzfz) iterator()).next();
    }

    @Override // java.util.SortedSet
    public E last() {
        return ((zzfz) descendingIterator()).next();
    }

    @Override // java.util.NavigableSet
    @Deprecated
    public final E pollFirst() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableSet
    @Deprecated
    public final E pollLast() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.internal.measurement.zzey, com.google.android.gms.internal.measurement.zzer, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public /* synthetic */ Iterator iterator() {
        return iterator();
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public /* synthetic */ SortedSet tailSet(Object obj) {
        return (zzfd) tailSet(obj, true);
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public /* synthetic */ SortedSet headSet(Object obj) {
        return (zzfd) headSet(obj, false);
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public /* synthetic */ SortedSet subSet(Object obj, Object obj2) {
        return (zzfd) subSet(obj, true, obj2, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.NavigableSet
    public /* synthetic */ NavigableSet tailSet(Object obj, boolean z) {
        return zzb(zzdq.zza(obj), z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.NavigableSet
    public /* synthetic */ NavigableSet headSet(Object obj, boolean z) {
        return zza(zzdq.zza(obj), z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.NavigableSet
    public /* synthetic */ NavigableSet subSet(Object obj, boolean z, Object obj2, boolean z2) {
        zzdq.zza(obj);
        zzdq.zza(obj2);
        if (this.zza.compare(obj, obj2) > 0) {
            throw new IllegalArgumentException();
        }
        return zza(obj, z, obj2, z2);
    }

    @Override // java.util.NavigableSet
    public /* synthetic */ NavigableSet descendingSet() {
        zzfd<E> zzfdVar = this.zzb;
        if (zzfdVar != null) {
            return zzfdVar;
        }
        zzfd<E> zzfdVarZzi = zzi();
        this.zzb = zzfdVarZzi;
        zzfdVarZzi.zzb = this;
        return zzfdVarZzi;
    }
}
