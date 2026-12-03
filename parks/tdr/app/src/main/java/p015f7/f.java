package p015f7;

import java.util.Map;

/* JADX INFO: compiled from: MapProviderFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class f<K, V> extends p015f7.a<K, V, h<V>> implements c7.a<Map<K, h<V>>> {

    /* JADX INFO: compiled from: MapProviderFactory.java */
    public static final class b<K, V> extends p015f7.a.AbstractC0082a<K, V, h<V>> {
        public f<K, V> b() {
            return new f<>(this.a);
        }

        public b<K, V> c(K k, h<V> hVar) {
            super.a(k, hVar);
            return this;
        }

        private b(int i) {
            super(i);
        }
    }

    public static <K, V> b<K, V> b(int i) {
        return new b<>(i);
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Map<K, h<V>> get() {
        return a();
    }

    private f(Map<K, h<V>> map) {
        super(map);
    }
}
