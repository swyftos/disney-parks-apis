package tk0;

import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class h<K, V> extends tk0.a<K, V, j<V>> implements sk0.a<Map<K, j<V>>> {

    public static final class b<K, V> extends tk0.a.AbstractC0053a<K, V, j<V>> {
        public h<K, V> b() {
            return new h<>(this.a);
        }

        public b<K, V> c(K k, j<V> jVar) {
            super.a(k, jVar);
            return this;
        }

        private b(int i) {
            super(i);
        }
    }

    public static <K, V> b<K, V> b(int i) {
        return new b<>(i);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Map<K, j<V>> get() {
        return a();
    }

    private h(Map<K, j<V>> map) {
        super(map);
    }
}
