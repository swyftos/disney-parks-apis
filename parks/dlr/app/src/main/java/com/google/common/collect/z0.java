package com.google.common.collect;

import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
final class z0<K, V> extends g1<K> {
    private final x0<K, V> c;

    private static class a<K> implements Serializable {
        private static final long serialVersionUID = 0;
        final x0<K, ?> a;

        a(x0<K, ?> x0Var) {
            this.a = x0Var;
        }

        Object readResolve() {
            return this.a.keySet();
        }
    }

    z0(x0<K, V> x0Var) {
        this.c = x0Var;
    }

    @Override // com.google.common.collect.s0, java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        return this.c.containsKey(obj);
    }

    @Override // com.google.common.collect.g1
    K get(int i) {
        return this.c.entrySet().a().get(i).getKey();
    }

    @Override // com.google.common.collect.s0
    boolean i() {
        return true;
    }

    @Override // com.google.common.collect.g1, com.google.common.collect.e1, com.google.common.collect.s0, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: j */
    public d3<K> iterator() {
        return this.c.n();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.c.size();
    }

    @Override // com.google.common.collect.g1, com.google.common.collect.e1, com.google.common.collect.s0
    Object writeReplace() {
        return new a(this.c);
    }
}
