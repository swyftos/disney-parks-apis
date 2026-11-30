package x7;

import e7.i0;
import e7.n0;
import java.math.RoundingMode;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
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
        long jN1 = t0.n1(j2 - j3, 8L, j, RoundingMode.HALF_UP);
        if (jN1 > 0 && jN1 <= 2147483647L) {
            i = (int) jN1;
        }
        this.c = i;
    }

    @Override // x7.i
    public long a(long j) {
        return this.d.a(j);
    }

    public boolean b(long j) {
        return this.d.j(j, 100000L);
    }

    @Override // e7.n0
    public n0.a c(long j) {
        return this.d.c(j);
    }

    @Override // e7.n0
    public boolean d() {
        return this.d.d();
    }

    @Override // x7.i
    public long e() {
        return this.a;
    }

    @Override // x7.i
    public long g() {
        return this.b;
    }

    @Override // x7.i
    public int h() {
        return this.c;
    }

    @Override // e7.n0
    public long i() {
        return this.d.i();
    }

    public void j(long j, long j2) {
        if (b(j)) {
            return;
        }
        this.d.b(j, j2);
    }

    void k(long j) {
        this.d.k(j);
    }
}
