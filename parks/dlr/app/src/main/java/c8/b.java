package c8;

import h6.q0;
import j7.i0;
import j7.n0;
import java.math.RoundingMode;

/* JADX INFO: loaded from: classes13.dex */
final class b implements i {
    private final long a;
    private final long b;
    private final int c;
    private final i0 d;

    public b(long j, long j2, long j3) {
        this.d = new i0(new long[]{j2}, new long[]{0}, j);
        this.a = j2;
        this.b = j3;
        int i = -2147483647;
        if (j == -9223372036854775807L) {
            this.c = -2147483647;
            return;
        }
        long jM1 = q0.m1(j2 - j3, 8L, j, RoundingMode.HALF_UP);
        if (jM1 > 0 && jM1 <= 2147483647L) {
            i = (int) jM1;
        }
        this.c = i;
    }

    @Override // c8.i
    public long a() {
        return this.a;
    }

    @Override // c8.i
    public int c() {
        return this.c;
    }

    public boolean d(long j) {
        return this.d.e(j, 100000L);
    }

    public void e(long j, long j2) {
        if (d(j)) {
            return;
        }
        this.d.d(j, j2);
    }

    void f(long j) {
        this.d.f(j);
    }

    @Override // c8.i
    public long getDataEndPosition() {
        return this.b;
    }

    @Override // j7.n0
    public long getDurationUs() {
        return this.d.getDurationUs();
    }

    @Override // j7.n0
    public n0.a getSeekPoints(long j) {
        return this.d.getSeekPoints(j);
    }

    @Override // c8.i
    public long getTimeUs(long j) {
        return this.d.getTimeUs(j);
    }

    @Override // j7.n0
    public boolean isSeekable() {
        return this.d.isSeekable();
    }
}
