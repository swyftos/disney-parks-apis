package com.google.common.collect;

import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
final class a1<K, V> extends s0<V> {
    private final x0<K, V> b;

    class a extends d3<V> {
        final d3<Map.Entry<K, V>> a;

        a() {
            this.a = a1.this.b.entrySet().iterator();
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

    class b extends v0<V> {
        final /* synthetic */ v0 c;
        final /* synthetic */ a1 d;

        b(a1 a1Var, v0 v0Var) {
            this.c = v0Var;
            this.d = a1Var;
        }

        @Override // java.util.List
        public V get(int i) {
            return (V) ((Map.Entry) this.c.get(i)).getValue();
        }

        @Override // com.google.common.collect.s0
        boolean i() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.c.size();
        }

        @Override // com.google.common.collect.v0, com.google.common.collect.s0
        Object writeReplace() {
            return super.writeReplace();
        }
    }

    private static class c<V> implements Serializable {
        private static final long serialVersionUID = 0;
        final x0<?, V> a;

        c(x0<?, V> x0Var) {
            this.a = x0Var;
        }

        Object readResolve() {
            return this.a.values();
        }
    }

    a1(x0<K, V> x0Var) {
        this.b = x0Var;
    }

    @Override // com.google.common.collect.s0
    public v0<V> a() {
        return new b(this, this.b.entrySet().a());
    }

    @Override // com.google.common.collect.s0, java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        return obj != null && i1.h(iterator(), obj);
    }

    @Override // com.google.common.collect.s0, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: j */
    public d3<V> iterator() {
        return new a();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        return this.b.size();
    }

    @Override // com.google.common.collect.s0
    Object writeReplace() {
        return new c(this.b);
    }
}
