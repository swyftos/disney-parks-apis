package com.google.common.collect;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: loaded from: classes34.dex */
public abstract class u0<K, V> extends a1<K, V> implements r<K, V> {
    private static final long serialVersionUID = 912559;

    public static final class a<K, V> extends a1.b<K, V> {
        a(int i) {
            super(i);
        }

        @Override // com.google.common.collect.a1.b
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public u0<K, V> a() {
            return d();
        }

        @Override // com.google.common.collect.a1.b
        @Deprecated
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public u0<K, V> c() {
            throw new UnsupportedOperationException("Not supported for bimaps");
        }

        @Override // com.google.common.collect.a1.b
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public u0<K, V> d() {
            int i = this.c;
            if (i == 0) {
                return u0.A();
            }
            if (this.a != null) {
                if (this.d) {
                    this.b = Arrays.copyOf(this.b, i * 2);
                }
                a1.b.k(this.b, this.c, this.a);
            }
            this.d = true;
            return new l2(this.b, this.c);
        }

        @Override // com.google.common.collect.a1.b
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public a<K, V> g(K k, V v) {
            super.g(k, v);
            return this;
        }

        @Override // com.google.common.collect.a1.b
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public a<K, V> h(Map.Entry<? extends K, ? extends V> entry) {
            super.h(entry);
            return this;
        }

        @Override // com.google.common.collect.a1.b
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public a<K, V> i(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
            super.i(iterable);
            return this;
        }

        @Override // com.google.common.collect.a1.b
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public a<K, V> j(Map<? extends K, ? extends V> map) {
            super.j(map);
            return this;
        }
    }

    private static class b<K, V> extends a1.d<K, V> {
        private static final long serialVersionUID = 0;

        b(u0<K, V> u0Var) {
            super(u0Var);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.a1.d
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public a<K, V> b(int i) {
            return new a<>(i);
        }
    }

    u0() {
    }

    public static <K, V> u0<K, V> A() {
        return l2.j;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static <K, V> u0<K, V> w(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
        return new a(iterable instanceof Collection ? ((Collection) iterable).size() : 4).i(iterable).a();
    }

    public static <K, V> u0<K, V> x(Map<? extends K, ? extends V> map) {
        if (map instanceof u0) {
            u0<K, V> u0Var = (u0) map;
            if (!u0Var.m()) {
                return u0Var;
            }
        }
        return w(map.entrySet());
    }

    @Override // com.google.common.collect.a1, java.util.Map
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public h1<V> values() {
        return g().keySet();
    }

    @Override // com.google.common.collect.a1
    Object writeReplace() {
        return new b(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.a1
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public final h1<V> j() {
        throw new AssertionError("should never be called");
    }

    @Override // com.google.common.collect.r
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public abstract u0<V, K> g();
}
