package cc;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: compiled from: SpscAtomicArrayQueue.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class b<E> extends a<E> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Integer f23318g = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final AtomicLong f23319c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected long f23320d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final AtomicLong f23321e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final int f23322f;

    public b(int i10) {
        super(i10);
        this.f23319c = new AtomicLong();
        this.f23321e = new AtomicLong();
        this.f23322f = Math.min(i10 / 4, f23318g.intValue());
    }

    private long j() {
        return this.f23321e.get();
    }

    private long k() {
        return this.f23319c.get();
    }

    private void n(long j10) {
        this.f23321e.lazySet(j10);
    }

    private void r(long j10) {
        this.f23319c.lazySet(j10);
    }

    @Override // cc.a, java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
    public /* bridge */ /* synthetic */ void clear() {
        super.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        return k() == j();
    }

    @Override // cc.a, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public /* bridge */ /* synthetic */ Iterator iterator() {
        return super.iterator();
    }

    @Override // java.util.Queue
    public boolean offer(E e10) {
        if (e10 == null) {
            throw new NullPointerException("Null is not a valid element");
        }
        AtomicReferenceArray<E> atomicReferenceArray = this.f23316a;
        int i10 = this.f23317b;
        long j10 = this.f23319c.get();
        int iD = d(j10, i10);
        if (j10 >= this.f23320d) {
            long j11 = ((long) this.f23322f) + j10;
            if (h(atomicReferenceArray, d(j11, i10)) == null) {
                this.f23320d = j11;
            } else if (h(atomicReferenceArray, iD) != null) {
                return false;
            }
        }
        i(atomicReferenceArray, iD, e10);
        r(j10 + 1);
        return true;
    }

    @Override // java.util.Queue
    public E peek() {
        return g(a(this.f23321e.get()));
    }

    @Override // java.util.Queue
    public E poll() {
        long j10 = this.f23321e.get();
        int iA = a(j10);
        AtomicReferenceArray<E> atomicReferenceArray = this.f23316a;
        E eH = h(atomicReferenceArray, iA);
        if (eH == null) {
            return null;
        }
        i(atomicReferenceArray, iA, null);
        n(j10 + 1);
        return eH;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        long j10 = j();
        while (true) {
            long jK = k();
            long j11 = j();
            if (j10 == j11) {
                return (int) (jK - j11);
            }
            j10 = j11;
        }
    }
}
