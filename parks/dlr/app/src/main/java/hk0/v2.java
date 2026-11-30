package hk0;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class v2 extends qo {
    public final rk a;

    public v2(rk rkVar) {
        this.a = rkVar;
    }

    @Override // hk0.qo
    public final void n(rm rmVar) {
        w1 w1Var = new w1(rmVar);
        rmVar.a(w1Var);
        try {
            this.a.a(w1Var);
        } catch (Throwable th) {
            gd.a(th);
            w1Var.a(th);
        }
    }
}
