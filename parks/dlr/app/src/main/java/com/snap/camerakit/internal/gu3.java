package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class gu3 extends AtomicReference {
    public final void a() {
        Throwable thC = z14.c(this);
        if (thC == null || thC == z14.a) {
            return;
        }
        ud0.g(thC);
    }

    public final void b(pi0 pi0Var) {
        Throwable thC = z14.c(this);
        if (thC == null) {
            pi0Var.a();
        } else if (thC != z14.a) {
            pi0Var.a(thC);
        }
    }

    public final void c(j73 j73Var) {
        Throwable thC = z14.c(this);
        if (thC == null) {
            j73Var.a();
        } else if (thC != z14.a) {
            j73Var.a(thC);
        }
    }

    public final void d(ik3 ik3Var) {
        Throwable thC = z14.c(this);
        if (thC == null) {
            ik3Var.a();
        } else if (thC != z14.a) {
            ik3Var.a(thC);
        }
    }

    public final boolean e(Throwable th) {
        if (z14.d(this, th)) {
            return true;
        }
        ud0.g(th);
        return false;
    }
}
