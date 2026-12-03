package cc;

import java.util.Collection;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;
import rx.internal.util.unsafe.j;

/* JADX INFO: compiled from: SpscLinkedArrayQueue.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class c<T> implements Queue<T> {
    static final int i = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096).intValue();
    private static final Object j = new Object();
    protected final AtomicLong a;
    protected int b;
    protected long c;
    protected int d;
    protected AtomicReferenceArray<Object> e;
    protected int f;
    protected AtomicReferenceArray<Object> g;
    protected final AtomicLong h;

    public c(int i2) {
        int iA = j.a(i2);
        int i3 = iA - 1;
        AtomicReferenceArray<Object> atomicReferenceArray = new AtomicReferenceArray<>(iA + 1);
        this.e = atomicReferenceArray;
        this.d = i3;
        a(iA);
        this.g = atomicReferenceArray;
        this.f = i3;
        this.c = iA - 2;
        this.a = new AtomicLong();
        this.h = new AtomicLong();
    }

    private boolean C(AtomicReferenceArray<Object> atomicReferenceArray, T t, long j2, int i2) {
        x(atomicReferenceArray, i2, t);
        z(j2 + 1);
        return true;
    }

    private void a(int i2) {
        this.b = Math.min(i2 / 4, i);
    }

    private static int g(long j2, int i2) {
        return d(((int) j2) & i2);
    }

    private long h() {
        return this.h.get();
    }

    private long i() {
        return this.a.get();
    }

    private long j() {
        return this.h.get();
    }

    private static <E> Object k(AtomicReferenceArray<Object> atomicReferenceArray, int i2) {
        return atomicReferenceArray.get(i2);
    }

    private AtomicReferenceArray<Object> n(AtomicReferenceArray<Object> atomicReferenceArray) {
        return (AtomicReferenceArray) k(atomicReferenceArray, d(atomicReferenceArray.length() - 1));
    }

    private long r() {
        return this.a.get();
    }

    private T s(AtomicReferenceArray<Object> atomicReferenceArray, long j2, int i2) {
        this.g = atomicReferenceArray;
        return (T) k(atomicReferenceArray, g(j2, i2));
    }

    private T t(AtomicReferenceArray<Object> atomicReferenceArray, long j2, int i2) {
        this.g = atomicReferenceArray;
        int iG = g(j2, i2);
        T t = (T) k(atomicReferenceArray, iG);
        if (t == null) {
            return null;
        }
        x(atomicReferenceArray, iG, null);
        w(j2 + 1);
        return t;
    }

    private void v(AtomicReferenceArray<Object> atomicReferenceArray, long j2, int i2, T t, long j3) {
        AtomicReferenceArray<Object> atomicReferenceArray2 = new AtomicReferenceArray<>(atomicReferenceArray.length());
        this.e = atomicReferenceArray2;
        this.c = (j3 + j2) - 1;
        x(atomicReferenceArray2, i2, t);
        y(atomicReferenceArray, atomicReferenceArray2);
        x(atomicReferenceArray, i2, j);
        z(j2 + 1);
    }

    private void w(long j2) {
        this.h.lazySet(j2);
    }

    private static void x(AtomicReferenceArray<Object> atomicReferenceArray, int i2, Object obj) {
        atomicReferenceArray.lazySet(i2, obj);
    }

    private void y(AtomicReferenceArray<Object> atomicReferenceArray, AtomicReferenceArray<Object> atomicReferenceArray2) {
        x(atomicReferenceArray, d(atomicReferenceArray.length() - 1), atomicReferenceArray2);
    }

    private void z(long j2) {
        this.a.lazySet(j2);
    }

    @Override // java.util.Queue, java.util.Collection
    public boolean add(T t) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public boolean addAll(Collection<? extends T> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public void clear() {
        while (true) {
            if (poll() == null && isEmpty()) {
                return;
            }
        }
    }

    @Override // java.util.Collection
    public boolean contains(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection<?> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Queue
    public T element() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return r() == j();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator<T> iterator() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Queue
    public final boolean offer(T t) {
        AtomicReferenceArray<Object> atomicReferenceArray = this.e;
        long jI = i();
        int i2 = this.d;
        int iG = g(jI, i2);
        if (jI < this.c) {
            return C(atomicReferenceArray, t, jI, iG);
        }
        long j2 = ((long) this.b) + jI;
        if (k(atomicReferenceArray, g(j2, i2)) == null) {
            this.c = j2 - 1;
            return C(atomicReferenceArray, t, jI, iG);
        }
        if (k(atomicReferenceArray, g(jI + 1, i2)) == null) {
            return C(atomicReferenceArray, t, jI, iG);
        }
        v(atomicReferenceArray, jI, iG, t, i2);
        return true;
    }

    @Override // java.util.Queue
    public final T peek() {
        AtomicReferenceArray<Object> atomicReferenceArray = this.g;
        long jH = h();
        int i2 = this.f;
        T t = (T) k(atomicReferenceArray, g(jH, i2));
        return t == j ? s(n(atomicReferenceArray), jH, i2) : t;
    }

    @Override // java.util.Queue
    public final T poll() {
        AtomicReferenceArray<Object> atomicReferenceArray = this.g;
        long jH = h();
        int i2 = this.f;
        int iG = g(jH, i2);
        T t = (T) k(atomicReferenceArray, iG);
        boolean z = t == j;
        if (t == null || z) {
            if (z) {
                return t(n(atomicReferenceArray), jH, i2);
            }
            return null;
        }
        x(atomicReferenceArray, iG, null);
        w(jH + 1);
        return t;
    }

    @Override // java.util.Collection
    public boolean remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public boolean removeAll(Collection<?> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public boolean retainAll(Collection<?> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final int size() {
        long j2 = j();
        while (true) {
            long jR = r();
            long j3 = j();
            if (j2 == j3) {
                return (int) (jR - j3);
            }
            j2 = j3;
        }
    }

    @Override // java.util.Collection
    public Object[] toArray() {
        throw new UnsupportedOperationException();
    }

    public boolean u(T t, T t2) {
        AtomicReferenceArray<Object> atomicReferenceArray = this.e;
        long jR = r();
        int i2 = this.d;
        long j2 = 2 + jR;
        if (k(atomicReferenceArray, g(j2, i2)) == null) {
            int iG = g(jR, i2);
            x(atomicReferenceArray, iG + 1, t2);
            x(atomicReferenceArray, iG, t);
            z(j2);
            return true;
        }
        AtomicReferenceArray<Object> atomicReferenceArray2 = new AtomicReferenceArray<>(atomicReferenceArray.length());
        this.e = atomicReferenceArray2;
        int iG2 = g(jR, i2);
        x(atomicReferenceArray2, iG2 + 1, t2);
        x(atomicReferenceArray2, iG2, t);
        y(atomicReferenceArray, atomicReferenceArray2);
        x(atomicReferenceArray, iG2, j);
        z(j2);
        return true;
    }

    @Override // java.util.Queue
    public T remove() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public <E> E[] toArray(E[] eArr) {
        throw new UnsupportedOperationException();
    }

    private static int d(int i2) {
        return i2;
    }
}
