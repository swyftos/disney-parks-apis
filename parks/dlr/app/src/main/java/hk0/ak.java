package hk0;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class ak implements rm, r9 {
    public final rm a;
    public p4 b;
    public r9 c;
    public boolean d;

    public ak(rm rmVar) {
        this.a = rmVar;
    }

    @Override // hk0.a1
    public final boolean a(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // hk0.p4
    public final void b() {
        this.b.b();
    }

    @Override // hk0.pa
    public int c() {
        return e();
    }

    @Override // hk0.a1
    public final void clear() {
        this.c.clear();
    }

    public final int e() {
        return 0;
    }

    @Override // hk0.a1
    public final boolean isEmpty() {
        return this.c.isEmpty();
    }

    @Override // hk0.rm
    public final void onComplete() {
        if (this.d) {
            return;
        }
        this.d = true;
        this.a.onComplete();
    }

    @Override // hk0.rm
    public final void onError(Throwable th) {
        if (this.d) {
            w.f(th);
        } else {
            this.d = true;
            this.a.onError(th);
        }
    }

    @Override // hk0.rm
    public final void a(p4 p4Var) {
        if (d9.a(this.b, p4Var)) {
            this.b = p4Var;
            if (p4Var instanceof r9) {
                this.c = (r9) p4Var;
            }
            this.a.a(this);
        }
    }
}
