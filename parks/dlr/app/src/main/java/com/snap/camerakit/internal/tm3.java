package com.snap.camerakit.internal;

import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class tm3 extends za3 {
    public d80 a;
    public final /* synthetic */ wn1 b;

    public tm3(wn1 wn1Var) {
        this.b = wn1Var;
    }

    @Override // com.snap.camerakit.internal.za3
    public final o31 a(dr2 dr2Var) {
        this.b.o.c();
        gt0.f("Channel is being terminated", !this.b.J);
        return new o31(this.b, dr2Var);
    }

    @Override // com.snap.camerakit.internal.za3
    public final ScheduledExecutorService b() {
        return this.b.i;
    }

    @Override // com.snap.camerakit.internal.za3
    public final void c(bt3 bt3Var, xi4 xi4Var) {
        this.b.o.c();
        gt0.a(bt3Var, "newState");
        hj4 hj4Var = this.b.o;
        hj4Var.b.add((Runnable) gt0.a(new ub3(this, xi4Var, bt3Var), "runnable is null"));
        hj4Var.a();
    }

    @Override // com.snap.camerakit.internal.za3
    public final hj4 d() {
        return this.b.o;
    }

    @Override // com.snap.camerakit.internal.za3
    public final void e() {
        this.b.o.c();
        hj4 hj4Var = this.b.o;
        hj4Var.b.add((Runnable) gt0.a(new w13(this), "runnable is null"));
        hj4Var.a();
    }
}
