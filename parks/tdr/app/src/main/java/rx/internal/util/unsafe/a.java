package rx.internal.util.unsafe;

import java.util.Iterator;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: ConcurrentCircularArrayQueue.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public abstract class a<E> extends b<E> {
    protected static final int c;
    private static final long d;
    private static final int e;
    protected final long a;
    protected final E[] b;

    static {
        int iIntValue = Integer.getInteger("sparse.shift", 0).intValue();
        c = iIntValue;
        Unsafe unsafe = z.a;
        int iArrayIndexScale = unsafe.arrayIndexScale(Object[].class);
        if (4 == iArrayIndexScale) {
            e = iIntValue + 2;
        } else {
            if (8 != iArrayIndexScale) {
                throw new IllegalStateException("Unknown pointer size");
            }
            e = iIntValue + 3;
        }
        d = unsafe.arrayBaseOffset(Object[].class) + (32 << (e - iIntValue));
    }

    public a(int i) {
        int iA = j.a(i);
        this.a = iA - 1;
        this.b = (E[]) new Object[(iA << c) + 64];
    }

    protected final long a(long j) {
        return d(j, this.a);
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
    public void clear() {
        while (true) {
            if (poll() == null && isEmpty()) {
                return;
            }
        }
    }

    protected final long d(long j, long j2) {
        return d + ((j & j2) << e);
    }

    protected final E g(long j) {
        return h(this.b, j);
    }

    protected final E h(E[] eArr, long j) {
        return (E) z.a.getObject(eArr, j);
    }

    protected final E i(long j) {
        return j(this.b, j);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator<E> iterator() {
        throw new UnsupportedOperationException();
    }

    protected final E j(E[] eArr, long j) {
        return (E) z.a.getObjectVolatile(eArr, j);
    }

    protected final void k(E[] eArr, long j, E e2) {
        z.a.putOrderedObject(eArr, j, e2);
    }

    protected final void n(long j, E e2) {
        r(this.b, j, e2);
    }

    protected final void r(E[] eArr, long j, E e2) {
        z.a.putObject(eArr, j, e2);
    }
}
