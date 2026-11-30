package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class nh4 extends ec2 implements hx {
    public final /* synthetic */ AtomicBoolean b;
    public final /* synthetic */ cs1 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nh4(AtomicBoolean atomicBoolean, cs1 cs1Var) {
        super(1);
        this.b = atomicBoolean;
        this.c = cs1Var;
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        wz3 wz3Var = (wz3) obj;
        vc0.j(wz3Var, "cache");
        if (this.b.compareAndSet(false, true)) {
            mb5.a(wz3Var, this.c, a03.REMOTE_ASSET);
        }
        return u92.a;
    }
}
