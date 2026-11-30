package e7;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class i0 implements n0 {
    private final z5.w a;
    private final z5.w b;
    private long c;

    public i0(long[] jArr, long[] jArr2, long j) {
        com.google.common.base.p.d(jArr.length == jArr2.length);
        int length = jArr2.length;
        if (length <= 0 || jArr2[0] <= 0) {
            this.a = new z5.w(length);
            this.b = new z5.w(length);
        } else {
            int i = length + 1;
            z5.w wVar = new z5.w(i);
            this.a = wVar;
            z5.w wVar2 = new z5.w(i);
            this.b = wVar2;
            wVar.a(0L);
            wVar2.a(0L);
        }
        this.a.b(jArr);
        this.b.b(jArr2);
        this.c = j;
    }

    public long a(long j) {
        if (this.b.d() == 0) {
            return -9223372036854775807L;
        }
        return this.b.c(z5.t0.f(this.a, j, true, true));
    }

    public void b(long j, long j2) {
        if (this.b.d() == 0 && j > 0) {
            this.a.a(0L);
            this.b.a(0L);
        }
        this.a.a(j2);
        this.b.a(j);
    }

    @Override // e7.n0
    public n0.a c(long j) {
        if (this.b.d() == 0) {
            return new n0.a(o0.c);
        }
        int iF = z5.t0.f(this.b, j, true, true);
        o0 o0Var = new o0(this.b.c(iF), this.a.c(iF));
        if (o0Var.a == j || iF == this.b.d() - 1) {
            return new n0.a(o0Var);
        }
        int i = iF + 1;
        return new n0.a(o0Var, new o0(this.b.c(i), this.a.c(i)));
    }

    @Override // e7.n0
    public boolean d() {
        return this.b.d() > 0;
    }

    @Override // e7.n0
    public long i() {
        return this.c;
    }

    public boolean j(long j, long j2) {
        if (this.b.d() == 0) {
            return false;
        }
        z5.w wVar = this.b;
        return j - wVar.c(wVar.d() - 1) < j2;
    }

    public void k(long j) {
        this.c = j;
    }
}
