package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class lj1 extends gy implements wz0 {
    public final gy a;
    public boolean b;
    public u91 c;
    public volatile boolean d;

    public lj1(gy gyVar) {
        this.a = gyVar;
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Object obj) {
        if (this.d) {
            return;
        }
        synchronized (this) {
            try {
                if (this.d) {
                    return;
                }
                if (!this.b) {
                    this.b = true;
                    this.a.a(obj);
                    z0();
                } else {
                    u91 u91Var = this.c;
                    if (u91Var == null) {
                        u91Var = new u91();
                        this.c = u91Var;
                    }
                    u91Var.b(obj);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.snap.camerakit.internal.b31
    public final boolean b(Object obj) {
        gy gyVar = this.a;
        if (obj == l.COMPLETE) {
            gyVar.a();
            return true;
        }
        if (obj instanceof ps5) {
            gyVar.a(((ps5) obj).a);
            return true;
        }
        if (obj instanceof ti5) {
            gyVar.c(((ti5) obj).a);
            return false;
        }
        gyVar.a(obj);
        return false;
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void c(gc0 gc0Var) {
        boolean z = true;
        if (!this.d) {
            synchronized (this) {
                try {
                    if (!this.d) {
                        if (this.b) {
                            u91 u91Var = this.c;
                            if (u91Var == null) {
                                u91Var = new u91();
                                this.c = u91Var;
                            }
                            u91Var.b(new ti5(gc0Var));
                            return;
                        }
                        this.b = true;
                        z = false;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (z) {
            gc0Var.c();
        } else {
            this.a.c(gc0Var);
            z0();
        }
    }

    @Override // com.snap.camerakit.internal.bd4
    public final void d0(ik3 ik3Var) {
        this.a.d(ik3Var);
    }

    public final void z0() {
        u91 u91Var;
        while (true) {
            synchronized (this) {
                try {
                    u91Var = this.c;
                    if (u91Var == null) {
                        this.b = false;
                        return;
                    }
                    this.c = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
            u91Var.a(this);
        }
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Throwable th) {
        if (this.d) {
            ud0.g(th);
            return;
        }
        synchronized (this) {
            try {
                boolean z = true;
                if (!this.d) {
                    this.d = true;
                    if (this.b) {
                        u91 u91Var = this.c;
                        if (u91Var == null) {
                            u91Var = new u91();
                            this.c = u91Var;
                        }
                        u91Var.a[0] = new ps5(th);
                        return;
                    }
                    this.b = true;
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

    @Override // com.snap.camerakit.internal.ik3
    public final void a() {
        if (this.d) {
            return;
        }
        synchronized (this) {
            try {
                if (this.d) {
                    return;
                }
                this.d = true;
                if (this.b) {
                    u91 u91Var = this.c;
                    if (u91Var == null) {
                        u91Var = new u91();
                        this.c = u91Var;
                    }
                    u91Var.b(l.COMPLETE);
                    return;
                }
                this.b = true;
                this.a.a();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
