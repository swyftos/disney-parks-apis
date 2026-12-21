package p254t5;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: AbstractIterator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
abstract class a<T> implements Iterator<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b f51834a = b.NOT_READY;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private T f51835b;

    /* JADX INFO: renamed from: t5.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AbstractIterator.java */
    static /* synthetic */ class C0496a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f51836a;

        static {
            int[] iArr = new int[b.values().length];
            f51836a = iArr;
            try {
                iArr[b.DONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f51836a[b.READY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: compiled from: AbstractIterator.java */
    private enum b {
        READY,
        NOT_READY,
        DONE,
        FAILED
    }

    protected a() {
    }

    private boolean c() {
        this.f51834a = b.FAILED;
        this.f51835b = a();
        if (this.f51834a == b.DONE) {
            return false;
        }
        this.f51834a = b.READY;
        return true;
    }

    protected abstract T a();

    protected final T b() {
        this.f51834a = b.DONE;
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        m.o(this.f51834a != b.FAILED);
        int i10 = C0496a.f51836a[this.f51834a.ordinal()];
        if (i10 == 1) {
            return false;
        }
        if (i10 != 2) {
            return c();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final T next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f51834a = b.NOT_READY;
        T t10 = (T) j.a(this.f51835b);
        this.f51835b = null;
        return t10;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
