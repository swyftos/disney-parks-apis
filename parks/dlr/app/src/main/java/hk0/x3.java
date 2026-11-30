package hk0;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class x3 extends al implements rm {
    public final rm a;
    public final p5 b;
    public p4 c;
    public r9 d;

    public x3(rm rmVar, p5 p5Var) {
        this.a = rmVar;
        this.b = p5Var;
    }

    @Override // hk0.rm
    public final void a(p4 p4Var) {
        if (d9.a(this.c, p4Var)) {
            this.c = p4Var;
            if (p4Var instanceof r9) {
                this.d = (r9) p4Var;
            }
            this.a.a(this);
        }
    }

    @Override // hk0.p4
    public final void b() {
        this.c.b();
        e();
    }

    @Override // hk0.pa
    public final int c() {
        return 0;
    }

    @Override // hk0.a1
    public final void clear() {
        this.d.clear();
    }

    @Override // hk0.a1
    public final Object d() {
        return this.d.d();
    }

    public final void e() {
        if (compareAndSet(0, 1)) {
            try {
                this.b.run();
            } catch (Throwable th) {
                gd.a(th);
                w.f(th);
            }
        }
    }

    @Override // hk0.a1
    public final boolean isEmpty() {
        return this.d.isEmpty();
    }

    @Override // hk0.rm
    public final void onComplete() {
        this.a.onComplete();
        e();
    }

    @Override // hk0.rm
    public final void onError(Throwable th) {
        this.a.onError(th);
        e();
    }

    @Override // hk0.rm
    public final void onNext(Object obj) {
        this.a.onNext(obj);
    }
}
