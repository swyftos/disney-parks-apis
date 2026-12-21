package L4;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: L4.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C1336t implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Iterator f6487a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Collection f6488b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ C1347u f6489c;

    C1336t(C1347u c1347u) {
        this.f6489c = c1347u;
        this.f6487a = c1347u.f6527c.entrySet().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f6487a.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        Map.Entry entry = (Map.Entry) this.f6487a.next();
        this.f6488b = (Collection) entry.getValue();
        Object key = entry.getKey();
        return new Z(key, this.f6489c.f6528d.e(key, (Collection) entry.getValue()));
    }

    @Override // java.util.Iterator
    public final void remove() {
        C1282o.e(this.f6488b != null, "no calls to next() since the last call to remove()");
        this.f6487a.remove();
        this.f6489c.f6528d.f5397d -= this.f6488b.size();
        this.f6488b.clear();
        this.f6488b = null;
    }
}
