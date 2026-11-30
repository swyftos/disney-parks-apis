package p;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class a<K, V> extends b<K, V> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final HashMap<K, b.c<K, V>> f20800e = new HashMap<>();

    @Override // p.b
    protected b.c<K, V> c(K k6) {
        return this.f20800e.get(k6);
    }

    public boolean contains(K k6) {
        return this.f20800e.containsKey(k6);
    }

    @Override // p.b
    public V g(K k6, V v6) {
        b.c<K, V> cVarC = c(k6);
        if (cVarC != null) {
            return cVarC.f20806b;
        }
        this.f20800e.put(k6, f(k6, v6));
        return null;
    }

    @Override // p.b
    public V h(K k6) {
        V v6 = (V) super.h(k6);
        this.f20800e.remove(k6);
        return v6;
    }

    public Map.Entry<K, V> i(K k6) {
        if (contains(k6)) {
            return this.f20800e.get(k6).f20808d;
        }
        return null;
    }
}
