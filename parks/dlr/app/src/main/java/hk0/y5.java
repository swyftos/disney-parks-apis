package hk0;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class y5 implements rm, p4 {
    public final rm a;
    public final ee b;
    public final ee c;
    public final p5 d;
    public final p5 e;
    public p4 f;
    public boolean g;

    public y5(rm rmVar, ee eeVar, ee eeVar2, p5 p5Var, p5 p5Var2) {
        this.a = rmVar;
        this.b = eeVar;
        this.c = eeVar2;
        this.d = p5Var;
        this.e = p5Var2;
    }

    @Override // hk0.rm
    public final void a(p4 p4Var) {
        if (d9.a(this.f, p4Var)) {
            this.f = p4Var;
            this.a.a(this);
        }
    }

    @Override // hk0.p4
    public final void b() {
        this.f.b();
    }

    @Override // hk0.rm
    public final void onComplete() {
        if (this.g) {
            return;
        }
        try {
            this.d.run();
            this.g = true;
            this.a.onComplete();
            try {
                this.e.run();
            } catch (Throwable th) {
                gd.a(th);
                w.f(th);
            }
        } catch (Throwable th2) {
            gd.a(th2);
            onError(th2);
        }
    }

    @Override // hk0.rm
    public final void onError(Throwable th) {
        if (this.g) {
            w.f(th);
            return;
        }
        this.g = true;
        try {
            this.c.accept(th);
        } catch (Throwable th2) {
            gd.a(th2);
            th = new e8(th, th2);
        }
        this.a.onError(th);
        try {
            this.e.run();
        } catch (Throwable th3) {
            gd.a(th3);
            w.f(th3);
        }
    }

    @Override // hk0.rm
    public final void onNext(Object obj) {
        if (this.g) {
            return;
        }
        try {
            this.b.accept(obj);
            this.a.onNext(obj);
        } catch (Throwable th) {
            gd.a(th);
            this.f.b();
            onError(th);
        }
    }
}
