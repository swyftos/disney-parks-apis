package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class ss5 extends wi5 {
    public static List b(List list) {
        int size = list.size();
        if (size == 0) {
            return y7.a;
        }
        if (size != 1) {
            return list;
        }
        List listSingletonList = Collections.singletonList(list.get(0));
        vc0.i(listSingletonList, "singletonList(element)");
        return listSingletonList;
    }

    public static List c(Object... objArr) {
        vc0.j(objArr, "elements");
        if (objArr.length <= 0) {
            return y7.a;
        }
        List listAsList = Arrays.asList(objArr);
        vc0.i(listAsList, "asList(this)");
        return listAsList;
    }

    public static List d(Object... objArr) {
        return (List) me2.e(objArr, new ArrayList());
    }
}
