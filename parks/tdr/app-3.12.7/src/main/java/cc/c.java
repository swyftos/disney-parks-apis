package cc;

import java.util.Collection;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;
import rx.internal.util.unsafe.j;

/* JADX INFO: compiled from: SpscLinkedArrayQueue.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class c<T> implements Queue<T> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final int f23323i = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096).intValue();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Object f23324j = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final AtomicLong f23325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected int f23326b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected long f23327c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected int f23328d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected AtomicReferenceArray<Object> f23329e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected int f23330f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected AtomicReferenceArray<Object> f23331g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected final AtomicLong f23332h;

    public c(int i10) {
        int iA = j.a(i10);
        int i11 = iA - 1;
        AtomicReferenceArray<Object> atomicReferenceArray = new AtomicReferenceArray<>(iA + 1);
        this.f23329e = atomicReferenceArray;
        this.f23328d = i11;
        a(iA);
        this.f23331g = atomicReferenceArray;
        this.f23330f = i11;
        this.f23327c = iA - 2;
        this.f23325a = new AtomicLong();
        this.f23332h = new AtomicLong();
    }

    private void B(long j10) {
        this.f23325a.lazySet(j10);
    }

    private boolean C(AtomicReferenceArray<Object> atomicReferenceArray, T t10, long j10, int i10) {
        x(atomicReferenceArray, i10, t10);
        B(j10 + 1);
        return true;
    }

    private void a(int i10) {
        this.f23326b = Math.min(i10 / 4, f23323i);
    }

    private static int g(long j10, int i10) {
        return d(((int) j10) & i10);
    }

    private long h() {
        return this.f23332h.get();
    }

    private long i() {
        return this.f23325a.get();
    }

    private long j() {
        return this.f23332h.get();
    }

    private static <E> Object k(AtomicReferenceArray<Object> atomicReferenceArray, int i10) {
        return atomicReferenceArray.get(i10);
    }

    private AtomicReferenceArray<Object> n(AtomicReferenceArray<Object> atomicReferenceArray) {
        return (AtomicReferenceArray) k(atomicReferenceArray, d(atomicReferenceArray.length() - 1));
    }

    private long r() {
        return this.f23325a.get();
    }

    private T s(AtomicReferenceArray<Object> atomicReferenceArray, long j10, int i10) {
        this.f23331g = atomicReferenceArray;
        return (T) k(atomicReferenceArray, g(j10, i10));
    }

    private T t(AtomicReferenceArray<Object> atomicReferenceArray, long j10, int i10) {
        this.f23331g = atomicReferenceArray;
        int iG = g(j10, i10);
        T t10 = (T) k(atomicReferenceArray, iG);
        if (t10 == null) {
            return null;
        }
        x(atomicReferenceArray, iG, null);
        w(j10 + 1);
        return t10;
    }

    private void v(AtomicReferenceArray<Object> atomicReferenceArray, long j10, int i10, T t10, long j11) {
        AtomicReferenceArray<Object> atomicReferenceArray2 = new AtomicReferenceArray<>(atomicReferenceArray.length());
        this.f23329e = atomicReferenceArray2;
        this.f23327c = (j11 + j10) - 1;
        x(atomicReferenceArray2, i10, t10);
        y(atomicReferenceArray, atomicReferenceArray2);
        x(atomicReferenceArray, i10, f23324j);
        B(j10 + 1);
    }

    private void w(long j10) {
        this.f23332h.lazySet(j10);
    }

    private static void x(AtomicReferenceArray<Object> atomicReferenceArray, int i10, Object obj) {
        atomicReferenceArray.lazySet(i10, obj);
    }

    private void y(AtomicReferenceArray<Object> atomicReferenceArray, AtomicReferenceArray<Object> atomicReferenceArray2) {
        x(atomicReferenceArray, d(atomicReferenceArray.length() - 1), atomicReferenceArray2);
    }

    @Override // java.util.Queue, java.util.Collection
    public boolean add(T t10) {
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
    public final boolean offer(T t10) {
        AtomicReferenceArray<Object> atomicReferenceArray = this.f23329e;
        long jI = i();
        int i10 = this.f23328d;
        int iG = g(jI, i10);
        if (jI < this.f23327c) {
            return C(atomicReferenceArray, t10, jI, iG);
        }
        long j10 = ((long) this.f23326b) + jI;
        if (k(atomicReferenceArray, g(j10, i10)) == null) {
            this.f23327c = j10 - 1;
            return C(atomicReferenceArray, t10, jI, iG);
        }
        if (k(atomicReferenceArray, g(jI + 1, i10)) == null) {
            return C(atomicReferenceArray, t10, jI, iG);
        }
        v(atomicReferenceArray, jI, iG, t10, i10);
        return true;
    }

    @Override // java.util.Queue
    public final T peek() {
        AtomicReferenceArray<Object> atomicReferenceArray = this.f23331g;
        long jH = h();
        int i10 = this.f23330f;
        T t10 = (T) k(atomicReferenceArray, g(jH, i10));
        return t10 == f23324j ? s(n(atomicReferenceArray), jH, i10) : t10;
    }

    @Override // java.util.Queue
    public final T poll() {
        AtomicReferenceArray<Object> atomicReferenceArray = this.f23331g;
        long jH = h();
        int i10 = this.f23330f;
        int iG = g(jH, i10);
        T t10 = (T) k(atomicReferenceArray, iG);
        boolean z10 = t10 == f23324j;
        if (t10 == null || z10) {
            if (z10) {
                return t(n(atomicReferenceArray), jH, i10);
            }
            return null;
        }
        x(atomicReferenceArray, iG, null);
        w(jH + 1);
        return t10;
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
        long j10 = j();
        while (true) {
            long jR = r();
            long j11 = j();
            if (j10 == j11) {
                return (int) (jR - j11);
            }
            j10 = j11;
        }
    }

    @Override // java.util.Collection
    public Object[] toArray() {
        throw new UnsupportedOperationException();
    }

    public boolean u(T t10, T t11) {
        AtomicReferenceArray<Object> atomicReferenceArray = this.f23329e;
        long jR = r();
        int i10 = this.f23328d;
        long j10 = 2 + jR;
        if (k(atomicReferenceArray, g(j10, i10)) == null) {
            int iG = g(jR, i10);
            x(atomicReferenceArray, iG + 1, t11);
            x(atomicReferenceArray, iG, t10);
            B(j10);
            return true;
        }
        AtomicReferenceArray<Object> atomicReferenceArray2 = new AtomicReferenceArray<>(atomicReferenceArray.length());
        this.f23329e = atomicReferenceArray2;
        int iG2 = g(jR, i10);
        x(atomicReferenceArray2, iG2 + 1, t11);
        x(atomicReferenceArray2, iG2, t10);
        y(atomicReferenceArray, atomicReferenceArray2);
        x(atomicReferenceArray, iG2, f23324j);
        B(j10);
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

    private static int d(int i10) {
        return i10;
    }
}
