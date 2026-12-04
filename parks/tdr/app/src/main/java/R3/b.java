package R3;

/* JADX INFO: compiled from: CachedHashCodeArrayMap.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class b<K, V> extends S.a<K, V> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f3868g;

    @Override // S.k, java.util.Map
    public void clear() {
        this.f3868g = 0;
        super.clear();
    }

    @Override // S.k
    public void g(S.k<? extends K, ? extends V> kVar) {
        this.f3868g = 0;
        super.g(kVar);
    }

    @Override // S.k
    public V h(int i5) {
        this.f3868g = 0;
        return (V) super.h(i5);
    }

    @Override // S.k, java.util.Map
    public int hashCode() {
        if (this.f3868g == 0) {
            this.f3868g = super.hashCode();
        }
        return this.f3868g;
    }

    @Override // S.k
    public V i(int i5, V v4) {
        this.f3868g = 0;
        return (V) super.i(i5, v4);
    }

    @Override // S.k, java.util.Map
    public V put(K k5, V v4) {
        this.f3868g = 0;
        return (V) super.put(k5, v4);
    }
}
