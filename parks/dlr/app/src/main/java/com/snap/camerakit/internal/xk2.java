package com.snap.camerakit.internal;

import java.util.Iterator;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class xk2 implements pq2 {
    public final /* synthetic */ tb0 a;

    public xk2(tb0 tb0Var) {
        this.a = tb0Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        Object next;
        gp0 gp0Var = (gp0) obj;
        vc0.j(gp0Var, "lens");
        tb0 tb0Var = this.a;
        Iterator it = gp0Var.j.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!vc0.f(((qa1) next).a, tb0Var));
        qa1 qa1Var = (qa1) next;
        fa0 fa0VarJ = qa1Var != null ? wj0.j(qa1Var) : null;
        return fa0VarJ == null ? q23.a : fa0VarJ;
    }
}
