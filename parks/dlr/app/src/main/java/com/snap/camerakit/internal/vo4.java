package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class vo4 extends AtomicReference implements gc0 {
    public vo4() {
        super(uy4.a);
    }

    public abstract gc0 a(ms1 ms1Var, tm2 tm2Var);

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        gc0 gc0Var;
        m16 m16Var = uy4.b;
        do {
            gc0Var = (gc0) get();
            if (gc0Var == uy4.b) {
                return;
            }
        } while (!a0.d1.a(this, gc0Var, m16Var));
        if (gc0Var != uy4.a) {
            vc0.d(gc0Var);
            gc0Var.c();
        }
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        gc0 gc0Var = (gc0) get();
        if (gc0Var != null) {
            return gc0Var.o();
        }
        return true;
    }
}
