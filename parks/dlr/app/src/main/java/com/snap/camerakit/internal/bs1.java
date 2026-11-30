package com.snap.camerakit.internal;

import com.snap.camerakit.lenses.LensesComponent;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class bs1 implements pq2 {
    public final /* synthetic */ LensesComponent.Repository.QueryCriteria a;

    public bs1(LensesComponent.Repository.QueryCriteria queryCriteria) {
        this.a = queryCriteria;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        List list = (List) obj;
        vc0.j(list, "internalLenses");
        Set setSingleton = Collections.singleton(((LensesComponent.Repository.QueryCriteria.ById) this.a).getGroupId());
        vc0.i(setSingleton, "singleton(element)");
        ArrayList arrayListA = cc2.a(list, setSingleton);
        return arrayListA.isEmpty() ? LensesComponent.Repository.Result.None.INSTANCE : new LensesComponent.Repository.Result.Some((LensesComponent.Lens) wy4.o(arrayListA));
    }
}
