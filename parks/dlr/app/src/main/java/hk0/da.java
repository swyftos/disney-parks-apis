package hk0;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class da implements rm, p4 {
    public final rm a;
    public final ee b;
    public final p5 c;
    public p4 d;

    public da(rm rmVar, ee eeVar, p5 p5Var) {
        this.a = rmVar;
        this.b = eeVar;
        this.c = p5Var;
    }

    @Override // hk0.rm
    public final void a(p4 p4Var) {
        try {
            this.b.accept(p4Var);
            if (d9.a(this.d, p4Var)) {
                this.d = p4Var;
                this.a.a(this);
            }
        } catch (Throwable th) {
            gd.a(th);
            p4Var.b();
            this.d = d9.DISPOSED;
            rm rmVar = this.a;
            rmVar.a(ek.INSTANCE);
            rmVar.onError(th);
        }
    }

    @Override // hk0.p4
    public final void b() {
        p4 p4Var = this.d;
        d9 d9Var = d9.DISPOSED;
        if (p4Var != d9Var) {
            this.d = d9Var;
            try {
                this.c.run();
            } catch (Throwable th) {
                gd.a(th);
                w.f(th);
            }
            p4Var.b();
        }
    }

    @Override // hk0.rm
    public final void onComplete() {
        p4 p4Var = this.d;
        d9 d9Var = d9.DISPOSED;
        if (p4Var != d9Var) {
            this.d = d9Var;
            this.a.onComplete();
        }
    }

    @Override // hk0.rm
    public final void onError(Throwable th) {
        p4 p4Var = this.d;
        d9 d9Var = d9.DISPOSED;
        if (p4Var == d9Var) {
            w.f(th);
        } else {
            this.d = d9Var;
            this.a.onError(th);
        }
    }

    @Override // hk0.rm
    public final void onNext(Object obj) {
        this.a.onNext(obj);
    }
}
