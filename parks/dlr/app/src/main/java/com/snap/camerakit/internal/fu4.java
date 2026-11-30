package com.snap.camerakit.internal;

import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class fu4 implements pq2 {
    public final /* synthetic */ st1 a;
    public final /* synthetic */ sv0 b;

    public fu4(sv0 sv0Var, st1 st1Var) {
        this.a = st1Var;
        this.b = sv0Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        wj3 wj3VarM;
        Set set = (Set) obj;
        vc0.j(set, "oldDisposable");
        st1 st1Var = this.a;
        gr grVar = st1Var.b;
        if (grVar instanceof bq5) {
            wj3VarM = this.b.b.b((bq5) grVar);
        } else {
            boolean z = st1Var.c;
            m16 m16Var = m16.INSTANCE;
            vc0.i(m16Var, "disposed()");
            wj3VarM = wj3.m(new k1(grVar, z, m16Var));
        }
        return wj3VarM.s(new hk4(set));
    }
}
