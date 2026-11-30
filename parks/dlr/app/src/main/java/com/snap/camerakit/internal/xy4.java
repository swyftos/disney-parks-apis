package com.snap.camerakit.internal;

import com.snap.camerakit.common.Consumer;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class xy4 extends ec2 implements hx {
    public final /* synthetic */ u26 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xy4(u26 u26Var) {
        super(1);
        this.b = u26Var;
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        gp0 gp0Var = (gp0) obj;
        vc0.j(gp0Var, "lens");
        x64 x64Var = (x64) ((wg0) this.b).y.get();
        x64Var.getClass();
        List listG = me2.g(new gp0[]{gp0Var});
        fu0.a.a("BehaviorLensRepository", "invoked with [" + listG + ']', new Object[0]);
        x64Var.a.a(listG);
        ((Consumer) ((wg0) this.b).X0.get()).accept(new cl2(gp0Var.a));
        return u92.a;
    }
}
