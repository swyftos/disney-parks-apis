package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class jz0 implements ik3, gc0 {
    public final ik3 a;
    public gc0 b;
    public boolean c;
    public u91 d;
    public volatile boolean e;

    public jz0(ik3 ik3Var) {
        this.a = ik3Var;
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Object obj) {
        if (this.e) {
            return;
        }
        if (obj == null) {
            this.b.c();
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
                    b();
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

    public final void b() {
        Object obj;
        while (true) {
            synchronized (this) {
                try {
                    u91 u91Var = this.d;
                    if (u91Var == null) {
                        this.c = false;
                        return;
                    }
                    this.d = null;
                    ik3 ik3Var = this.a;
                    for (Object[] objArr = u91Var.a; objArr != null; objArr = objArr[4]) {
                        for (int i = 0; i < 4 && (obj = objArr[i]) != null; i++) {
                            if (obj == l.COMPLETE) {
                                ik3Var.a();
                                return;
                            } else {
                                if (obj instanceof ps5) {
                                    ik3Var.a(((ps5) obj).a);
                                    return;
                                }
                                if (obj instanceof ti5) {
                                    ik3Var.c(((ti5) obj).a);
                                } else {
                                    ik3Var.a(obj);
                                }
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void c(gc0 gc0Var) {
        if (d04.a(this.b, gc0Var)) {
            this.b = gc0Var;
            this.a.c(this);
        }
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this.b.o();
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        this.e = true;
        this.b.c();
    }

    @Override // com.snap.camerakit.internal.ik3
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

    @Override // com.snap.camerakit.internal.ik3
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
}
