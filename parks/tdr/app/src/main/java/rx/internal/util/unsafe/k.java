package rx.internal.util.unsafe;

/* JADX INFO: compiled from: SpmcArrayQueue.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class k<E> extends o<E> {
    public k(int i) {
        super(i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        return v() == s();
    }

    @Override // java.util.Queue
    public boolean offer(E e) {
        if (e == null) {
            throw new NullPointerException("Null is not a valid element");
        }
        E[] eArr = this.b;
        long j = this.a;
        long jS = s();
        long jA = a(jS);
        if (j(eArr, jA) != null) {
            if (jS - v() > j) {
                return false;
            }
            while (j(eArr, jA) != null) {
            }
        }
        r(eArr, jA, e);
        t(jS + 1);
        return true;
    }

    @Override // java.util.Queue
    public E peek() {
        E eI;
        long jW = w();
        do {
            long jV = v();
            if (jV >= jW) {
                long jS = s();
                if (jV >= jS) {
                    return null;
                }
                x(jS);
            }
            eI = i(a(jV));
        } while (eI == null);
        return eI;
    }

    @Override // java.util.Queue, rx.internal.util.unsafe.d
    public E poll() {
        long jV;
        long jW = w();
        do {
            jV = v();
            if (jV >= jW) {
                long jS = s();
                if (jV >= jS) {
                    return null;
                }
                x(jS);
            }
        } while (!u(jV, 1 + jV));
        long jA = a(jV);
        E[] eArr = this.b;
        E eH = h(eArr, jA);
        k(eArr, jA, null);
        return eH;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        long jV = v();
        while (true) {
            long jS = s();
            long jV2 = v();
            if (jV == jV2) {
                return (int) (jS - jV2);
            }
            jV = jV2;
        }
    }
}
