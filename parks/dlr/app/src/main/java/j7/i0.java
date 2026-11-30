package j7;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class i0 implements n0 {
    private final h6.u a;
    private final h6.u b;
    private long c;

    public i0(long[] jArr, long[] jArr2, long j) {
        com.google.common.base.s.d(jArr.length == jArr2.length);
        int length = jArr2.length;
        if (length <= 0 || jArr2[0] <= 0) {
            this.a = new h6.u(length);
            this.b = new h6.u(length);
        } else {
            int i = length + 1;
            h6.u uVar = new h6.u(i);
            this.a = uVar;
            h6.u uVar2 = new h6.u(i);
            this.b = uVar2;
            uVar.a(0L);
            uVar2.a(0L);
        }
        this.a.b(jArr);
        this.b.b(jArr2);
        this.c = j;
    }

    public void d(long j, long j2) {
        if (this.b.d() == 0 && j > 0) {
            this.a.a(0L);
            this.b.a(0L);
        }
        this.a.a(j2);
        this.b.a(j);
    }

    public boolean e(long j, long j2) {
        if (this.b.d() == 0) {
            return false;
        }
        h6.u uVar = this.b;
        return j - uVar.c(uVar.d() - 1) < j2;
    }

    public void f(long j) {
        this.c = j;
    }

    @Override // j7.n0
    public long getDurationUs() {
        return this.c;
    }

    @Override // j7.n0
    public n0.a getSeekPoints(long j) {
        if (this.b.d() == 0) {
            return new n0.a(o0.c);
        }
        int iE = h6.q0.e(this.b, j, true, true);
        o0 o0Var = new o0(this.b.c(iE), this.a.c(iE));
        if (o0Var.a == j || iE == this.b.d() - 1) {
            return new n0.a(o0Var);
        }
        int i = iE + 1;
        return new n0.a(o0Var, new o0(this.b.c(i), this.a.c(i)));
    }

    public long getTimeUs(long j) {
        if (this.b.d() == 0) {
            return -9223372036854775807L;
        }
        return this.b.c(h6.q0.e(this.a, j, true, true));
    }

    @Override // j7.n0
    public boolean isSeekable() {
        return this.b.d() > 0;
    }
}
