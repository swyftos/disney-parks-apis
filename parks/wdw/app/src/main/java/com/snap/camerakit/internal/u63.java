package com.snap.camerakit.internal;

import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes31.dex */
public abstract class u63 extends n32 implements n63, sz3 {
    public static final Logger g = Logger.getLogger(u63.class.getName());
    public final fz5 a;
    public final ea3 b;
    public final boolean c;
    public final boolean d;
    public jg1 e;
    public volatile boolean f;

    public u63(vw vwVar, hc1 hc1Var, fz5 fz5Var, jg1 jg1Var, v41 v41Var, boolean z) {
        gt0.a(jg1Var, "headers");
        this.a = (fz5) gt0.a(fz5Var, "transportTracer");
        this.c = !Boolean.TRUE.equals(v41Var.c(hi2.n));
        this.d = z;
        if (z) {
            this.b = new oc2(this, jg1Var, hc1Var);
        } else {
            this.b = new ja4(this, vwVar, hc1Var);
            this.e = jg1Var;
        }
    }

    @Override // com.snap.camerakit.internal.n63
    public final void a(int i) {
        this.b.a(i);
    }

    @Override // com.snap.camerakit.internal.n63
    public final void b() {
        fv1 fv1Var = (fv1) this;
        if (fv1Var.l.o) {
            return;
        }
        fv1Var.l.o = true;
        this.b.close();
    }

    @Override // com.snap.camerakit.internal.n63
    public final void e(int i) {
        ((fv1) this).l.a.b = i;
    }

    @Override // com.snap.camerakit.internal.n63
    public final void f(ir3 ir3Var) {
        fv1 fv1Var = (fv1) this;
        kl1 kl1Var = fv1Var.l;
        gt0.f("Already called setListener", kl1Var.k == null);
        kl1Var.k = (ir3) gt0.a(ir3Var, "listener");
        if (this.d) {
            return;
        }
        fv1Var.m.b(this.e, null);
        this.e = null;
    }

    @Override // com.snap.camerakit.internal.n63
    public final void g(hc0 hc0Var) {
        am1 am1Var = ((fv1) this).n;
        hc0Var.a(am1Var.a.get(vn5.a), "remote_addr");
    }

    @Override // com.snap.camerakit.internal.n63
    public final void h(hw1 hw1Var) {
        kl1 kl1Var = ((fv1) this).l;
        gt0.f("Already called start", kl1Var.k == null);
        kl1Var.l = (hw1) gt0.a(hw1Var, "decompressorRegistry");
    }

    @Override // com.snap.camerakit.internal.n63
    public final void i(c66 c66Var) {
        jg1 jg1Var = this.e;
        mr mrVar = hi2.c;
        jg1Var.a(mrVar);
        this.e.b(mrVar, Long.valueOf(Math.max(0L, c66Var.a(TimeUnit.NANOSECONDS))));
    }

    @Override // com.snap.camerakit.internal.ss0
    public final boolean isReady() {
        return ((fv1) this).l.f() && !this.f;
    }

    public final void j(gm gmVar, boolean z, boolean z2, int i) {
        if (!(gmVar != null || z)) {
            throw new IllegalArgumentException("null frame before EOS");
        }
        ((fv1) this).m.a(gmVar, z, z2, i);
    }

    @Override // com.snap.camerakit.internal.n63
    public final void b(lg2 lg2Var) {
        if (!lg2Var.f()) {
            this.f = true;
            ((fv1) this).m.c(lg2Var);
            return;
        }
        throw new IllegalArgumentException("Should not cancel with OK status");
    }
}
