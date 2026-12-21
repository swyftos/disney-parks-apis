package M4;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
abstract class I2 extends AbstractC1495d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f7952a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f7953b;

    protected I2(int i10, int i11) {
        G1.b(i11, i10, "index");
        this.f7952a = i10;
        this.f7953b = i11;
    }

    protected abstract Object a(int i10);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f7953b < this.f7952a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f7953b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f7953b;
        this.f7953b = i10 + 1;
        return a(i10);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f7953b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f7953b - 1;
        this.f7953b = i10;
        return a(i10);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f7953b - 1;
    }
}
