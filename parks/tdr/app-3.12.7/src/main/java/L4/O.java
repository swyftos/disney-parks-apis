package L4;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
abstract class O implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f5667a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f5668b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f5669c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ T f5670d;

    /* synthetic */ O(T t10, N n10) {
        this.f5670d = t10;
        this.f5667a = t10.f5817e;
        this.f5668b = t10.h();
    }

    private final void b() {
        if (this.f5670d.f5817e != this.f5667a) {
            throw new ConcurrentModificationException();
        }
    }

    abstract Object a(int i10);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f5668b >= 0;
    }

    @Override // java.util.Iterator
    public final Object next() {
        b();
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f5668b;
        this.f5669c = i10;
        Object objA = a(i10);
        this.f5668b = this.f5670d.i(this.f5668b);
        return objA;
    }

    @Override // java.util.Iterator
    public final void remove() {
        b();
        C1282o.e(this.f5669c >= 0, "no calls to next() since the last call to remove()");
        this.f5667a += 32;
        int i10 = this.f5669c;
        T t10 = this.f5670d;
        t10.remove(T.j(t10, i10));
        this.f5668b--;
        this.f5669c = -1;
    }
}
