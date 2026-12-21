package rx.internal.util.unsafe;

import java.util.Iterator;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: ConcurrentCircularArrayQueue.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public abstract class a<E> extends b<E> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected static final int f51256c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f51257d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f51258e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final long f51259a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final E[] f51260b;

    static {
        int iIntValue = Integer.getInteger("sparse.shift", 0).intValue();
        f51256c = iIntValue;
        Unsafe unsafe = z.f51273a;
        int iArrayIndexScale = unsafe.arrayIndexScale(Object[].class);
        if (4 == iArrayIndexScale) {
            f51258e = iIntValue + 2;
        } else {
            if (8 != iArrayIndexScale) {
                throw new IllegalStateException("Unknown pointer size");
            }
            f51258e = iIntValue + 3;
        }
        f51257d = unsafe.arrayBaseOffset(Object[].class) + (32 << (f51258e - iIntValue));
    }

    public a(int i10) {
        int iA = j.a(i10);
        this.f51259a = iA - 1;
        this.f51260b = (E[]) new Object[(iA << f51256c) + 64];
    }

    protected final long a(long j10) {
        return d(j10, this.f51259a);
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
    public void clear() {
        while (true) {
            if (poll() == null && isEmpty()) {
                return;
            }
        }
    }

    protected final long d(long j10, long j11) {
        return f51257d + ((j10 & j11) << f51258e);
    }

    protected final E g(long j10) {
        return h(this.f51260b, j10);
    }

    protected final E h(E[] eArr, long j10) {
        return (E) z.f51273a.getObject(eArr, j10);
    }

    protected final E i(long j10) {
        return j(this.f51260b, j10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator<E> iterator() {
        throw new UnsupportedOperationException();
    }

    protected final E j(E[] eArr, long j10) {
        return (E) z.f51273a.getObjectVolatile(eArr, j10);
    }

    protected final void k(E[] eArr, long j10, E e10) {
        z.f51273a.putOrderedObject(eArr, j10, e10);
    }

    protected final void n(long j10, E e10) {
        r(this.f51260b, j10, e10);
    }

    protected final void r(E[] eArr, long j10, E e10) {
        z.f51273a.putObject(eArr, j10, e10);
    }
}
