package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class b35 implements gc0, wz0 {
    public final ik3 a;
    public final yc5 b;
    public boolean c;
    public boolean d;
    public u91 e;
    public boolean f;
    public volatile boolean g;
    public long h;

    public b35(ik3 ik3Var, yc5 yc5Var) {
        this.a = ik3Var;
        this.b = yc5Var;
    }

    public final void a() {
        u91 u91Var;
        while (!this.g) {
            synchronized (this) {
                try {
                    u91Var = this.e;
                    if (u91Var == null) {
                        this.d = false;
                        return;
                    }
                    this.e = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
            u91Var.a(this);
        }
    }

    @Override // com.snap.camerakit.internal.b31
    public final boolean b(Object obj) {
        if (this.g) {
            return true;
        }
        ik3 ik3Var = this.a;
        if (obj == l.COMPLETE) {
            ik3Var.a();
            return true;
        }
        if (obj instanceof ps5) {
            ik3Var.a(((ps5) obj).a);
            return true;
        }
        ik3Var.a(obj);
        return false;
    }

    public final void c(Object obj, long j) {
        if (this.g) {
            return;
        }
        if (!this.f) {
            synchronized (this) {
                try {
                    if (this.g) {
                        return;
                    }
                    if (this.h == j) {
                        return;
                    }
                    if (this.d) {
                        u91 u91Var = this.e;
                        if (u91Var == null) {
                            u91Var = new u91();
                            this.e = u91Var;
                        }
                        u91Var.b(obj);
                        return;
                    }
                    this.c = true;
                    this.f = true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        b(obj);
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this.g;
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        if (this.g) {
            return;
        }
        this.g = true;
        this.b.z0(this);
    }
}
