package L4;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: L4.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
class C1391y implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Iterator f6573a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Collection f6574b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ C1402z f6575c;

    C1391y(C1402z c1402z, Iterator it) {
        this.f6575c = c1402z;
        this.f6574b = c1402z.f6593b;
        this.f6573a = it;
    }

    final void a() {
        this.f6575c.zzb();
        if (this.f6575c.f6593b != this.f6574b) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        a();
        return this.f6573a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        a();
        return this.f6573a.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f6573a.remove();
        this.f6575c.f6596e.f5397d--;
        this.f6575c.d();
    }

    C1391y(C1402z c1402z) {
        this.f6575c = c1402z;
        Collection collection = c1402z.f6593b;
        this.f6574b = collection;
        this.f6573a = collection instanceof List ? ((List) collection).listIterator() : collection.iterator();
    }
}
