package com.snap.camerakit.internal;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class wl1 extends mc3 {
    public mc3 e;

    public wl1(mc3 mc3Var) {
        vc0.j(mc3Var, "delegate");
        this.e = mc3Var;
    }

    @Override // com.snap.camerakit.internal.mc3
    public final mc3 a() {
        return this.e.a();
    }

    @Override // com.snap.camerakit.internal.mc3
    public final mc3 b(long j) {
        return this.e.b(j);
    }

    @Override // com.snap.camerakit.internal.mc3
    public final mc3 c(long j, TimeUnit timeUnit) {
        vc0.j(timeUnit, "unit");
        return this.e.c(j, timeUnit);
    }

    @Override // com.snap.camerakit.internal.mc3
    public final mc3 d() {
        return this.e.d();
    }

    @Override // com.snap.camerakit.internal.mc3
    public final long e() {
        return this.e.e();
    }

    @Override // com.snap.camerakit.internal.mc3
    public final boolean f() {
        return this.e.f();
    }

    @Override // com.snap.camerakit.internal.mc3
    public final void g() throws InterruptedIOException {
        this.e.g();
    }

    @Override // com.snap.camerakit.internal.mc3
    public final long h() {
        return this.e.h();
    }
}
