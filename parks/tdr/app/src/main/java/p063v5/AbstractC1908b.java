package p063v5;

import java.util.NoSuchElementException;
import p059u5.m;

/* JADX INFO: renamed from: v5.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractIterator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC1908b<T> extends Y<T> {
    private EnumC0115b a = EnumC0115b.NOT_READY;
    private T b;

    /* JADX INFO: renamed from: v5.b$a */
    /* JADX INFO: compiled from: AbstractIterator.java */
    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[EnumC0115b.values().length];
            a = iArr;
            try {
                iArr[EnumC0115b.DONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[EnumC0115b.READY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: v5.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AbstractIterator.java */
    private enum EnumC0115b {
        READY,
        NOT_READY,
        DONE,
        FAILED
    }

    protected AbstractC1908b() {
    }

    private boolean c() {
        this.a = EnumC0115b.FAILED;
        this.b = a();
        if (this.a == EnumC0115b.DONE) {
            return false;
        }
        this.a = EnumC0115b.READY;
        return true;
    }

    protected abstract T a();

    protected final T b() {
        this.a = EnumC0115b.DONE;
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        m.o(this.a != EnumC0115b.FAILED);
        int i = a.a[this.a.ordinal()];
        if (i == 1) {
            return false;
        }
        if (i != 2) {
            return c();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final T next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.a = EnumC0115b.NOT_READY;
        T t = (T) J.a(this.b);
        this.b = null;
        return t;
    }
}
