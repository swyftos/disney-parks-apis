package M4;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: M4.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C0449u extends AbstractC0374n0 {
    final transient Map c;
    final /* synthetic */ C d;

    C0449u(C c, Map map) {
        this.d = c;
        this.c = map;
    }

    @Override // M4.AbstractC0374n0
    protected final Set a() {
        return new C0427s(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Collection get(Object obj) {
        Collection collection = (Collection) C0385o0.a(this.c, obj);
        if (collection == null) {
            return null;
        }
        return this.d.e(obj, collection);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        C c = this.d;
        if (this.c == c.c) {
            c.l();
        } else {
            C0308h0.a(new C0438t(this));
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        return C0385o0.b(this.c, obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        return this == obj || this.c.equals(obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        return this.c.hashCode();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        return this.d.q();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object remove(Object obj) {
        Collection collection = (Collection) this.c.remove(obj);
        if (collection == null) {
            return null;
        }
        Collection collectionD = this.d.d();
        collectionD.addAll(collection);
        this.d.d -= collection.size();
        collection.clear();
        return collectionD;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.c.size();
    }

    @Override // java.util.AbstractMap
    public final String toString() {
        return this.c.toString();
    }
}
