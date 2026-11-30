package com.google.common.collect;

import java.io.Serializable;

/* JADX INFO: loaded from: classes34.dex */
final class c1<K, V> extends j1<K> {
    private final a1<K, V> c;

    private static class a<K> implements Serializable {
        private static final long serialVersionUID = 0;
        final a1<K, ?> a;

        a(a1<K, ?> a1Var) {
            this.a = a1Var;
        }

        Object readResolve() {
            return this.a.keySet();
        }
    }

    c1(a1<K, V> a1Var) {
        this.c = a1Var;
    }

    @Override // com.google.common.collect.v0, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return this.c.containsKey(obj);
    }

    @Override // com.google.common.collect.j1
    K get(int i) {
        return this.c.entrySet().a().get(i).getKey();
    }

    @Override // com.google.common.collect.v0
    boolean i() {
        return true;
    }

    @Override // com.google.common.collect.j1, com.google.common.collect.h1, com.google.common.collect.v0, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: j */
    public i3<K> iterator() {
        return this.c.n();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.c.size();
    }

    @Override // com.google.common.collect.j1, com.google.common.collect.h1, com.google.common.collect.v0
    Object writeReplace() {
        return new a(this.c);
    }
}
