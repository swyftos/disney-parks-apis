package M4;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: M4.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C0438t implements Iterator {
    final Iterator a;
    Collection b;
    final /* synthetic */ C0449u c;

    C0438t(C0449u c0449u) {
        this.c = c0449u;
        this.a = c0449u.c.entrySet().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.a.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        Map.Entry entry = (Map.Entry) this.a.next();
        this.b = (Collection) entry.getValue();
        Object key = entry.getKey();
        return new Z(key, this.c.d.e(key, (Collection) entry.getValue()));
    }

    @Override // java.util.Iterator
    public final void remove() {
        C0384o.e(this.b != null, "no calls to next() since the last call to remove()");
        this.a.remove();
        this.c.d.d -= this.b.size();
        this.b.clear();
        this.b = null;
    }
}
