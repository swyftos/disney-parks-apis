package com.snap.camerakit.internal;

import com.snap.camerakit.common.Consumer;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class rx2 implements yd1 {
    public final cm a;
    public final yd1 b;
    public final yd1 c;

    public rx2(cm cmVar, yd1 yd1Var, yd1 yd1Var2) {
        this.a = cmVar;
        this.b = yd1Var;
        this.c = yd1Var2;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        dk0.t tVar = (dk0.t) this.a.get();
        bd4 bd4Var = (bd4) this.b.get();
        Consumer consumer = (Consumer) this.c.get();
        vc0.j(bd4Var, "cameraSizeProperties");
        vc0.j(consumer, "screenZonesConsumer");
        return new h63(tVar, bd4Var, consumer);
    }
}
