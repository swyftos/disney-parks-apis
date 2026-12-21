package L4;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: L4.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
abstract class AbstractC1304q extends C0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f6450a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f6451b;

    protected AbstractC1304q(int i10, int i11) {
        C1282o.b(i11, i10, "index");
        this.f6450a = i10;
        this.f6451b = i11;
    }

    protected abstract Object a(int i10);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f6451b < this.f6450a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f6451b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f6451b;
        this.f6451b = i10 + 1;
        return a(i10);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f6451b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f6451b - 1;
        this.f6451b = i10;
        return a(i10);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f6451b - 1;
    }
}
