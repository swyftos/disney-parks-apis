package p046j;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: FastSafeIterableMap.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class a<K, V> extends b<K, V> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final HashMap<K, b.c<K, V>> f17822e = new HashMap<>();

    public boolean contains(K k5) {
        return this.f17822e.containsKey(k5);
    }

    @Override // p046j.b
    protected b.c<K, V> d(K k5) {
        return this.f17822e.get(k5);
    }

    @Override // p046j.b
    public V j(K k5, V v4) {
        b.c<K, V> cVarD = d(k5);
        if (cVarD != null) {
            return cVarD.f17828b;
        }
        this.f17822e.put(k5, i(k5, v4));
        return null;
    }

    @Override // p046j.b
    public V k(K k5) {
        V v4 = (V) super.k(k5);
        this.f17822e.remove(k5);
        return v4;
    }

    public Map.Entry<K, V> n(K k5) {
        if (contains(k5)) {
            return this.f17822e.get(k5).f17830d;
        }
        return null;
    }
}
