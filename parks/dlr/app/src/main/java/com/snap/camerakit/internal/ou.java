package com.snap.camerakit.internal;

import com.snap.camerakit.common.Consumer;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ou implements yd1 {
    public final pm0 a;
    public final yd1 b;

    public ou(pm0 pm0Var, yd1 yd1Var) {
        this.a = pm0Var;
        this.b = yd1Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        Consumer consumer;
        AtomicReference atomicReference = (AtomicReference) this.a.a;
        e11 e11Var = (e11) this.b.get();
        vc0.j(atomicReference, "externalOptions");
        vc0.j(e11Var, "okHttpClient");
        v16 v16Var = new v16(new o15(e11Var));
        kc4 kc4Var = (kc4) atomicReference.get();
        if (kc4Var != null && (consumer = kc4Var.i) != null) {
            consumer.accept(v16Var);
        }
        return v16Var;
    }
}
