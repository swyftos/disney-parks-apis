package rx.internal.util.unsafe;

/* JADX INFO: compiled from: SpscArrayQueue.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class s<E> extends x<E> {
    public s(int i) {
        super(i);
    }

    private long s() {
        return z.a.getLongVolatile(this, u.i);
    }

    private long t() {
        return z.a.getLongVolatile(this, y.h);
    }

    private void u(long j) {
        z.a.putOrderedLong(this, u.i, j);
    }

    private void v(long j) {
        z.a.putOrderedLong(this, y.h, j);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        return t() == s();
    }

    @Override // java.util.Queue
    public boolean offer(E e) {
        if (e == null) {
            throw new NullPointerException("null elements not allowed");
        }
        E[] eArr = this.b;
        long j = this.producerIndex;
        long jA = a(j);
        if (j(eArr, jA) != null) {
            return false;
        }
        k(eArr, jA, e);
        v(j + 1);
        return true;
    }

    @Override // java.util.Queue
    public E peek() {
        return i(a(this.consumerIndex));
    }

    @Override // java.util.Queue, rx.internal.util.unsafe.d
    public E poll() {
        long j = this.consumerIndex;
        long jA = a(j);
        E[] eArr = this.b;
        E eJ = j(eArr, jA);
        if (eJ == null) {
            return null;
        }
        k(eArr, jA, null);
        u(j + 1);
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
