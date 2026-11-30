package com.snap.camerakit.internal;

import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class kb0 implements pq2 {
    public final /* synthetic */ gm4 a;

    public kb0(gm4 gm4Var) {
        this.a = gm4Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        gp0 gp0Var = (gp0) obj;
        vc0.j(gp0Var, "lens");
        kw0 kw0VarA = gp0Var.f.a();
        if (!(kw0VarA instanceof tb0)) {
            return lt5.a;
        }
        gm4 gm4Var = this.a;
        Map mapB = gp0Var.f.b();
        tb0 tb0Var = (tb0) kw0VarA;
        gm4Var.getClass();
        String str = (String) mapB.get(tb0Var.a);
        return bd4.j0((str == null || str.equals("unknown_lens_hint")) ? new wo5(tb0Var, true, 2) : new wo5(tb0Var, str, true));
    }
}
