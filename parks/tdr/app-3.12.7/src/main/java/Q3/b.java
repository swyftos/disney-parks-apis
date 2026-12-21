package Q3;

/* JADX INFO: compiled from: CachedHashCodeArrayMap.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class b<K, V> extends S.a<K, V> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f10081g;

    @Override // S.k, java.util.Map
    public void clear() {
        this.f10081g = 0;
        super.clear();
    }

    @Override // S.k
    public void g(S.k<? extends K, ? extends V> kVar) {
        this.f10081g = 0;
        super.g(kVar);
    }

    @Override // S.k
    public V h(int i10) {
        this.f10081g = 0;
        return (V) super.h(i10);
    }

    @Override // S.k, java.util.Map
    public int hashCode() {
        if (this.f10081g == 0) {
            this.f10081g = super.hashCode();
        }
        return this.f10081g;
    }

    @Override // S.k
    public V i(int i10, V v10) {
        this.f10081g = 0;
        return (V) super.i(i10, v10);
    }

    @Override // S.k, java.util.Map
    public V put(K k10, V v10) {
        this.f10081g = 0;
        return (V) super.put(k10, v10);
    }
}
