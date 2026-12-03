package M4;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class M extends AbstractSet {
    final /* synthetic */ T a;

    M(T t) {
        this.a = t;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        Map mapP = this.a.p();
        if (mapP != null) {
            return mapP.entrySet().contains(obj);
        }
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            int iA = this.a.A(entry.getKey());
            if (iA != -1 && C0362m.a(T.n(this.a, iA), entry.getValue())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        T t = this.a;
        Map mapP = t.p();
        return mapP != null ? mapP.entrySet().iterator() : new K(t);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        Map mapP = this.a.p();
        if (mapP != null) {
            return mapP.entrySet().remove(obj);
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        T t = this.a;
        if (t.v()) {
            return false;
        }
        int iZ = t.z();
        Object key = entry.getKey();
        Object value = entry.getValue();
        T t2 = this.a;
        int iB = U.b(key, value, iZ, T.m(t2), t2.a(), t2.b(), t2.c());
        if (iB == -1) {
            return false;
        }
        this.a.u(iB, iZ);
        this.a.f--;
        this.a.s();
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.a.size();
    }
}
