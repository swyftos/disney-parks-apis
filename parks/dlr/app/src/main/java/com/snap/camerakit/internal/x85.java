package com.snap.camerakit.internal;

import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class x85 extends ec2 implements hc {
    public final /* synthetic */ u26 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x85(u26 u26Var) {
        super(0);
        this.b = u26Var;
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        x64 x64Var = (x64) ((wg0) this.b).y.get();
        x64Var.getClass();
        List listG = me2.g(new gp0[0]);
        fu0.a.a("BehaviorLensRepository", "invoked with [" + listG + ']', new Object[0]);
        x64Var.a.a(listG);
        return u92.a;
    }
}
