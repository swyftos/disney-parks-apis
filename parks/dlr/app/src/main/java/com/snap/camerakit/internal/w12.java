package com.snap.camerakit.internal;

import com.snap.camerakit.lenses.LensesComponent;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class w12 implements pq2 {
    public final /* synthetic */ ao0 a;
    public final /* synthetic */ kw0 b;
    public final /* synthetic */ LensesComponent.Lens.LaunchData c;
    public final /* synthetic */ boolean d;

    public w12(ao0 ao0Var, kw0 kw0Var, LensesComponent.Lens.LaunchData launchData, boolean z) {
        this.a = ao0Var;
        this.b = kw0Var;
        this.c = launchData;
        this.d = z;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        List list = (List) obj;
        vc0.j(list, "lenses");
        gp0 gp0Var = (gp0) wy4.o(list);
        g0 g0VarE = this.a.k.e().q0(new s71(this.a, this.b, gp0Var, this.c, this.d)).f0().e(oh1.a);
        bd4 bd4VarE = this.a.k.e();
        bd4VarE.getClass();
        return new pp4(g0VarE.t(new s91(new rq0(bd4VarE).O(new vr1(this.a, this.b, gp0Var, this.c, this.d)))));
    }
}
