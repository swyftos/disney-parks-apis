package am0;

/* JADX INFO: loaded from: classes31.dex */
public final class nb extends ak {
    public final x1 e;

    public nb(rm rmVar, x1 x1Var) {
        super(rmVar);
        this.e = x1Var;
    }

    @Override // am0.a1
    public final Object d() {
        Object objD;
        do {
            objD = this.c.d();
            if (objD == null) {
                break;
            }
        } while (!this.e.a(objD));
        return objD;
    }

    @Override // am0.rm
    public final void onNext(Object obj) {
        try {
            if (this.e.a(obj)) {
                this.a.onNext(obj);
            }
        } catch (Throwable th) {
            gd.a(th);
            this.b.b();
            onError(th);
        }
    }
}
