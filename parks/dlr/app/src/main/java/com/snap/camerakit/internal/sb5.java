package com.snap.camerakit.internal;

import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class sb5 implements pq2 {
    public final /* synthetic */ h2 a;

    public sb5(h2 h2Var) {
        this.a = h2Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        List list = (List) obj;
        vc0.j(list, "lenses");
        h2 h2Var = this.a;
        s44 s44Var = h2Var.a;
        s44 s44Var2 = h2Var.b;
        vc0.k(s44Var, "$this$zipWith");
        vc0.k(s44Var2, "other");
        return s44Var.i(s44Var2).C(new t15(list));
    }
}
