package com.google.common.collect;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
abstract class c<K, V> extends d<K, V> implements m1<K, V> {
    private static final long serialVersionUID = 6588350623831699109L;

    protected c(Map<K, Collection<V>> map) {
        super(map);
    }

    @Override // com.google.common.collect.d
    <E> Collection<E> G(Collection<E> collection) {
        return Collections.unmodifiableList((List) collection);
    }

    @Override // com.google.common.collect.d
    Collection<V> H(K k, Collection<V> collection) {
        return I(k, (List) collection, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.d
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public List<V> C() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.google.common.collect.d, com.google.common.collect.r1
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public List<V> d(Object obj) {
        return (List) super.d(obj);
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

    @Override // com.google.common.collect.d, com.google.common.collect.r1
    public List<V> get(K k) {
        return (List) super.get((Object) k);
    }
}
