package M4;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
abstract class O implements Iterator {
    int a;
    int b;
    int c = -1;
    final /* synthetic */ T d;

    /* synthetic */ O(T t, N n) {
        this.d = t;
        this.a = t.e;
        this.b = t.h();
    }

    private final void b() {
        if (this.d.e != this.a) {
            throw new ConcurrentModificationException();
        }
    }

    abstract Object a(int i);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b >= 0;
    }

    @Override // java.util.Iterator
    public final Object next() {
        b();
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i = this.b;
        this.c = i;
        Object objA = a(i);
        this.b = this.d.i(this.b);
        return objA;
    }

    @Override // java.util.Iterator
    public final void remove() {
        b();
        C0384o.e(this.c >= 0, "no calls to next() since the last call to remove()");
        this.a += 32;
        int i = this.c;
        T t = this.d;
        t.remove(T.k(t, i));
        this.b--;
        this.c = -1;
    }
}
