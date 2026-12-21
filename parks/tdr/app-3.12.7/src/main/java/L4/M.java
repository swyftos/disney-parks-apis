package L4;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class M extends AbstractSet {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ T f5644a;

    M(T t10) {
        this.f5644a = t10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f5644a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        Map mapP = this.f5644a.p();
        if (mapP != null) {
            return mapP.entrySet().contains(obj);
        }
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            int iA = this.f5644a.A(entry.getKey());
            if (iA != -1 && C1260m.a(T.m(this.f5644a, iA), entry.getValue())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        T t10 = this.f5644a;
        Map mapP = t10.p();
        return mapP != null ? mapP.entrySet().iterator() : new K(t10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        Map mapP = this.f5644a.p();
        if (mapP != null) {
            return mapP.entrySet().remove(obj);
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        T t10 = this.f5644a;
        if (t10.v()) {
            return false;
        }
        int iZ = t10.z();
        Object key = entry.getKey();
        Object value = entry.getValue();
        T t11 = this.f5644a;
        int iB = U.b(key, value, iZ, T.l(t11), t11.a(), t11.b(), t11.c());
        if (iB == -1) {
            return false;
        }
        this.f5644a.u(iB, iZ);
        this.f5644a.f5818f--;
        this.f5644a.s();
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f5644a.size();
    }
}
