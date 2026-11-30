package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class gt1 implements ku3, at0 {
    public final ku3 a;
    public at0 b;
    public boolean c;
    public u91 d;
    public volatile boolean e;

    public gt1(ku3 ku3Var) {
        this.a = ku3Var;
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Object obj) {
        if (this.e) {
            return;
        }
        if (obj == null) {
            this.b.b();
            a((Throwable) z14.a("onNext called with a null value."));
            return;
        }
        synchronized (this) {
            try {
                if (this.e) {
                    return;
                }
                if (!this.c) {
                    this.c = true;
                    this.a.a(obj);
                    c();
                } else {
                    u91 u91Var = this.d;
                    if (u91Var == null) {
                        u91Var = new u91();
                        this.d = u91Var;
                    }
                    u91Var.b(obj);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.snap.camerakit.internal.at0
    public final void b() {
        this.b.b();
    }

    public final void c() {
        u91 u91Var;
        do {
            synchronized (this) {
                try {
                    u91Var = this.d;
                    if (u91Var == null) {
                        this.c = false;
                        return;
                    }
                    this.d = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } while (!u91Var.c(this.a));
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void d(at0 at0Var) {
        if (xc1.a(this.b, at0Var)) {
            this.b = at0Var;
            this.a.d(this);
        }
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Throwable th) {
        if (this.e) {
            ud0.g(th);
            return;
        }
        synchronized (this) {
            try {
                boolean z = true;
                if (!this.e) {
                    if (this.c) {
                        this.e = true;
                        u91 u91Var = this.d;
                        if (u91Var == null) {
                            u91Var = new u91();
                            this.d = u91Var;
                        }
                        u91Var.a[0] = new ps5(th);
                        return;
                    }
                    this.e = true;
                    this.c = true;
                    z = false;
                }
                if (z) {
                    ud0.g(th);
                } else {
                    this.a.a(th);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a() {
        if (this.e) {
            return;
        }
        synchronized (this) {
            try {
                if (this.e) {
                    return;
                }
                if (this.c) {
                    u91 u91Var = this.d;
                    if (u91Var == null) {
                        u91Var = new u91();
                        this.d = u91Var;
                    }
                    u91Var.b(l.COMPLETE);
                    return;
                }
                this.e = true;
                this.c = true;
                this.a.a();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.snap.camerakit.internal.at0
    public final void a(long j) {
        this.b.a(j);
    }
}
