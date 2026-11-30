package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class gu5 extends xz0 {
    public final bd4 a;
    public final AtomicReference b;
    public final ry2 c;
    public final jq4 d;

    public gu5(jq4 jq4Var, bd4 bd4Var, AtomicReference atomicReference, ry2 ry2Var) {
        this.d = jq4Var;
        this.a = bd4Var;
        this.b = atomicReference;
        this.c = ry2Var;
    }

    @Override // com.snap.camerakit.internal.xz0
    public final void C0() {
        kg4 kg4Var = (kg4) this.b.get();
        if (kg4Var == null || !kg4Var.o()) {
            return;
        }
        a0.d1.a(this.b, kg4Var, (Object) null);
    }

    @Override // com.snap.camerakit.internal.bd4
    public final void d0(ik3 ik3Var) {
        this.d.d(ik3Var);
    }

    @Override // com.snap.camerakit.internal.xz0
    public final void y0(mo2 mo2Var) {
        kg4 kg4Var;
        while (true) {
            kg4Var = (kg4) this.b.get();
            if (kg4Var != null && !kg4Var.o()) {
                break;
            }
            kg4 kg4Var2 = new kg4(this.c.call(), this.b);
            if (a0.d1.a(this.b, kg4Var, kg4Var2)) {
                kg4Var = kg4Var2;
                break;
            }
        }
        boolean z = !kg4Var.d.get() && kg4Var.d.compareAndSet(false, true);
        try {
            mo2Var.accept(kg4Var);
            if (z) {
                this.a.d(kg4Var);
            }
        } catch (Throwable th) {
            lc4.a(th);
            if (z) {
                kg4Var.d.compareAndSet(true, false);
            }
            lc4.a(th);
            throw z14.b(th);
        }
    }
}
