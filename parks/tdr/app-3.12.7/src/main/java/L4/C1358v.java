package L4;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: L4.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C1358v implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Map.Entry f6546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Iterator f6547b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ C1369w f6548c;

    C1358v(C1369w c1369w, Iterator it) {
        this.f6547b = it;
        this.f6548c = c1369w;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f6547b.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        Map.Entry entry = (Map.Entry) this.f6547b.next();
        this.f6546a = entry;
        return entry.getKey();
    }

    @Override // java.util.Iterator
    public final void remove() {
        C1282o.e(this.f6546a != null, "no calls to next() since the last call to remove()");
        Collection collection = (Collection) this.f6546a.getValue();
        this.f6547b.remove();
        this.f6548c.f6558b.f5397d -= collection.size();
        collection.clear();
        this.f6546a = null;
    }
}
