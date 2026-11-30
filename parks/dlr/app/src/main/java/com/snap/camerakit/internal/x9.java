package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class x9 extends AtomicReference implements ik3 {
    public final bk a;
    public volatile boolean b;
    public volatile t83 c;
    public int d;

    public x9(bk bkVar) {
        this.a = bkVar;
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Object obj) {
        if (this.d != 0) {
            this.a.m();
            return;
        }
        bk bkVar = this.a;
        if (bkVar.get() == 0 && bkVar.compareAndSet(0, 1)) {
            bkVar.a.a(obj);
            if (bkVar.decrementAndGet() == 0) {
                return;
            }
        } else {
            t83 iv3Var = this.c;
            if (iv3Var == null) {
                iv3Var = new iv3(bkVar.d);
                this.c = iv3Var;
            }
            iv3Var.offer(obj);
            if (bkVar.getAndIncrement() != 0) {
                return;
            }
        }
        bkVar.n();
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void c(gc0 gc0Var) {
        if (d04.c(this, gc0Var) && (gc0Var instanceof lp)) {
            lp lpVar = (lp) gc0Var;
            int iA = lpVar.a(7);
            if (iA == 1) {
                this.d = iA;
                this.c = lpVar;
                this.b = true;
                this.a.m();
                return;
            }
            if (iA == 2) {
                this.d = iA;
                this.c = lpVar;
            }
        }
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Throwable th) {
        if (this.a.g.e(th)) {
            bk bkVar = this.a;
            bkVar.getClass();
            bkVar.l();
            this.b = true;
            this.a.m();
        }
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a() {
        this.b = true;
        this.a.m();
    }
}
