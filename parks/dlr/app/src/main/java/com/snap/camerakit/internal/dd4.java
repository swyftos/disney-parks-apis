package com.snap.camerakit.internal;

import java.util.Iterator;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class dd4 extends c95 implements NavigableSet {
    public final /* synthetic */ u d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dd4(u uVar, NavigableMap navigableMap) {
        super(uVar, navigableMap);
        this.d = uVar;
    }

    @Override // com.snap.camerakit.internal.c95
    public final SortedMap a() {
        return (NavigableMap) this.a;
    }

    @Override // java.util.NavigableSet
    public final Object ceiling(Object obj) {
        return ((NavigableMap) this.a).ceilingKey(obj);
    }

    @Override // java.util.NavigableSet
    public final Iterator descendingIterator() {
        return ((wr3) descendingSet()).iterator();
    }

    @Override // java.util.NavigableSet
    public final NavigableSet descendingSet() {
        return new dd4(this.d, ((NavigableMap) this.a).descendingMap());
    }

    @Override // java.util.NavigableSet
    public final Object floor(Object obj) {
        return ((NavigableMap) this.a).floorKey(obj);
    }

    @Override // com.snap.camerakit.internal.c95, java.util.SortedSet
    public final SortedSet headSet(Object obj) {
        return headSet(obj, false);
    }

    @Override // java.util.NavigableSet
    public final Object higher(Object obj) {
        return ((NavigableMap) this.a).higherKey(obj);
    }

    @Override // java.util.NavigableSet
    public final Object lower(Object obj) {
        return ((NavigableMap) this.a).lowerKey(obj);
    }

    @Override // java.util.NavigableSet
    public final Object pollFirst() {
        ei3 ei3Var = (ei3) iterator();
        if (!ei3Var.hasNext()) {
            return null;
        }
        Object next = ei3Var.next();
        ei3Var.remove();
        return next;
    }

    @Override // java.util.NavigableSet
    public final Object pollLast() {
        ei3 ei3Var = (ei3) ((wr3) descendingSet()).iterator();
        if (!ei3Var.hasNext()) {
            return null;
        }
        Object next = ei3Var.next();
        ei3Var.remove();
        return next;
    }

    @Override // com.snap.camerakit.internal.c95, java.util.SortedSet
    public final SortedSet subSet(Object obj, Object obj2) {
        return subSet(obj, true, obj2, false);
    }

    @Override // com.snap.camerakit.internal.c95, java.util.SortedSet
    public final SortedSet tailSet(Object obj) {
        return tailSet(obj, true);
    }

    @Override // java.util.NavigableSet
    public final NavigableSet headSet(Object obj, boolean z) {
        return new dd4(this.d, ((NavigableMap) this.a).headMap(obj, z));
    }

    @Override // java.util.NavigableSet
    public final NavigableSet subSet(Object obj, boolean z, Object obj2, boolean z2) {
        return new dd4(this.d, ((NavigableMap) this.a).subMap(obj, z, obj2, z2));
    }

    @Override // java.util.NavigableSet
    public final NavigableSet tailSet(Object obj, boolean z) {
        return new dd4(this.d, ((NavigableMap) this.a).tailMap(obj, z));
    }
}
