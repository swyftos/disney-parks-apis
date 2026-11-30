package com.snap.camerakit.internal;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class hu4 implements pq2 {
    public final /* synthetic */ fe5 a;
    public final /* synthetic */ tb0 b;

    public hu4(fe5 fe5Var, tb0 tb0Var) {
        this.a = fe5Var;
        this.b = tb0Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        Object next;
        List list = (List) obj;
        vc0.j(list, "lenses");
        tb0 tb0Var = this.b;
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!vc0.f(((gp0) next).a, tb0Var));
        gp0 gp0Var = (gp0) next;
        if (gp0Var == null) {
            fe5 fe5Var = this.a;
            return fe5Var.f.A(new kk4(fe5Var, this.b));
        }
        List listSingletonList = Collections.singletonList(gp0Var);
        vc0.i(listSingletonList, "singletonList(element)");
        return ae2.G(listSingletonList);
    }
}
