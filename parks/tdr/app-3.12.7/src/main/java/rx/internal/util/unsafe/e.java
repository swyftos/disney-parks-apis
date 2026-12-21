package rx.internal.util.unsafe;

/* JADX INFO: compiled from: MpmcArrayQueue.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public class e<E> extends f<E> {
    public e(int i10) {
        super(Math.max(2, i10));
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        return y() == w();
    }

    @Override // java.util.Queue
    public boolean offer(E e10) {
        long j10;
        long[] jArr;
        e<E> eVar = this;
        if (e10 == null) {
            throw new NullPointerException("Null is not a valid element");
        }
        long j11 = 1;
        long j12 = eVar.f51259a + 1;
        long[] jArr2 = eVar.f51263f;
        long j13 = Long.MAX_VALUE;
        while (true) {
            long jW = eVar.w();
            long j14 = j12;
            long jS = eVar.s(jW);
            long jT = eVar.t(jArr2, jS) - jW;
            if (jT == 0) {
                j10 = j11;
                long j15 = jW + j10;
                if (eVar.v(jW, j15)) {
                    eVar.n(eVar.a(jW), e10);
                    eVar.u(jArr2, jS, j15);
                    return true;
                }
                jArr = jArr2;
            } else {
                j10 = j11;
                jArr = jArr2;
                if (jT < 0) {
                    long j16 = jW - j14;
                    if (j16 <= j13) {
                        long jY = y();
                        if (j16 <= jY) {
                            return false;
                        }
                        j13 = jY;
                    } else {
                        continue;
                    }
                } else {
                    continue;
                }
            }
            jArr2 = jArr;
            j12 = j14;
            j11 = j10;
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
        long[] jArr = eVar.f51263f;
        long jW = -1;
        while (true) {
            long jY = eVar.y();
            long j10 = jW;
            long jS = eVar.s(jY);
            long j11 = jY + 1;
            long jT = eVar.t(jArr, jS) - j11;
            if (jT != 0) {
                if (jT < 0 && jY >= j10) {
                    jW = w();
                    if (jY == jW) {
                        return null;
                    }
                }
                eVar = this;
            } else if (eVar.x(jY, j11)) {
                long jA = eVar.a(jY);
                E eG = eVar.g(jA);
                eVar.n(jA, null);
                eVar.u(jArr, jS, jY + eVar.f51259a + 1);
                return eG;
            }
            jW = j10;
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
