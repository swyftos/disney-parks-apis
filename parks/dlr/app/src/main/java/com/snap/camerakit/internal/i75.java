package com.snap.camerakit.internal;

import java.io.InputStream;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class i75 implements n63 {
    public final /* synthetic */ n63 a;
    public final /* synthetic */ hh5 b;

    public i75(hh5 hh5Var, n63 n63Var) {
        this.b = hh5Var;
        this.a = n63Var;
    }

    @Override // com.snap.camerakit.internal.ss0
    public final void a() {
        this.a.a();
    }

    @Override // com.snap.camerakit.internal.n63
    public final void b() {
        this.a.b();
    }

    @Override // com.snap.camerakit.internal.ss0
    public final void c(int i) {
        this.a.c(i);
    }

    @Override // com.snap.camerakit.internal.n63
    public final void d(lg2 lg2Var) {
        this.a.d(lg2Var);
    }

    @Override // com.snap.camerakit.internal.ss0
    public final void e(InputStream inputStream) {
        this.a.e(inputStream);
    }

    @Override // com.snap.camerakit.internal.ss0
    public final void f(ic2 ic2Var) {
        this.a.f(ic2Var);
    }

    @Override // com.snap.camerakit.internal.ss0
    public final void flush() {
        this.a.flush();
    }

    @Override // com.snap.camerakit.internal.n63
    public final void g(ir3 ir3Var) {
        bp1 bp1Var = this.b.b;
        bp1Var.b.a();
        bp1Var.a.getClass();
        TimeUnit.MILLISECONDS.toNanos(System.currentTimeMillis());
        this.a.g(new hx4(this, ir3Var));
    }

    @Override // com.snap.camerakit.internal.n63
    public final void h(hc0 hc0Var) {
        this.a.h(hc0Var);
    }

    @Override // com.snap.camerakit.internal.n63
    public final void i(hw1 hw1Var) {
        this.a.i(hw1Var);
    }

    @Override // com.snap.camerakit.internal.ss0
    public final boolean isReady() {
        return this.a.isReady();
    }

    @Override // com.snap.camerakit.internal.n63
    public final void j(c66 c66Var) {
        this.a.j(c66Var);
    }

    public final String toString() {
        return new lx0(i75.class.getSimpleName()).a(this.a, "delegate").toString();
    }

    @Override // com.snap.camerakit.internal.n63
    public final void a(int i) {
        this.a.a(i);
    }

    @Override // com.snap.camerakit.internal.n63
    public final void b(int i) {
        this.a.b(i);
    }
}
