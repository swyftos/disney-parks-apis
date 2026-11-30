package com.snap.camerakit.internal;

import com.snap.camerakit.lenses.LensesComponent;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ai1 implements pq2 {
    public final /* synthetic */ LensesComponent.Repository.QueryCriteria a;

    public ai1(LensesComponent.Repository.QueryCriteria queryCriteria) {
        this.a = queryCriteria;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        Object[] objArr = (Object[]) obj;
        vc0.e(objArr, "it");
        List listAsList = Arrays.asList(objArr);
        vc0.i(listAsList, "asList(this)");
        ArrayList arrayList = new ArrayList(listAsList.size());
        for (Object obj2 : listAsList) {
            if (obj2 == null) {
                throw new q94();
            }
            arrayList.add(obj2);
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            wt.f((Iterable) it.next(), arrayList2);
        }
        ArrayList arrayListA = cc2.a(arrayList2, ((LensesComponent.Repository.QueryCriteria.Available) this.a).getGroupIds());
        return arrayListA.isEmpty() ? LensesComponent.Repository.Result.None.INSTANCE : new LensesComponent.Repository.Result.Some(arrayListA);
    }
}
