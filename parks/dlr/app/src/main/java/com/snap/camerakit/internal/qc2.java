package com.snap.camerakit.internal;

import com.snap.camerakit.lenses.LensesComponent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class qc2 implements pq2 {
    public final /* synthetic */ cs1 a;
    public final /* synthetic */ gn4 b;

    public qc2(cs1 cs1Var, gn4 gn4Var) {
        this.a = cs1Var;
        this.b = gn4Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        Set set = (Set) obj;
        vc0.j(set, "factories");
        cs1 cs1Var = this.a;
        gn4 gn4Var = this.b;
        ArrayList arrayList = new ArrayList(set.size());
        Iterator it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(new x61((LensesComponent.RemoteApiService.Factory) it.next(), cs1Var, gn4Var));
        }
        return wy4.r(arrayList);
    }
}
