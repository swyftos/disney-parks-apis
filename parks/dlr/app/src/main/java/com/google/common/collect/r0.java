package com.google.common.collect;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public abstract class r0<K, V> extends x0<K, V> implements p<K, V> {
    private static final long serialVersionUID = 912559;

    public static final class a<K, V> extends x0.b<K, V> {
        a(int i) {
            super(i);
        }

        @Override // com.google.common.collect.x0.b
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public r0<K, V> a() {
            return d();
        }

        @Override // com.google.common.collect.x0.b
        @Deprecated
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public r0<K, V> c() {
            throw new UnsupportedOperationException("Not supported for bimaps");
        }

        @Override // com.google.common.collect.x0.b
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public r0<K, V> d() {
            int i = this.c;
            if (i == 0) {
                return r0.B();
            }
            if (this.a != null) {
                if (this.d) {
                    this.b = Arrays.copyOf(this.b, i * 2);
                }
                x0.b.k(this.b, this.c, this.a);
            }
            this.d = true;
            return new i2(this.b, this.c);
        }

        @Override // com.google.common.collect.x0.b
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public a<K, V> g(K k, V v) {
            super.g(k, v);
            return this;
        }

        @Override // com.google.common.collect.x0.b
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public a<K, V> h(Map.Entry<? extends K, ? extends V> entry) {
            super.h(entry);
            return this;
        }

        @Override // com.google.common.collect.x0.b
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public a<K, V> i(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
            super.i(iterable);
            return this;
        }

        @Override // com.google.common.collect.x0.b
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public a<K, V> j(Map<? extends K, ? extends V> map) {
            super.j(map);
            return this;
        }
    }

    private static class b<K, V> extends x0.d<K, V> {
        private static final long serialVersionUID = 0;

        b(r0<K, V> r0Var) {
            super(r0Var);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.x0.d
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public a<K, V> b(int i) {
            return new a<>(i);
        }
    }

    r0() {
    }

    public static <K, V> r0<K, V> B() {
        return i2.j;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static <K, V> r0<K, V> x(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
        return new a(iterable instanceof Collection ? ((Collection) iterable).size() : 4).i(iterable).a();
    }

    public static <K, V> r0<K, V> y(Map<? extends K, ? extends V> map) {
        if (map instanceof r0) {
            r0<K, V> r0Var = (r0) map;
            if (!r0Var.m()) {
                return r0Var;
            }
        }
        return x(map.entrySet());
    }

    @Override // com.google.common.collect.p
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public abstract r0<V, K> g();

    @Override // com.google.common.collect.x0
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public e1<V> values() {
        return g().keySet();
    }

    @Override // com.google.common.collect.x0
    Object writeReplace() {
        return new b(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.x0
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public final e1<V> j() {
        throw new AssertionError("should never be called");
    }
}
