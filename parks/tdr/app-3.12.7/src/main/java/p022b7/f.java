package p022b7;

import java.util.Map;

/* JADX INFO: compiled from: MapProviderFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class f<K, V> extends p022b7.a<K, V, h<V>> implements Y6.a<Map<K, h<V>>> {

    /* JADX INFO: compiled from: MapProviderFactory.java */
    public static final class b<K, V> extends p022b7.a.AbstractC0258a<K, V, h<V>> {
        public f<K, V> b() {
            return new f<>(this.f22757a);
        }

        public b<K, V> c(K k10, h<V> hVar) {
            super.a(k10, hVar);
            return this;
        }

        private b(int i10) {
            super(i10);
        }
    }

    public static <K, V> b<K, V> b(int i10) {
        return new b<>(i10);
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Map<K, h<V>> get() {
        return a();
    }

    private f(Map<K, h<V>> map) {
        super(map);
    }
}
