package m8;

import e7.n0;
import e7.o0;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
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
        this.e = b(j3);
    }

    private long b(long j) {
        return t0.k1(j * ((long) this.b), 1000000L, this.a.c);
    }

    @Override // e7.n0
    public n0.a c(long j) {
        long jP = t0.p((((long) this.a.c) * j) / (((long) this.b) * 1000000), 0L, this.d - 1);
        long j2 = this.c + (((long) this.a.e) * jP);
        long jB = b(jP);
        o0 o0Var = new o0(jB, j2);
        if (jB >= j || jP == this.d - 1) {
            return new n0.a(o0Var);
        }
        long j3 = jP + 1;
        return new n0.a(o0Var, new o0(b(j3), this.c + (((long) this.a.e) * j3)));
    }

    @Override // e7.n0
    public boolean d() {
        return true;
    }

    @Override // e7.n0
    public long i() {
        return this.e;
    }
}
