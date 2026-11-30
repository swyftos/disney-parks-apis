package j7;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class y implements n0 {
    private final z a;
    private final long b;

    public y(z zVar, long j) {
        this.a = zVar;
        this.b = j;
    }

    private o0 d(long j, long j2) {
        return new o0((j * 1000000) / ((long) this.a.e), this.b + j2);
    }

    @Override // j7.n0
    public long getDurationUs() {
        return this.a.f();
    }

    @Override // j7.n0
    public n0.a getSeekPoints(long j) {
        com.google.common.base.s.s(this.a.k);
        z zVar = this.a;
        z.a aVar = zVar.k;
        long[] jArr = aVar.a;
        long[] jArr2 = aVar.b;
        int iH = h6.q0.h(jArr, zVar.i(j), true, false);
        o0 o0VarD = d(iH == -1 ? 0L : jArr[iH], iH != -1 ? jArr2[iH] : 0L);
        if (o0VarD.a == j || iH == jArr.length - 1) {
            return new n0.a(o0VarD);
        }
        int i = iH + 1;
        return new n0.a(o0VarD, d(jArr[i], jArr2[i]));
    }

    @Override // j7.n0
    public boolean isSeekable() {
        return true;
    }
}
