package com.google.common.cache;

import com.google.common.base.w;
import java.io.Serializable;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public abstract class g<K, V> {

    class a extends g<K, V> {
        final /* synthetic */ Executor b;

        a(Executor executor) {
            this.b = executor;
        }

        @Override // com.google.common.cache.g
        public V load(K k) throws Exception {
            return (V) g.this.load(k);
        }

        @Override // com.google.common.cache.g
        public Map<K, V> loadAll(Iterable<? extends K> iterable) throws Exception {
            return g.this.loadAll(iterable);
        }

        @Override // com.google.common.cache.g
        public com.google.common.util.concurrent.p<V> reload(final K k, final V v) {
            final g gVar = g.this;
            com.google.common.util.concurrent.q qVarA = com.google.common.util.concurrent.q.a(new Callable() { // from class: com.google.common.cache.f
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return gVar.reload(k, v).get();
                }
            });
            this.b.execute(qVarA);
            return qVarA;
        }
    }

    private static final class b<K, V> extends g<K, V> implements Serializable {
        private static final long serialVersionUID = 0;
        private final com.google.common.base.h<K, V> a;

        public b(com.google.common.base.h<K, V> hVar) {
            this.a = (com.google.common.base.h) com.google.common.base.p.s(hVar);
        }

        @Override // com.google.common.cache.g
        public V load(K k) {
            return this.a.apply((K) com.google.common.base.p.s(k));
        }
    }

    public static final class c extends RuntimeException {
        public c(String str) {
            super(str);
        }
    }

    private static final class d<V> extends g<Object, V> implements Serializable {
        private static final long serialVersionUID = 0;
        private final w<V> a;

        public d(w<V> wVar) {
            this.a = (w) com.google.common.base.p.s(wVar);
        }

        @Override // com.google.common.cache.g
        public V load(Object obj) {
            com.google.common.base.p.s(obj);
            return this.a.get();
        }
    }

    public static final class e extends UnsupportedOperationException {
        e() {
        }
    }

    protected g() {
    }

    public static <K, V> g<K, V> asyncReloading(g<K, V> gVar, Executor executor) {
        com.google.common.base.p.s(gVar);
        com.google.common.base.p.s(executor);
        return gVar.new a(executor);
    }

    public static <K, V> g<K, V> from(com.google.common.base.h<K, V> hVar) {
        return new b(hVar);
    }

    public abstract V load(K k) throws Exception;

    public Map<K, V> loadAll(Iterable<? extends K> iterable) throws Exception {
        throw new e();
    }

    public com.google.common.util.concurrent.p<V> reload(K k, V v) throws Exception {
        com.google.common.base.p.s(k);
        com.google.common.base.p.s(v);
        return com.google.common.util.concurrent.i.d(load(k));
    }

    public static <V> g<Object, V> from(w<V> wVar) {
        return new d(wVar);
    }
}
