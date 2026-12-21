package rx.internal.util.unsafe;

/* JADX INFO: compiled from: SpscArrayQueue.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class s<E> extends x<E> {
    public s(int i10) {
        super(i10);
    }

    private long s() {
        return z.f51273a.getLongVolatile(this, u.f51271i);
    }

    private long t() {
        return z.f51273a.getLongVolatile(this, y.f51272h);
    }

    private void u(long j10) {
        z.f51273a.putOrderedLong(this, u.f51271i, j10);
    }

    private void v(long j10) {
        z.f51273a.putOrderedLong(this, y.f51272h, j10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        return t() == s();
    }

    @Override // java.util.Queue
    public boolean offer(E e10) {
        if (e10 == null) {
            throw new NullPointerException("null elements not allowed");
        }
        E[] eArr = this.f51260b;
        long j10 = this.producerIndex;
        long jA = a(j10);
        if (j(eArr, jA) != null) {
            return false;
        }
        k(eArr, jA, e10);
        v(j10 + 1);
        return true;
    }

    @Override // java.util.Queue
    public E peek() {
        return i(a(this.consumerIndex));
    }

    @Override // java.util.Queue, rx.internal.util.unsafe.d
    public E poll() {
        long j10 = this.consumerIndex;
        long jA = a(j10);
        E[] eArr = this.f51260b;
        E eJ = j(eArr, jA);
        if (eJ == null) {
            return null;
        }
        k(eArr, jA, null);
        u(j10 + 1);
        return eJ;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        long jS = s();
        while (true) {
            long jT = t();
            long jS2 = s();
            if (jS == jS2) {
                return (int) (jT - jS2);
            }
            jS = jS2;
        }
    }
}
