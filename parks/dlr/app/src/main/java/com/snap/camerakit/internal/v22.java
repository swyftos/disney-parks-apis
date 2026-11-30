package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class v22 implements pq2 {
    public final /* synthetic */ fj a;
    public final /* synthetic */ qe2 b;

    public v22(fj fjVar, qe2 qe2Var) {
        this.a = fjVar;
        this.b = qe2Var;
    }

    public static final bk3 b(fj fjVar) {
        vc0.j(fjVar, "this$0");
        Set setG = fjVar.g();
        ArrayList arrayList = new ArrayList(setG.size());
        Iterator it = setG.iterator();
        while (it.hasNext()) {
            arrayList.add(((j40) it.next()).a);
        }
        return new bk3(wy4.r(arrayList));
    }

    @Override // com.snap.camerakit.internal.pq2
    public final qo2 a(bd4 bd4Var) {
        vc0.j(bd4Var, "result");
        ep4[] ep4VarArr = {new s91(bd4Var), new s91(new rq0(this.a.a.c().e(new ks1(this.b))).e0(bd4Var.v0(i52.a).e(new ni1(this.b))))};
        final fj fjVar = this.a;
        Callable callable = new Callable() { // from class: com.snap.camerakit.internal.u22
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return v22.b(fjVar);
            }
        };
        st stVar = rs1.a;
        return ep4.h(me2.g(ep4VarArr)).l(bd4.s(callable));
    }
}
