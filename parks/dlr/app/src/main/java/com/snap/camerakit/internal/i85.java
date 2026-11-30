package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class i85 extends ec2 implements hc {
    public final /* synthetic */ AtomicReference b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i85(AtomicReference atomicReference) {
        super(0);
        this.b = atomicReference;
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        kc4 kc4Var = (kc4) this.b.get();
        if (kc4Var != null) {
            return kc4Var.a;
        }
        return null;
    }
}
