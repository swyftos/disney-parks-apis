package hk0;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class si extends al implements rm, Runnable {
    public final rm a;
    public final s8 b;
    public final boolean c;
    public final int d;
    public a1 e;
    public p4 f;
    public Throwable g;
    public volatile boolean h;
    public volatile boolean i;
    public int j;
    public boolean k;

    public si(rm rmVar, s8 s8Var, boolean z, int i) {
        this.a = rmVar;
        this.b = s8Var;
        this.c = z;
        this.d = i;
    }

    @Override // hk0.rm
    public final void a(p4 p4Var) {
        if (d9.a(this.f, p4Var)) {
            this.f = p4Var;
            if (p4Var instanceof r9) {
                r9 r9Var = (r9) p4Var;
                int iC = r9Var.c();
                if (iC == 1) {
                    this.j = iC;
                    this.e = r9Var;
                    this.h = true;
                    this.a.a(this);
                    if (getAndIncrement() == 0) {
                        this.b.b(this);
                        return;
                    }
                    return;
                }
                if (iC == 2) {
                    this.j = iC;
                    this.e = r9Var;
                    this.a.a(this);
                    return;
                }
            }
            this.e = new vi(this.d);
            this.a.a(this);
        }
    }

    @Override // hk0.p4
    public final void b() {
        if (this.i) {
            return;
        }
        this.i = true;
        this.f.b();
        this.b.b();
        if (this.k || getAndIncrement() != 0) {
            return;
        }
        this.e.clear();
    }

    @Override // hk0.pa
    public final int c() {
        this.k = true;
        return 2;
    }

    @Override // hk0.a1
    public final void clear() {
        this.e.clear();
    }

    @Override // hk0.a1
    public final Object d() {
        return this.e.d();
    }

    @Override // hk0.a1
    public final boolean isEmpty() {
        return this.e.isEmpty();
    }

    @Override // hk0.rm
    public final void onComplete() {
        if (this.h) {
            return;
        }
        this.h = true;
        if (getAndIncrement() == 0) {
            this.b.b(this);
        }
    }

    @Override // hk0.rm
    public final void onError(Throwable th) {
        if (this.h) {
            w.f(th);
            return;
        }
        this.g = th;
        this.h = true;
        if (getAndIncrement() == 0) {
            this.b.b(this);
        }
    }

    @Override // hk0.rm
    public final void onNext(Object obj) {
        if (this.h) {
            return;
        }
        if (this.j != 2) {
            this.e.a(obj);
        }
        if (getAndIncrement() == 0) {
            this.b.b(this);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.k) {
            int iAddAndGet = 1;
            while (!this.i) {
                boolean z = this.h;
                Throwable th = this.g;
                if (!this.c && z && th != null) {
                    this.i = true;
                    this.a.onError(this.g);
                    this.b.b();
                    return;
                }
                this.a.onNext(null);
                if (z) {
                    this.i = true;
                    Throwable th2 = this.g;
                    if (th2 != null) {
                        this.a.onError(th2);
                    } else {
                        this.a.onComplete();
                    }
                    this.b.b();
                    return;
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
            return;
        }
        a1 a1Var = this.e;
        rm rmVar = this.a;
        int iAddAndGet2 = 1;
        while (!b(this.h, a1Var.isEmpty(), rmVar)) {
            while (true) {
                boolean z2 = this.h;
                try {
                    Object objD = a1Var.d();
                    boolean z3 = objD == null;
                    if (b(z2, z3, rmVar)) {
                        return;
                    }
                    if (z3) {
                        break;
                    } else {
                        rmVar.onNext(objD);
                    }
                } catch (Throwable th3) {
                    gd.a(th3);
                    this.i = true;
                    this.f.b();
                    a1Var.clear();
                    rmVar.onError(th3);
                    this.b.b();
                    return;
                }
            }
            iAddAndGet2 = addAndGet(-iAddAndGet2);
            if (iAddAndGet2 == 0) {
                return;
            }
        }
    }

    public final boolean b(boolean z, boolean z2, rm rmVar) {
        if (this.i) {
            this.e.clear();
            return true;
        }
        if (!z) {
            return false;
        }
        Throwable th = this.g;
        if (this.c) {
            if (!z2) {
                return false;
            }
            this.i = true;
            if (th != null) {
                rmVar.onError(th);
            } else {
                rmVar.onComplete();
            }
            this.b.b();
            return true;
        }
        if (th != null) {
            this.i = true;
            this.e.clear();
            rmVar.onError(th);
            this.b.b();
            return true;
        }
        if (!z2) {
            return false;
        }
        this.i = true;
        rmVar.onComplete();
        this.b.b();
        return true;
    }
}
