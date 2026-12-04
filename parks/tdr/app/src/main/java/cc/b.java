package cc;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: compiled from: SpscAtomicArrayQueue.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class b<E> extends a<E> {
    private static final Integer g = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096);
    final AtomicLong c;
    protected long d;
    final AtomicLong e;
    final int f;

    public b(int i) {
        super(i);
        this.c = new AtomicLong();
        this.e = new AtomicLong();
        this.f = Math.min(i / 4, g.intValue());
    }

    private long j() {
        return this.e.get();
    }

    private long k() {
        return this.c.get();
    }

    private void n(long j) {
        this.e.lazySet(j);
    }

    private void r(long j) {
        this.c.lazySet(j);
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
    public boolean offer(E e) {
        if (e == null) {
            throw new NullPointerException("Null is not a valid element");
        }
        AtomicReferenceArray<E> atomicReferenceArray = this.a;
        int i = this.b;
        long j = this.c.get();
        int iD = d(j, i);
        if (j >= this.d) {
            long j2 = ((long) this.f) + j;
            if (h(atomicReferenceArray, d(j2, i)) == null) {
                this.d = j2;
            } else if (h(atomicReferenceArray, iD) != null) {
                return false;
            }
        }
        i(atomicReferenceArray, iD, e);
        r(j + 1);
        return true;
    }

    @Override // java.util.Queue
    public E peek() {
        return g(a(this.e.get()));
    }

    @Override // java.util.Queue
    public E poll() {
        long j = this.e.get();
        int iA = a(j);
        AtomicReferenceArray<E> atomicReferenceArray = this.a;
        E eH = h(atomicReferenceArray, iA);
        if (eH == null) {
            return null;
        }
        i(atomicReferenceArray, iA, null);
        n(j + 1);
        return eH;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        long j = j();
        while (true) {
            long jK = k();
            long j2 = j();
            if (j == j2) {
                return (int) (jK - j2);
            }
            j = j2;
        }
    }
}
