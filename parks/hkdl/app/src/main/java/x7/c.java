package x7;

import android.util.Pair;
import e7.n0;
import e7.o0;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class c implements i {
    private final long[] a;
    private final long[] b;
    private final long c;

    private c(long[] jArr, long[] jArr2, long j) {
        this.a = jArr;
        this.b = jArr2;
        this.c = j == -9223372036854775807L ? t0.U0(jArr2[jArr2.length - 1]) : j;
    }

    public static c b(long j, s7.l lVar, long j2) {
        int length = lVar.e.length;
        int i = length + 1;
        long[] jArr = new long[i];
        long[] jArr2 = new long[i];
        jArr[0] = j;
        long j3 = 0;
        jArr2[0] = 0;
        for (int i2 = 1; i2 <= length; i2++) {
            int i3 = i2 - 1;
            j += (long) (lVar.c + lVar.e[i3]);
            j3 += (long) (lVar.d + lVar.f[i3]);
            jArr[i2] = j;
            jArr2[i2] = j3;
        }
        return new c(jArr, jArr2, j2);
    }

    private static Pair<Long, Long> j(long j, long[] jArr, long[] jArr2) {
        int iH = t0.h(jArr, j, true, true);
        long j2 = jArr[iH];
        long j3 = jArr2[iH];
        int i = iH + 1;
        if (i == jArr.length) {
            return Pair.create(Long.valueOf(j2), Long.valueOf(j3));
        }
        long j4 = jArr[i];
        return Pair.create(Long.valueOf(j), Long.valueOf(((long) ((j4 == j2 ? 0.0d : (j - j2) / (j4 - j2)) * (jArr2[i] - j3))) + j3));
    }

    @Override // x7.i
    public long a(long j) {
        return t0.U0(((Long) j(j, this.a, this.b).second).longValue());
    }

    @Override // e7.n0
    public n0.a c(long j) {
        Pair<Long, Long> pairJ = j(t0.F1(t0.p(j, 0L, this.c)), this.b, this.a);
        return new n0.a(new o0(t0.U0(((Long) pairJ.first).longValue()), ((Long) pairJ.second).longValue()));
    }

    @Override // e7.n0
    public boolean d() {
        return true;
    }

    @Override // x7.i
    public long e() {
        return 0L;
    }

    @Override // x7.i
    public long g() {
        return -1L;
    }

    @Override // x7.i
    public int h() {
        return -2147483647;
    }

    @Override // e7.n0
    public long i() {
        return this.c;
    }
}
