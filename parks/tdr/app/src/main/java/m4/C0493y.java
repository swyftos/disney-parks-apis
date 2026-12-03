package M4;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: M4.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
class C0493y implements Iterator {
    final Iterator a;
    final Collection b;
    final /* synthetic */ C0504z c;

    C0493y(C0504z c0504z, Iterator it) {
        this.c = c0504z;
        this.b = c0504z.b;
        this.a = it;
    }

    final void a() {
        this.c.zzb();
        if (this.c.b != this.b) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        a();
        return this.a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        a();
        return this.a.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.a.remove();
        this.c.e.d--;
        this.c.d();
    }

    C0493y(C0504z c0504z) {
        this.c = c0504z;
        Collection collection = c0504z.b;
        this.b = collection;
        this.a = collection instanceof List ? ((List) collection).listIterator() : collection.iterator();
    }
}
