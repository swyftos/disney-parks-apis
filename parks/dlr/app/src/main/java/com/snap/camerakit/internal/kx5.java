package com.snap.camerakit.internal;

import com.snap.camerakit.common.Consumer;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class kx5 extends ec2 implements hx {
    public final /* synthetic */ e76 b;
    public final /* synthetic */ gp0 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kx5(e76 e76Var, gp0 gp0Var) {
        super(1);
        this.b = e76Var;
        this.c = gp0Var;
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        Consumer consumer = (Consumer) obj;
        vc0.j(consumer, "consumer");
        return ki1.c(((bd4) this.b.d.a(this.c)).J(100L, TimeUnit.MILLISECONDS, this.b.c.g).q0(new hd5(this.b)).R(this.b.c.f).I(this.b.c.k).f0().i(new fn5(consumer), oi4.e, oi4.c));
    }
}
