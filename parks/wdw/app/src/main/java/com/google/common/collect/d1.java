package com.google.common.collect;

import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: classes34.dex */
final class d1<K, V> extends v0<V> {
    private final a1<K, V> b;

    class a extends i3<V> {
        final i3<Map.Entry<K, V>> a;

        a() {
            this.a = d1.this.b.entrySet().iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a.hasNext();
        }

        @Override // java.util.Iterator
        public V next() {
            return this.a.next().getValue();
        }
    }

    class b extends y0<V> {
        final /* synthetic */ y0 c;
        final /* synthetic */ d1 d;

        b(d1 d1Var, y0 y0Var) {
            this.c = y0Var;
            this.d = d1Var;
        }

        @Override // java.util.List
        public V get(int i) {
            return (V) ((Map.Entry) this.c.get(i)).getValue();
        }

        @Override // com.google.common.collect.v0
        boolean i() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.c.size();
        }

        @Override // com.google.common.collect.y0, com.google.common.collect.v0
        Object writeReplace() {
            return super.writeReplace();
        }
    }

    private static class c<V> implements Serializable {
        private static final long serialVersionUID = 0;
        final a1<?, V> a;

        c(a1<?, V> a1Var) {
            this.a = a1Var;
        }

        Object readResolve() {
            return this.a.values();
        }
    }

    d1(a1<K, V> a1Var) {
        this.b = a1Var;
    }

    @Override // com.google.common.collect.v0
    public y0<V> a() {
        return new b(this, this.b.entrySet().a());
    }

    @Override // com.google.common.collect.v0, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return obj != null && l1.h(iterator(), obj);
    }

    @Override // com.google.common.collect.v0, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: j */
    public i3<V> iterator() {
        return new a();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        return this.b.size();
    }

    @Override // com.google.common.collect.v0
    Object writeReplace() {
        return new c(this.b);
    }
}
