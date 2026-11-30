package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class bu1 extends AtomicReference implements ik3 {
    public final /* synthetic */ n42 a;

    public bu1(n42 n42Var) {
        this.a = n42Var;
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Object obj) {
        n42 n42Var = this.a;
        if (n42Var.b.getAndIncrement() == 0) {
            while (!d04.a((gc0) n42Var.f.get())) {
                if (!n42Var.h) {
                    n42Var.h = true;
                    n42Var.g.d(n42Var);
                }
                if (n42Var.b.decrementAndGet() == 0) {
                    return;
                }
            }
        }
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void c(gc0 gc0Var) {
        d04.c(this, gc0Var);
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Throwable th) {
        n42 n42Var = this.a;
        d04.a(n42Var.f);
        jp.a(n42Var.a, th, n42Var, n42Var.c);
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a() {
        n42 n42Var = this.a;
        d04.a(n42Var.f);
        ik3 ik3Var = n42Var.a;
        gu3 gu3Var = n42Var.c;
        if (n42Var.getAndIncrement() == 0) {
            gu3Var.d(ik3Var);
        }
    }
}
