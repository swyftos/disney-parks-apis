package am0;

/* JADX INFO: loaded from: classes31.dex */
public final class za implements t7 {
    public final ck a;

    public za(ck ckVar) {
        this.a = ckVar;
    }

    @Override // am0.t7, am0.ck
    public final void a(p4 p4Var) {
        this.a.a(p4Var);
    }

    @Override // am0.t7, am0.ck
    public final void onError(Throwable th) {
        this.a.onError(th);
    }

    @Override // am0.t7
    public final void a(Object obj) {
        this.a.onComplete();
    }
}
