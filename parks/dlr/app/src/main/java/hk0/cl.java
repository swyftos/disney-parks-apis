package hk0;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class cl implements ck {
    public final ck a;
    public final /* synthetic */ fm b;

    public cl(fm fmVar, ck ckVar) {
        this.b = fmVar;
        this.a = ckVar;
    }

    @Override // hk0.ck
    public final void a(p4 p4Var) {
        this.a.a(p4Var);
    }

    @Override // hk0.ck
    public final void onComplete() {
        this.a.onComplete();
    }

    @Override // hk0.ck
    public final void onError(Throwable th) {
        try {
            boolean zA = this.b.b.a(th);
            ck ckVar = this.a;
            if (zA) {
                ckVar.onComplete();
            } else {
                ckVar.onError(th);
            }
        } catch (Throwable th2) {
            gd.a(th2);
            this.a.onError(new e8(th, th2));
        }
    }
}
