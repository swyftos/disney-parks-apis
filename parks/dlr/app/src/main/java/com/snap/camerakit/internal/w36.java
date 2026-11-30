package com.snap.camerakit.internal;

import com.snap.camerakit.common.Consumer;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class w36 implements yd1 {
    public final pm0 a;

    public w36(pm0 pm0Var) {
        this.a = pm0Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        Consumer consumer;
        AtomicReference atomicReference = (AtomicReference) this.a.a;
        vc0.j(atomicReference, "externalOptions");
        zb2 zb2Var = new zb2();
        kc4 kc4Var = (kc4) atomicReference.get();
        if (kc4Var != null && (consumer = kc4Var.c) != null) {
            consumer.accept(zb2Var);
        }
        return zb2Var;
    }
}
