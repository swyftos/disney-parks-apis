package p118j;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: FastSafeIterableMap.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class a<K, V> extends b<K, V> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final HashMap<K, b.c<K, V>> f37512e = new HashMap<>();

    public boolean contains(K k10) {
        return this.f37512e.containsKey(k10);
    }

    @Override // p118j.b
    protected b.c<K, V> d(K k10) {
        return this.f37512e.get(k10);
    }

    @Override // p118j.b
    public V j(K k10, V v10) {
        b.c<K, V> cVarD = d(k10);
        if (cVarD != null) {
            return cVarD.f37518b;
        }
        this.f37512e.put(k10, i(k10, v10));
        return null;
    }

    @Override // p118j.b
    public V k(K k10) {
        V v10 = (V) super.k(k10);
        this.f37512e.remove(k10);
        return v10;
    }

    public Map.Entry<K, V> n(K k10) {
        if (contains(k10)) {
            return this.f37512e.get(k10).f37520d;
        }
        return null;
    }
}
