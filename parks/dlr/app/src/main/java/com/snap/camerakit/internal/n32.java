package com.snap.camerakit.internal;

import java.io.InputStream;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class n32 implements ss0 {
    @Override // com.snap.camerakit.internal.ss0
    public final void a() {
        kl1 kl1Var = ((fv1) this).l;
        gk2 gk2Var = kl1Var.d;
        gk2Var.a = kl1Var;
        kl1Var.a = gk2Var;
    }

    @Override // com.snap.camerakit.internal.ss0
    public final void c(int i) {
        kl1 kl1Var = ((fv1) this).l;
        kl1Var.getClass();
        l25.a.getClass();
        at1 at1Var = new at1(kl1Var, i);
        synchronized (kl1Var.w) {
            at1Var.run();
        }
    }

    @Override // com.snap.camerakit.internal.ss0
    public final void e(InputStream inputStream) {
        gt0.a(inputStream, "message");
        try {
            if (!((u63) this).b.a()) {
                ((u63) this).b.e(inputStream);
            }
        } finally {
            hi2.e(inputStream);
        }
    }

    @Override // com.snap.camerakit.internal.ss0
    public final void f(ic2 ic2Var) {
        ((u63) this).b.f(ic2Var);
    }

    @Override // com.snap.camerakit.internal.ss0
    public final void flush() {
        u63 u63Var = (u63) this;
        if (u63Var.b.a()) {
            return;
        }
        u63Var.b.flush();
    }
}
