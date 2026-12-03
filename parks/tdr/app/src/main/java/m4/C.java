package M4;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
abstract class C extends E implements Serializable {
    private final transient Map c;
    private transient int d;

    protected C(Map map) {
        C0384o.c(map.isEmpty());
        this.c = map;
    }

    static /* bridge */ /* synthetic */ void k(C c, Object obj) {
        Object objRemove;
        try {
            objRemove = c.c.remove(obj);
        } catch (ClassCastException | NullPointerException unused) {
            objRemove = null;
        }
        Collection collection = (Collection) objRemove;
        if (collection != null) {
            int size = collection.size();
            collection.clear();
            c.d -= size;
        }
    }

    @Override // M4.E
    final Map b() {
        return new C0449u(this, this.c);
    }

    @Override // M4.E
    final Set c() {
        return new C0471w(this, this.c);
    }

    abstract Collection d();

    abstract Collection e(Object obj, Collection collection);

    public final Collection g(Object obj) {
        Collection collectionD = (Collection) this.c.get(obj);
        if (collectionD == null) {
            collectionD = d();
        }
        return e(obj, collectionD);
    }

    final List h(Object obj, List list, C0504z c0504z) {
        return list instanceof RandomAccess ? new C0482x(this, obj, list, c0504z) : new B(this, obj, list, c0504z);
    }

    public final void l() {
        Iterator it = this.c.values().iterator();
        while (it.hasNext()) {
            ((Collection) it.next()).clear();
        }
        this.c.clear();
        this.d = 0;
    }

    @Override // M4.InterfaceC0396p0
    public final boolean y(Object obj, Object obj2) {
        Collection collection = (Collection) this.c.get(obj);
        if (collection != null) {
            if (!collection.add(obj2)) {
                return false;
            }
            this.d++;
            return true;
        }
        Collection collectionD = d();
        if (!collectionD.add(obj2)) {
            throw new AssertionError("New Collection violated the Collection spec");
        }
        this.d++;
        this.c.put(obj, collectionD);
        return true;
    }
}
