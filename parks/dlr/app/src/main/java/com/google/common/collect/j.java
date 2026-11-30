package com.google.common.collect;

import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
abstract class j<K, V> extends d<K, V> implements r2<K, V> {
    private static final long serialVersionUID = 7431625294878419160L;

    protected j(Map<K, Collection<V>> map) {
        super(map);
    }

    @Override // com.google.common.collect.d
    <E> Collection<E> G(Collection<E> collection) {
        return Collections.unmodifiableSet((Set) collection);
    }

    @Override // com.google.common.collect.d
    Collection<V> H(K k, Collection<V> collection) {
        return new d.m(k, (Set) collection);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.d
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public Set<V> C() {
        return Collections.EMPTY_SET;
    }

    @Override // com.google.common.collect.d, com.google.common.collect.g, com.google.common.collect.r1
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public Set<Map.Entry<K, V>> a() {
        return (Set) super.a();
    }

    @Override // com.google.common.collect.d, com.google.common.collect.r1
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public Set<V> get(K k) {
        return (Set) super.get(k);
    }

    @Override // com.google.common.collect.d, com.google.common.collect.r1
    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public Set<V> d(Object obj) {
        return (Set) super.d(obj);
    }

    @Override // com.google.common.collect.g, com.google.common.collect.r1
    public Map<K, Collection<V>> e() {
        return super.e();
    }

    @Override // com.google.common.collect.g
    public boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // com.google.common.collect.d, com.google.common.collect.g, com.google.common.collect.r1
    public boolean put(K k, V v) {
        return super.put(k, v);
    }
}
