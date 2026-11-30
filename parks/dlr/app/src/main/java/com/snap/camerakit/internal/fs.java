package com.snap.camerakit.internal;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class fs implements pq2 {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ Map b;
    public final /* synthetic */ Map c;
    public final /* synthetic */ j25 d;

    public fs(ArrayList arrayList, Map map, Map map2, j25 j25Var) {
        this.a = arrayList;
        this.b = map;
        this.c = map2;
        this.d = j25Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        ViewGroup viewGroup = (ViewGroup) obj;
        vc0.j(viewGroup, "vg");
        ArrayList arrayList = this.a;
        Map map = this.b;
        Map map2 = this.c;
        j25 j25Var = this.d;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int i = 0;
        for (Object obj2 : arrayList) {
            int i2 = i + 1;
            if (i < 0) {
                throw new ArithmeticException("Index overflow has happened.");
            }
            Integer num = (Integer) map.get(Integer.valueOf(i));
            int iIntValue = num != null ? num.intValue() : View.generateViewId();
            Integer num2 = (Integer) map2.get(Integer.valueOf(i));
            arrayList2.add(new y56(Integer.valueOf(i), j25Var.e(viewGroup, Integer.valueOf(i), Integer.valueOf(iIntValue), Integer.valueOf(num2 != null ? num2.intValue() : View.generateViewId()))));
            i = i2;
        }
        return i45.c(arrayList2);
    }
}
