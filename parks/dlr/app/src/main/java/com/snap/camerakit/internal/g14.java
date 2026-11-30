package com.snap.camerakit.internal;

import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class g14 extends za3 {
    public final /* synthetic */ jb4 a;

    public g14(jb4 jb4Var) {
        this.a = jb4Var;
    }

    @Override // com.snap.camerakit.internal.za3
    public final o31 a(dr2 dr2Var) {
        return f().a(dr2Var);
    }

    @Override // com.snap.camerakit.internal.za3
    public final ScheduledExecutorService b() {
        return f().b();
    }

    @Override // com.snap.camerakit.internal.za3
    public final void c(bt3 bt3Var, xi4 xi4Var) {
        jb4 jb4Var = this.a;
        if (jb4Var.e.f.containsKey(jb4Var.a)) {
            jb4 jb4Var2 = this.a;
            jb4Var2.c = bt3Var;
            jb4Var2.d = xi4Var;
            if (jb4Var2.e.h) {
                return;
            }
            if (bt3Var == bt3.IDLE) {
                jb4Var2.b.b();
            }
            this.a.e.g();
        }
    }

    @Override // com.snap.camerakit.internal.za3
    public final hj4 d() {
        return f().d();
    }

    @Override // com.snap.camerakit.internal.za3
    public final void e() {
        f().e();
    }

    public final za3 f() {
        return this.a.e.g;
    }

    public final String toString() {
        return new lx0(g14.class.getSimpleName()).a(f(), "delegate").toString();
    }
}
