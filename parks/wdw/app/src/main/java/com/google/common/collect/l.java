package com.google.common.collect;

import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.NavigableSet;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes34.dex */
abstract class l<K, V> extends j<K, V> implements a3<K, V> {
    private static final long serialVersionUID = 430848587173315748L;

    protected l(Map<K, Collection<V>> map) {
        super(map);
    }

    @Override // com.google.common.collect.j, com.google.common.collect.d
    Collection<V> G(K k, Collection<V> collection) {
        return collection instanceof NavigableSet ? new d.m(k, (NavigableSet) collection, null) : new d.o(k, (SortedSet) collection, null);
    }

    abstract SortedSet<V> N();

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.j
    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
    public SortedSet<V> B() {
        return (SortedSet<V>) F(N());
    }

    @Override // com.google.common.collect.j, com.google.common.collect.d, com.google.common.collect.u1
    /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
    public SortedSet<V> d(Object obj) {
        return (SortedSet) super.d(obj);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.j, com.google.common.collect.d
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public <E> SortedSet<E> F(Collection<E> collection) {
        return collection instanceof NavigableSet ? w2.s((NavigableSet) collection) : Collections.unmodifiableSortedSet((SortedSet) collection);
    }

    @Override // com.google.common.collect.j, com.google.common.collect.g, com.google.common.collect.u1
    public Map<K, Collection<V>> e() {
        return super.e();
    }

    @Override // com.google.common.collect.j, com.google.common.collect.d, com.google.common.collect.u1
    public SortedSet<V> get(K k) {
        return (SortedSet) super.get(k);
    }

    @Override // com.google.common.collect.d, com.google.common.collect.g, com.google.common.collect.u1
    public Collection<V> values() {
        return super.values();
    }
}
