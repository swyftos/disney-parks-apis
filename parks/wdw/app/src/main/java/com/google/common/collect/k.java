package com.google.common.collect;

import java.util.Collection;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes34.dex */
abstract class k<K, V> extends l<K, V> {
    k(SortedMap<K, Collection<V>> sortedMap) {
        super(sortedMap);
    }

    public SortedMap<K, Collection<V>> R() {
        return (SortedMap) super.e();
    }

    public SortedSet<K> S() {
        return (SortedSet) super.keySet();
    }

    @Override // com.google.common.collect.d, com.google.common.collect.g
    Set<K> j() {
        return A();
    }
}
