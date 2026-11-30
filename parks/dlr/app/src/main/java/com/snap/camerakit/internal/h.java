package com.snap.camerakit.internal;

import java.nio.charset.Charset;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class h {
    public final l26 a;

    public h(l26 l26Var) {
        Charset charset = bh5.a;
        if (l26Var == null) {
            throw new NullPointerException("output");
        }
        this.a = l26Var;
        l26Var.a = this;
    }

    public final void a(int i, double d) {
        l26 l26Var = this.a;
        l26Var.getClass();
        l26Var.E(i, Double.doubleToRawLongBits(d));
    }

    public final void b(int i, float f) {
        l26 l26Var = this.a;
        l26Var.getClass();
        l26Var.H(i, Float.floatToRawIntBits(f));
    }

    public final void c(int i, int i2) {
        this.a.K(i, i2);
    }

    public final void d(int i, long j) {
        this.a.E(i, j);
    }

    public final void e(int i, cy3 cy3Var) {
        this.a.u(i, cy3Var);
    }

    public final void f(int i, Object obj, f32 f32Var) {
        l26 l26Var = this.a;
        l26Var.M(i, 3);
        f32Var.c((t40) obj, l26Var.a);
        l26Var.M(i, 4);
    }

    public final void g(int i, boolean z) {
        this.a.l(i, z);
    }

    public final void h(int i, int i2) {
        this.a.H(i, i2);
    }

    public final void i(int i, long j) {
        this.a.I(i, j);
    }

    public final void j(int i, Object obj, f32 f32Var) {
        this.a.t(i, (t40) obj, f32Var);
    }

    public final void k(int i, int i2) {
        this.a.K(i, i2);
    }

    public final void l(int i, long j) {
        this.a.E(i, j);
    }

    public final void m(int i, int i2) {
        this.a.H(i, i2);
    }

    public final void n(int i, long j) {
        this.a.I(i, l26.s(j));
    }

    public final void o(int i, int i2) {
        this.a.O(i, l26.R(i2));
    }

    public final void p(int i, long j) {
        this.a.I(i, j);
    }

    public final void q(int i, int i2) {
        this.a.O(i, i2);
    }
}
