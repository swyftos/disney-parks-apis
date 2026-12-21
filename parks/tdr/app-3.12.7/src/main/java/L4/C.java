package L4;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
abstract class C extends E implements Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final transient Map f5396c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private transient int f5397d;

    protected C(Map map) {
        C1282o.c(map.isEmpty());
        this.f5396c = map;
    }

    static /* bridge */ /* synthetic */ void k(C c10, Object obj) {
        Object objRemove;
        try {
            objRemove = c10.f5396c.remove(obj);
        } catch (ClassCastException | NullPointerException unused) {
            objRemove = null;
        }
        Collection collection = (Collection) objRemove;
        if (collection != null) {
            int size = collection.size();
            collection.clear();
            c10.f5397d -= size;
        }
    }

    @Override // L4.E
    final Map b() {
        return new C1347u(this, this.f5396c);
    }

    @Override // L4.E
    final Set c() {
        return new C1369w(this, this.f5396c);
    }

    abstract Collection d();

    abstract Collection e(Object obj, Collection collection);

    public final Collection g(Object obj) {
        Collection collectionD = (Collection) this.f5396c.get(obj);
        if (collectionD == null) {
            collectionD = d();
        }
        return e(obj, collectionD);
    }

    final List h(Object obj, List list, C1402z c1402z) {
        return list instanceof RandomAccess ? new C1380x(this, obj, list, c1402z) : new B(this, obj, list, c1402z);
    }

    public final void l() {
        Iterator it = this.f5396c.values().iterator();
        while (it.hasNext()) {
            ((Collection) it.next()).clear();
        }
        this.f5396c.clear();
        this.f5397d = 0;
    }

    @Override // L4.InterfaceC1294p0
    public final boolean y(Object obj, Object obj2) {
        Collection collection = (Collection) this.f5396c.get(obj);
        if (collection != null) {
            if (!collection.add(obj2)) {
                return false;
            }
            this.f5397d++;
            return true;
        }
        Collection collectionD = d();
        if (!collectionD.add(obj2)) {
            throw new AssertionError("New Collection violated the Collection spec");
        }
        this.f5397d++;
        this.f5396c.put(obj, collectionD);
        return true;
    }
}
