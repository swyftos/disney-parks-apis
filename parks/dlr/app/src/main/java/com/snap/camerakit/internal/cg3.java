package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class cg3 implements pq2 {
    public final /* synthetic */ sp5 a;

    public cg3(sp5 sp5Var) {
        this.a = sp5Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        com.snap.camerakit.e.a.b.a aVar = (com.snap.camerakit.e.a.b) obj;
        vc0.j(aVar, "inputResult");
        if (!(aVar instanceof com.snap.camerakit.e.a.b.a)) {
            if (!(aVar instanceof com.snap.camerakit.e.a.b.b)) {
                throw new vh3();
            }
            List listSingletonList = Collections.singletonList(ux4.a(((com.snap.camerakit.e.a.b.b) aVar).a()));
            vc0.i(listSingletonList, "singletonList(element)");
            return bd4.j0(new yz5(listSingletonList, true));
        }
        com.snap.camerakit.e.a.b.a aVar2 = aVar;
        List listA = aVar2.a();
        ArrayList arrayList = new ArrayList(t26.e(listA, 10));
        Iterator it = listA.iterator();
        while (it.hasNext()) {
            arrayList.add(ux4.a((com.snap.camerakit.e.b) it.next()));
        }
        g42 g42VarJ0 = bd4.j0(new yz5(arrayList, aVar2.b() == null));
        bd4 bd4VarA = this.a.a();
        bd4VarA.getClass();
        return g42VarJ0.w(new rq0(bd4VarA).O(new u53(aVar)).v0(ep2.a));
    }
}
