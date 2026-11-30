package r8;

import h6.q0;
import j7.n0;
import j7.o0;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
final class e implements n0 {
    private final c a;
    private final int b;
    private final long c;
    private final long d;
    private final long e;

    public e(c cVar, int i, long j, long j2) {
        this.a = cVar;
        this.b = i;
        this.c = j;
        long j3 = (j2 - j) / ((long) cVar.e);
        this.d = j3;
        this.e = d(j3);
    }

    private long d(long j) {
        return q0.j1(j * ((long) this.b), 1000000L, this.a.c);
    }

    @Override // j7.n0
    public long getDurationUs() {
        return this.e;
    }

    @Override // j7.n0
    public n0.a getSeekPoints(long j) {
        long jP = q0.p((((long) this.a.c) * j) / (((long) this.b) * 1000000), 0L, this.d - 1);
        long j2 = this.c + (((long) this.a.e) * jP);
        long jD = d(jP);
        o0 o0Var = new o0(jD, j2);
        if (jD >= j || jP == this.d - 1) {
            return new n0.a(o0Var);
        }
        long j3 = jP + 1;
        return new n0.a(o0Var, new o0(d(j3), this.c + (((long) this.a.e) * j3)));
    }

    @Override // j7.n0
    public boolean isSeekable() {
        return true;
    }
}
