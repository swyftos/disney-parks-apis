package L4;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: L4.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C1347u extends AbstractC1272n0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final transient Map f6527c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ C f6528d;

    C1347u(C c10, Map map) {
        this.f6528d = c10;
        this.f6527c = map;
    }

    @Override // L4.AbstractC1272n0
    protected final Set a() {
        return new C1325s(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Collection get(Object obj) {
        Collection collection = (Collection) C1283o0.a(this.f6527c, obj);
        if (collection == null) {
            return null;
        }
        return this.f6528d.e(obj, collection);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        C c10 = this.f6528d;
        if (this.f6527c == c10.f5396c) {
            c10.l();
        } else {
            C1206h0.a(new C1336t(this));
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        return C1283o0.b(this.f6527c, obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        return this == obj || this.f6527c.equals(obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        return this.f6527c.hashCode();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        return this.f6528d.q();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object remove(Object obj) {
        Collection collection = (Collection) this.f6527c.remove(obj);
        if (collection == null) {
            return null;
        }
        Collection collectionD = this.f6528d.d();
        collectionD.addAll(collection);
        this.f6528d.f5397d -= collection.size();
        collection.clear();
        return collectionD;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f6527c.size();
    }

    @Override // java.util.AbstractMap
    public final String toString() {
        return this.f6527c.toString();
    }
}
