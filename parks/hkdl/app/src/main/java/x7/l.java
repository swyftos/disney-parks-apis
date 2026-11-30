package x7;

import com.google.common.base.p;
import e7.j0;
import e7.n0;
import e7.o0;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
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

    public static l b(k kVar, long j) {
        long jA = kVar.a();
        if (jA == -9223372036854775807L) {
            return null;
        }
        j0.a aVar = kVar.a;
        return new l(j, aVar.c, jA, aVar.f, kVar.c, kVar.g);
    }

    private long j(int i) {
        return (this.c * ((long) i)) / 100;
    }

    @Override // x7.i
    public long a(long j) {
        long j2 = j - this.a;
        if (!d() || j2 <= this.b) {
            return 0L;
        }
        long[] jArr = (long[]) p.s(this.g);
        double d = (j2 * 256.0d) / this.e;
        int iH = t0.h(jArr, (long) d, true, true);
        long j3 = j(iH);
        long j4 = jArr[iH];
        int i = iH + 1;
        long j5 = j(i);
        long j10 = iH == 99 ? 256L : jArr[i];
        return j3 + Math.round((j4 == j10 ? 0.0d : (d - j4) / (j10 - j4)) * (j5 - j3));
    }

    @Override // e7.n0
    public n0.a c(long j) {
        if (!d()) {
            return new n0.a(new o0(0L, this.a + ((long) this.b)));
        }
        long jP = t0.p(j, 0L, this.c);
        double d = (jP * 100.0d) / this.c;
        double d2 = 0.0d;
        if (d > 0.0d) {
            if (d >= 100.0d) {
                d2 = 256.0d;
            } else {
                int i = (int) d;
                long[] jArr = (long[]) p.s(this.g);
                double d3 = jArr[i];
                d2 = d3 + ((d - ((double) i)) * ((i == 99 ? 256.0d : jArr[i + 1]) - d3));
            }
        }
        return new n0.a(new o0(jP, this.a + t0.p(Math.round((d2 / 256.0d) * this.e), this.b, this.e - 1)));
    }

    @Override // e7.n0
    public boolean d() {
        return this.g != null;
    }

    @Override // x7.i
    public long e() {
        return this.a + ((long) this.b);
    }

    @Override // x7.i
    public long g() {
        return this.f;
    }

    @Override // x7.i
    public int h() {
        return this.d;
    }

    @Override // e7.n0
    public long i() {
        return this.c;
    }
}
