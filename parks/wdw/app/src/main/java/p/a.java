package p;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class a<K, V> extends b<K, V> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final HashMap<K, b.c<K, V>> f19735e = new HashMap<>();

    public boolean contains(K k6) {
        return this.f19735e.containsKey(k6);
    }

    @Override // p.b
    protected b.c<K, V> d(K k6) {
        return this.f19735e.get(k6);
    }

    @Override // p.b
    public V i(K k6, V v5) {
        b.c<K, V> cVarD = d(k6);
        if (cVarD != null) {
            return cVarD.f19741b;
        }
        this.f19735e.put(k6, h(k6, v5));
        return null;
    }

    @Override // p.b
    public V j(K k6) {
        V v5 = (V) super.j(k6);
        this.f19735e.remove(k6);
        return v5;
    }

    public Map.Entry<K, V> k(K k6) {
        if (contains(k6)) {
            return this.f19735e.get(k6).f19743d;
        }
        return null;
    }
}
