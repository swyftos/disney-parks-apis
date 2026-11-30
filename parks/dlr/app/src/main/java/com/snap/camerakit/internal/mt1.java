package com.snap.camerakit.internal;

import com.wdpr.ee.ra.rahybrid.server.HybridContentServer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class mt1 implements pq2 {
    public final /* synthetic */ t34 a;

    public mt1(t34 t34Var) {
        this.a = t34Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        wb0 wb0Var = (wb0) obj;
        vc0.j(wb0Var, "request");
        Set<Map.Entry> setEntrySet = this.a.f.entrySet();
        vc0.i(setEntrySet, "appliedAdjustmentUriBoundBinaryRelays.entries");
        t34 t34Var = this.a;
        ArrayList arrayList = new ArrayList(setEntrySet.size());
        for (Map.Entry entry : setEntrySet) {
            vc0.i(entry, "(layer, uriToSubject)");
            ek0.b.a aVar = (ek0.b.a) entry.getKey();
            Map map = (Map) entry.getValue();
            vc0.i(map, "uriToSubject");
            ArrayList arrayList2 = new ArrayList();
            for (Map.Entry entry2 : map.entrySet()) {
                b52 b52VarN = (vc0.f((String) entry2.getKey(), wb0Var.c) && vc0.f(wb0Var.e, HybridContentServer.WebRequestMethodType.GET)) ? ((gy) entry2.getValue()).q0(new k91(wb0Var)).N(new pj1(t34Var, aVar)) : null;
                if (b52VarN != null) {
                    arrayList2.add(b52VarN);
                }
            }
            arrayList.add(arrayList2);
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            wt.f((Iterable) it.next(), arrayList3);
        }
        if (arrayList3.isEmpty()) {
            return lt5.a;
        }
        bd4[] bd4VarArr = (bd4[]) arrayList3.toArray(new bd4[0]);
        qo2[] qo2VarArr = (qo2[]) Arrays.copyOf(bd4VarArr, bd4VarArr.length);
        return bd4.G(qo2VarArr).z(oi4.a, qo2VarArr.length, ae2.a);
    }
}
