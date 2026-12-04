package rx.internal.util.unsafe;

/* JADX INFO: compiled from: MpmcArrayQueue.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public class e<E> extends f<E> {
    public e(int i) {
        super(Math.max(2, i));
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        return y() == w();
    }

    @Override // java.util.Queue
    public boolean offer(E e) {
        long j;
        long[] jArr;
        e<E> eVar = this;
        if (e == null) {
            throw new NullPointerException("Null is not a valid element");
        }
        long j2 = 1;
        long j3 = eVar.a + 1;
        long[] jArr2 = eVar.f;
        long j4 = Long.MAX_VALUE;
        while (true) {
            long jW = eVar.w();
            long j5 = j3;
            long jS = eVar.s(jW);
            long jT = eVar.t(jArr2, jS) - jW;
            if (jT == 0) {
                j = j2;
                long j6 = jW + j;
                if (eVar.v(jW, j6)) {
                    eVar.n(eVar.a(jW), e);
                    eVar.u(jArr2, jS, j6);
                    return true;
                }
                jArr = jArr2;
            } else {
                j = j2;
                jArr = jArr2;
                if (jT < 0) {
                    long j7 = jW - j5;
                    if (j7 <= j4) {
                        long jY = y();
                        if (j7 <= jY) {
                            return false;
                        }
                        j4 = jY;
                    } else {
                        continue;
                    }
                } else {
                    continue;
                }
            }
            jArr2 = jArr;
            j3 = j5;
            j2 = j;
            eVar = this;
        }
    }

    @Override // java.util.Queue
    public E peek() {
        long jY;
        E eG;
        do {
            jY = y();
            eG = g(a(jY));
            if (eG != null) {
                break;
            }
        } while (jY != w());
        return eG;
    }

    @Override // java.util.Queue, rx.internal.util.unsafe.d
    public E poll() {
        e<E> eVar = this;
        long[] jArr = eVar.f;
        long jW = -1;
        while (true) {
            long jY = eVar.y();
            long j = jW;
            long jS = eVar.s(jY);
            long j2 = jY + 1;
            long jT = eVar.t(jArr, jS) - j2;
            if (jT != 0) {
                if (jT < 0 && jY >= j) {
                    jW = w();
                    if (jY == jW) {
                        return null;
                    }
                }
                eVar = this;
            } else if (eVar.x(jY, j2)) {
                long jA = eVar.a(jY);
                E eG = eVar.g(jA);
                eVar.n(jA, null);
                eVar.u(jArr, jS, jY + eVar.a + 1);
                return eG;
            }
            jW = j;
            eVar = this;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        long jY = y();
        while (true) {
            long jW = w();
            long jY2 = y();
            if (jY == jY2) {
                return (int) (jW - jY2);
            }
            jY = jY2;
        }
    }
}
