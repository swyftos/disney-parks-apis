package c8;

import com.google.common.base.s;
import h6.q0;
import j7.j0;
import j7.n0;
import j7.o0;

/* JADX INFO: loaded from: classes13.dex */
final class l implements i {
    private final long a;
    private final int b;
    private final long c;
    private final int d;
    private final long e;
    private final long f;
    private final long[] g;

    private l(long j, int i, long j2, int i2, long j3, long[] jArr) {
        this.a = j;
        this.b = i;
        this.c = j2;
        this.d = i2;
        this.e = j3;
        this.g = jArr;
        this.f = j3 != -1 ? j + j3 : -1L;
    }

    public static l d(k kVar, long j) {
        long jA = kVar.a();
        if (jA == -9223372036854775807L) {
            return null;
        }
        j0.a aVar = kVar.a;
        return new l(j, aVar.c, jA, aVar.f, kVar.c, kVar.g);
    }

    private long e(int i) {
        return (this.c * ((long) i)) / 100;
    }

    @Override // c8.i
    public long a() {
        return this.a + ((long) this.b);
    }

    @Override // c8.i
    public int c() {
        return this.d;
    }

    @Override // c8.i
    public long getDataEndPosition() {
        return this.f;
    }

    @Override // j7.n0
    public long getDurationUs() {
        return this.c;
    }

    @Override // j7.n0
    public n0.a getSeekPoints(long j) {
        if (!isSeekable()) {
            return new n0.a(new o0(0L, this.a + ((long) this.b)));
        }
        long jP = q0.p(j, 0L, this.c);
        double d = (jP * 100.0d) / this.c;
        double d2 = 0.0d;
        if (d > 0.0d) {
            if (d >= 100.0d) {
                d2 = 256.0d;
            } else {
                int i = (int) d;
                long[] jArr = (long[]) s.s(this.g);
                double d3 = jArr[i];
                d2 = d3 + ((d - ((double) i)) * ((i == 99 ? 256.0d : jArr[i + 1]) - d3));
            }
        }
        return new n0.a(new o0(jP, this.a + q0.p(Math.round((d2 / 256.0d) * this.e), this.b, this.e - 1)));
    }

    @Override // c8.i
    public long getTimeUs(long j) {
        long j2 = j - this.a;
        if (!isSeekable() || j2 <= this.b) {
            return 0L;
        }
        long[] jArr = (long[]) s.s(this.g);
        double d = (j2 * 256.0d) / this.e;
        int iH = q0.h(jArr, (long) d, true, true);
        long jE = e(iH);
        long j3 = jArr[iH];
        int i = iH + 1;
        long jE2 = e(i);
        long j4 = iH == 99 ? 256L : jArr[i];
        return jE + Math.round((j3 == j4 ? 0.0d : (d - j3) / (j4 - j3)) * (jE2 - jE));
    }

    @Override // j7.n0
    public boolean isSeekable() {
        return this.g != null;
    }
}
