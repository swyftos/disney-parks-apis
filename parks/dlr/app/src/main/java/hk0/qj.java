package hk0;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class qj extends m2 {
    public final s9 b;
    public final boolean c;
    public final int d;

    public qj(rl rlVar, s9 s9Var, int i) {
        super(rlVar);
        this.b = s9Var;
        this.c = false;
        this.d = i;
    }

    @Override // hk0.qo
    public final void n(rm rmVar) {
        s8 s8VarC = this.b.c();
        ((qo) this.a).k(new si(rmVar, s8VarC, this.c, this.d));
    }
}
