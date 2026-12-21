package K4;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
abstract class a0 extends AbstractC0960t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f4527a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f4528b;

    protected a0(int i10, int i11) {
        Y.b(i11, i10, "index");
        this.f4527a = i10;
        this.f4528b = i11;
    }

    protected abstract Object a(int i10);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f4528b < this.f4527a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f4528b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f4528b;
        this.f4528b = i10 + 1;
        return a(i10);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f4528b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f4528b - 1;
        this.f4528b = i10;
        return a(i10);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f4528b - 1;
    }
}
