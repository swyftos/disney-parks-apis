package j7;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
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

        @Override // j7.b0, j7.n0
        public n0.a getSeekPoints(long j) {
            n0.a seekPoints = this.b.getSeekPoints(j);
            o0 o0Var = seekPoints.a;
            o0 o0Var2 = new o0(o0Var.a, o0Var.b + t0.this.a);
            o0 o0Var3 = seekPoints.b;
            return new n0.a(o0Var2, new o0(o0Var3.a, o0Var3.b + t0.this.a));
        }
    }

    public t0(long j, s sVar) {
        this.a = j;
        this.b = sVar;
    }

    @Override // j7.s
    public void e(n0 n0Var) {
        this.b.e(new a(n0Var, n0Var));
    }

    @Override // j7.s
    public void endTracks() {
        this.b.endTracks();
    }

    @Override // j7.s
    public u0 track(int i, int i2) {
        return this.b.track(i, i2);
    }
}
