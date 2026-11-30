package am0;

/* JADX INFO: loaded from: classes31.dex */
public final class j6 extends g {
    public final p5 a;

    public j6(p5 p5Var) {
        this.a = p5Var;
    }

    @Override // am0.g
    public final void n(ck ckVar) {
        qn qnVarA = p4.a();
        ckVar.a(qnVarA);
        if (qnVarA.c()) {
            return;
        }
        try {
            this.a.run();
            if (qnVarA.c()) {
                return;
            }
            ckVar.onComplete();
        } catch (Throwable th) {
            gd.a(th);
            if (qnVarA.c()) {
                w.f(th);
            } else {
                ckVar.onError(th);
            }
        }
    }
}
