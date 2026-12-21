package p267u5;

import java.util.NoSuchElementException;
import p254t5.m;

/* JADX INFO: renamed from: u5.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractIterator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class AbstractC5156b<T> extends Y<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private EnumC0510b f55140a = EnumC0510b.NOT_READY;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private T f55141b;

    /* JADX INFO: renamed from: u5.b$a */
    /* JADX INFO: compiled from: AbstractIterator.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f55142a;

        static {
            int[] iArr = new int[EnumC0510b.values().length];
            f55142a = iArr;
            try {
                iArr[EnumC0510b.DONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f55142a[EnumC0510b.READY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: u5.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AbstractIterator.java */
    private enum EnumC0510b {
        READY,
        NOT_READY,
        DONE,
        FAILED
    }

    protected AbstractC5156b() {
    }

    private boolean c() {
        this.f55140a = EnumC0510b.FAILED;
        this.f55141b = a();
        if (this.f55140a == EnumC0510b.DONE) {
            return false;
        }
        this.f55140a = EnumC0510b.READY;
        return true;
    }

    protected abstract T a();

    protected final T b() {
        this.f55140a = EnumC0510b.DONE;
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        m.o(this.f55140a != EnumC0510b.FAILED);
        int i10 = a.f55142a[this.f55140a.ordinal()];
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
        this.f55140a = EnumC0510b.NOT_READY;
        T t10 = (T) J.a(this.f55141b);
        this.f55141b = null;
        return t10;
    }
}
