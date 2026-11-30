package com.snap.camerakit.internal;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class xz4 {
    public static final x3 a(hc hcVar) {
        vc0.j(hcVar, "$channelProvider");
        m53 m53Var = (m53) hcVar.a();
        v41 v41VarB = v41.j.b(w14.c, g63.BLOCKING);
        return (x3) w14.c((m53) gt0.a(m53Var, "channel"), c75.a(), (v41) gt0.a(v41VarB, "callOptions"), hn5.t());
    }

    public static final fp2 b(i42 i42Var, final i25 i25Var, a5 a5Var, gs5 gs5Var) {
        return wj3.k(new Callable() { // from class: com.snap.camerakit.internal.wz4
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return xz4.a(i25Var);
            }
        }).j(gs5Var.b(new pb6(5))).C(new xp4(i42Var)).w(new xf4()).t(a5Var.j);
    }
}
