package com.snap.camerakit.internal;

import com.snap.camerakit.common.Consumer;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class w32 implements yd1 {
    public final yd1 a;
    public final yd1 b;
    public final yd1 c;
    public final z1 d;

    public w32(yd1 yd1Var, yd1 yd1Var2, yd1 yd1Var3, z1 z1Var) {
        this.a = yd1Var;
        this.b = yd1Var2;
        this.c = yd1Var3;
        this.d = z1Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        bd4 bd4Var = (bd4) this.a.get();
        Consumer consumer = (Consumer) this.b.get();
        bd4 bd4Var2 = (bd4) this.c.get();
        yq5 yq5Var = (yq5) this.d.get();
        vc0.j(bd4Var, "compositeView");
        vc0.j(consumer, "screenZonesConsumer");
        vc0.j(bd4Var2, "inputPreviewLocation");
        a5 a5Var = new a5(new l2("textInputRectangle"), yq5Var.a);
        return new un0(new y66(bd4Var.v0(hq3.a).R(a5Var.k).W(a5Var.k).f0().r0().B0(), bd4Var2, consumer));
    }
}
