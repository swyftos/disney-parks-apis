package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class rg4 extends AtomicReference implements ik3 {
    public final qq4 a;
    public final long b;
    public final int c;
    public volatile t83 d;
    public volatile boolean e;

    public rg4(qq4 qq4Var, long j, int i) {
        this.a = qq4Var;
        this.b = j;
        this.c = i;
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Object obj) {
        if (this.b == this.a.i) {
            if (obj != null) {
                this.d.offer(obj);
            }
            this.a.b();
        }
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void c(gc0 gc0Var) {
        if (d04.c(this, gc0Var)) {
            if (gc0Var instanceof lp) {
                lp lpVar = (lp) gc0Var;
                int iA = lpVar.a(7);
                if (iA == 1) {
                    this.d = lpVar;
                    this.e = true;
                    this.a.b();
                    return;
                } else if (iA == 2) {
                    this.d = lpVar;
                    return;
                }
            }
            this.d = new iv3(this.c);
        }
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Throwable th) {
        qq4 qq4Var = this.a;
        qq4Var.getClass();
        if (this.b == qq4Var.i) {
            gu3 gu3Var = qq4Var.d;
            gu3Var.getClass();
            if (z14.d(gu3Var, th)) {
                qq4Var.g.c();
                qq4Var.e = true;
                this.e = true;
                qq4Var.b();
                return;
            }
        }
        ud0.g(th);
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a() {
        if (this.b == this.a.i) {
            this.e = true;
            this.a.b();
        }
    }
}
