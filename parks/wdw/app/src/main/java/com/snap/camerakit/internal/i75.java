package com.snap.camerakit.internal;

import java.io.InputStream;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes31.dex */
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

    @Override // com.snap.camerakit.internal.ss0
    public final void d(ic2 ic2Var) {
        this.a.d(ic2Var);
    }

    @Override // com.snap.camerakit.internal.n63
    public final void e(int i) {
        this.a.e(i);
    }

    @Override // com.snap.camerakit.internal.n63
    public final void f(ir3 ir3Var) {
        bp1 bp1Var = this.b.b;
        bp1Var.b.a();
        bp1Var.a.getClass();
        TimeUnit.MILLISECONDS.toNanos(System.currentTimeMillis());
        this.a.f(new hx4(this, ir3Var));
    }

    @Override // com.snap.camerakit.internal.ss0
    public final void flush() {
        this.a.flush();
    }

    @Override // com.snap.camerakit.internal.n63
    public final void g(hc0 hc0Var) {
        this.a.g(hc0Var);
    }

    @Override // com.snap.camerakit.internal.n63
    public final void h(hw1 hw1Var) {
        this.a.h(hw1Var);
    }

    @Override // com.snap.camerakit.internal.n63
    public final void i(c66 c66Var) {
        this.a.i(c66Var);
    }

    @Override // com.snap.camerakit.internal.ss0
    public final boolean isReady() {
        return this.a.isReady();
    }

    public final String toString() {
        return new lx0(i75.class.getSimpleName()).a(this.a, "delegate").toString();
    }

    @Override // com.snap.camerakit.internal.n63
    public final void a(int i) {
        this.a.a(i);
    }

    @Override // com.snap.camerakit.internal.n63
    public final void b(lg2 lg2Var) {
        this.a.b(lg2Var);
    }

    @Override // com.snap.camerakit.internal.ss0
    public final void a(InputStream inputStream) {
        this.a.a(inputStream);
    }
}
