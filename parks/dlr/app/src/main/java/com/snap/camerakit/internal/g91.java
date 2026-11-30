package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class g91 extends ta1 {
    public final ta1 b;
    public boolean c;
    public u91 d;
    public volatile boolean e;

    public g91(ta1 ta1Var) {
        this.b = ta1Var;
    }

    @Override // com.snap.camerakit.internal.ae2
    public final void B(ku3 ku3Var) {
        this.b.b(ku3Var);
    }

    public final void I() {
        u91 u91Var;
        while (true) {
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
            u91Var.c(this.b);
        }
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Object obj) {
        if (this.e) {
            return;
        }
        synchronized (this) {
            try {
                if (this.e) {
                    return;
                }
                if (!this.c) {
                    this.c = true;
                    this.b.a(obj);
                    I();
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

    @Override // com.snap.camerakit.internal.pi0
    public final void d(at0 at0Var) {
        boolean z = true;
        if (!this.e) {
            synchronized (this) {
                try {
                    if (!this.e) {
                        if (this.c) {
                            u91 u91Var = this.d;
                            if (u91Var == null) {
                                u91Var = new u91();
                                this.d = u91Var;
                            }
                            u91Var.b(new q26(at0Var));
                            return;
                        }
                        this.c = true;
                        z = false;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (z) {
            at0Var.b();
        } else {
            this.b.d(at0Var);
            I();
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
                    this.e = true;
                    if (this.c) {
                        u91 u91Var = this.d;
                        if (u91Var == null) {
                            u91Var = new u91();
                            this.d = u91Var;
                        }
                        u91Var.a[0] = new ps5(th);
                        return;
                    }
                    this.c = true;
                    z = false;
                }
                if (z) {
                    ud0.g(th);
                } else {
                    this.b.a(th);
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
                this.e = true;
                if (this.c) {
                    u91 u91Var = this.d;
                    if (u91Var == null) {
                        u91Var = new u91();
                        this.d = u91Var;
                    }
                    u91Var.b(l.COMPLETE);
                    return;
                }
                this.c = true;
                this.b.a();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
