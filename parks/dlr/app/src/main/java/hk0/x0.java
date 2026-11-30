package hk0;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class x0 extends g {
    public final qo a;
    public final k3 b;
    public final ea c;
    public final int d = 2;

    public x0(qo qoVar, k3 k3Var, ea eaVar) {
        this.a = qoVar;
        this.b = k3Var;
        this.c = eaVar;
    }

    @Override // hk0.g
    public final void n(ck ckVar) {
        if (z3.a(this.a, this.b, ckVar)) {
            return;
        }
        this.a.k(new u(ckVar, this.b, this.c, this.d));
    }
}
