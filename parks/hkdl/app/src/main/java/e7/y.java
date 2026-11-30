package e7;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class y implements n0 {
    private final z a;
    private final long b;

    public y(z zVar, long j) {
        this.a = zVar;
        this.b = j;
    }

    private o0 b(long j, long j2) {
        return new o0((j * 1000000) / ((long) this.a.e), this.b + j2);
    }

    @Override // e7.n0
    public n0.a c(long j) {
        com.google.common.base.p.s(this.a.k);
        z zVar = this.a;
        z.a aVar = zVar.k;
        long[] jArr = aVar.a;
        long[] jArr2 = aVar.b;
        int iH = z5.t0.h(jArr, zVar.i(j), true, false);
        o0 o0VarB = b(iH == -1 ? 0L : jArr[iH], iH != -1 ? jArr2[iH] : 0L);
        if (o0VarB.a == j || iH == jArr.length - 1) {
            return new n0.a(o0VarB);
        }
        int i = iH + 1;
        return new n0.a(o0VarB, b(jArr[i], jArr2[i]));
    }

    @Override // e7.n0
    public boolean d() {
        return true;
    }

    @Override // e7.n0
    public long i() {
        return this.a.f();
    }
}
