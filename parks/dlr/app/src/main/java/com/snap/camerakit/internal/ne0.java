package com.snap.camerakit.internal;

import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ne0 implements pq2 {
    public final /* synthetic */ xa5 a;
    public final /* synthetic */ st1 b;

    public ne0(xa5 xa5Var, st1 st1Var) {
        this.a = xa5Var;
        this.b = st1Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        List list = (List) obj;
        vc0.j(list, "lenses");
        if (!list.isEmpty()) {
            j12 j12Var = qr4.l;
            gp0 gp0Var = (gp0) wy4.o(list);
            vc0.j(gp0Var, "<this>");
            if (vc0.f(gp0Var.i.a(), "watermarks")) {
                return wj3.m(this.b);
            }
        }
        return this.a;
    }
}
