package c8;

import android.util.Pair;
import h6.q0;
import j7.n0;
import j7.o0;

/* JADX INFO: loaded from: classes13.dex */
final class c implements i {
    private final long[] a;
    private final long[] b;
    private final long c;

    private c(long[] jArr, long[] jArr2, long j) {
        this.a = jArr;
        this.b = jArr2;
        this.c = j == -9223372036854775807L ? q0.U0(jArr2[jArr2.length - 1]) : j;
    }

    public static c d(long j, x7.l lVar, long j2) {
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

    private static Pair<Long, Long> e(long j, long[] jArr, long[] jArr2) {
        int iH = q0.h(jArr, j, true, true);
        long j2 = jArr[iH];
        long j3 = jArr2[iH];
        int i = iH + 1;
        if (i == jArr.length) {
            return Pair.create(Long.valueOf(j2), Long.valueOf(j3));
        }
        long j4 = jArr[i];
        return Pair.create(Long.valueOf(j), Long.valueOf(((long) ((j4 == j2 ? 0.0d : (j - j2) / (j4 - j2)) * (jArr2[i] - j3))) + j3));
    }

    @Override // c8.i
    public long a() {
        return 0L;
    }

    @Override // c8.i
    public int c() {
        return -2147483647;
    }

    @Override // c8.i
    public long getDataEndPosition() {
        return -1L;
    }

    @Override // j7.n0
    public long getDurationUs() {
        return this.c;
    }

    @Override // j7.n0
    public n0.a getSeekPoints(long j) {
        Pair<Long, Long> pairE = e(q0.A1(q0.p(j, 0L, this.c)), this.b, this.a);
        return new n0.a(new o0(q0.U0(((Long) pairE.first).longValue()), ((Long) pairE.second).longValue()));
    }

    @Override // c8.i
    public long getTimeUs(long j) {
        return q0.U0(((Long) e(j, this.a, this.b).second).longValue());
    }

    @Override // j7.n0
    public boolean isSeekable() {
        return true;
    }
}
