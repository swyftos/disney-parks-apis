package hk0;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class n5 extends o0 implements t7, ck {
    public final ee d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n5(f8 f8Var, p5 p5Var, i iVar) {
        super(f8Var, p5Var, iVar);
        q5 q5Var = ec.c;
        this.d = q5Var;
    }

    @Override // hk0.t7
    public final void a(Object obj) {
        Object obj2 = get();
        d9 d9Var = d9.DISPOSED;
        if (obj2 != d9Var) {
            lazySet(d9Var);
            try {
                this.d.accept(obj);
            } catch (Throwable th) {
                gd.a(th);
                w.f(th);
            }
        }
        f8 f8Var = (f8) this.a.getAndSet(null);
        if (f8Var != null) {
            f8Var.c(this);
        }
    }
}
