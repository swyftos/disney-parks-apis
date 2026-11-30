package e7;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class t0 implements s {
    private final long a;
    private final s b;

    class a extends b0 {
        final /* synthetic */ n0 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(n0 n0Var, n0 n0Var2) {
            super(n0Var);
            this.b = n0Var2;
        }

        @Override // e7.b0, e7.n0
        public n0.a c(long j) {
            n0.a aVarC = this.b.c(j);
            o0 o0Var = aVarC.a;
            o0 o0Var2 = new o0(o0Var.a, o0Var.b + t0.this.a);
            o0 o0Var3 = aVarC.b;
            return new n0.a(o0Var2, new o0(o0Var3.a, o0Var3.b + t0.this.a));
        }
    }

    public t0(long j, s sVar) {
        this.a = j;
        this.b = sVar;
    }

    @Override // e7.s
    public u0 d(int i, int i2) {
        return this.b.d(i, i2);
    }

    @Override // e7.s
    public void k(n0 n0Var) {
        this.b.k(new a(n0Var, n0Var));
    }

    @Override // e7.s
    public void p() {
        this.b.p();
    }
}
