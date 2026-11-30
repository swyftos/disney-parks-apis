package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class dv5 implements pq2 {
    public final /* synthetic */ z46 a;

    public dv5(z46 z46Var) {
        this.a = z46Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        List list = (List) obj;
        vc0.j(list, "requests");
        Set setR = wy4.r(list);
        fu0.a.a("DefaultPrefetchHandler", "Submitting [" + setR.size() + "] requests", new Object[0]);
        hx hxVar = this.a.c;
        ArrayList<fl2> arrayList = new ArrayList(setR.size());
        Iterator it = setR.iterator();
        while (it.hasNext()) {
            arrayList.add(hxVar.a(it.next()));
        }
        z46 z46Var = this.a;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (fl2 fl2Var : arrayList) {
            ru0 ru0VarM = z46Var.a.c(fl2Var).c(new cb5(z46Var, fl2Var)).m(new bl5(fl2Var));
            ru0VarM.getClass();
            arrayList2.add(new ro1(ru0VarM));
        }
        il ilVarF = ae2.k(arrayList2).f(oi4.a);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ilVarF.getClass();
        return new kz2(ilVarF, linkedHashSet).C(c15.a);
    }
}
