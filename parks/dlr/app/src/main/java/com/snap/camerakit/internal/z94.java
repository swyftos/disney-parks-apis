package com.snap.camerakit.internal;

import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class z94 implements pq2 {
    public final /* synthetic */ gm4 a;
    public final /* synthetic */ tb0 b;

    public z94(gm4 gm4Var, tb0 tb0Var) {
        this.a = gm4Var;
        this.b = tb0Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        gp0 gp0Var = (gp0) obj;
        vc0.j(gp0Var, "lens");
        gm4 gm4Var = this.a;
        Map mapB = gp0Var.f.b();
        tb0 tb0Var = this.b;
        gm4Var.getClass();
        String str = (String) mapB.get(tb0Var.a);
        return (str == null || str.equals("unknown_lens_hint")) ? new wo5(tb0Var, false, 2) : new wo5(tb0Var, str, false);
    }
}
