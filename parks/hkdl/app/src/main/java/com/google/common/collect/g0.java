package com.google.common.collect;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public abstract class g0<K, V> extends l0<K, V> implements n<K, V> {
    private static final long serialVersionUID = 912559;

    public static final class a<K, V> extends l0.a<K, V> {
        a(int i) {
            super(i);
        }

        @Override // com.google.common.collect.l0.a
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public g0<K, V> a() {
            return d();
        }

        @Override // com.google.common.collect.l0.a
        @Deprecated
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public g0<K, V> c() {
            throw new UnsupportedOperationException("Not supported for bimaps");
        }

        @Override // com.google.common.collect.l0.a
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public g0<K, V> d() {
            int i = this.c;
            if (i == 0) {
                return g0.y();
            }
            if (this.a != null) {
                if (this.d) {
                    this.b = Arrays.copyOf(this.b, i * 2);
                }
                l0.a.k(this.b, this.c, this.a);
            }
            this.d = true;
            return new l1(this.b, this.c);
        }

        @Override // com.google.common.collect.l0.a
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public a<K, V> g(K k, V v) {
            super.g(k, v);
            return this;
        }

        @Override // com.google.common.collect.l0.a
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public a<K, V> h(Map.Entry<? extends K, ? extends V> entry) {
            super.h(entry);
            return this;
        }

        @Override // com.google.common.collect.l0.a
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public a<K, V> i(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
            super.i(iterable);
            return this;
        }

        @Override // com.google.common.collect.l0.a
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public a<K, V> j(Map<? extends K, ? extends V> map) {
            super.j(map);
            return this;
        }
    }

    private static class b<K, V> extends l0.b<K, V> {
        private static final long serialVersionUID = 0;

        b(g0<K, V> g0Var) {
            super(g0Var);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.l0.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public a<K, V> b(int i) {
            return new a<>(i);
        }
    }

    g0() {
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static <K, V> g0<K, V> u(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
        return new a(iterable instanceof Collection ? ((Collection) iterable).size() : 4).i(iterable).a();
    }

    public static <K, V> g0<K, V> v(Map<? extends K, ? extends V> map) {
        if (map instanceof g0) {
            g0<K, V> g0Var = (g0) map;
            if (!g0Var.l()) {
                return g0Var;
            }
        }
        return u(map.entrySet());
    }

    public static <K, V> g0<K, V> y() {
        return l1.j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.l0
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public final p0<V> j() {
        throw new AssertionError("should never be called");
    }

    @Override // com.google.common.collect.l0
    Object writeReplace() {
        return new b(this);
    }

    @Override // com.google.common.collect.n
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public abstract g0<V, K> g();

    @Override // com.google.common.collect.l0, java.util.Map
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public p0<V> values() {
        return g().keySet();
    }
}
