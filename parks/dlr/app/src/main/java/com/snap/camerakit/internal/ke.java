package com.snap.camerakit.internal;

import java.util.Collection;
import java.util.HashMap;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ke implements n3 {
    public static final ke a = new ke();

    @Override // com.snap.camerakit.internal.n3
    public final Object a(Object obj, Object obj2) {
        String str;
        aj3 aj3Var = (aj3) obj;
        aj3 aj3Var2 = (aj3) obj2;
        vc0.j(aj3Var, "response");
        vc0.j(aj3Var2, "cachedResponse");
        String str2 = aj3Var.e;
        if ((str2 == null || str2.length() == 0) && ((str = aj3Var2.e) == null || str.length() == 0)) {
            return new y56(aj3Var, Boolean.FALSE);
        }
        String str3 = aj3Var.e;
        if (str3 == null || str3.length() == 0) {
            return new y56(aj3Var2, Boolean.FALSE);
        }
        String str4 = aj3Var2.e;
        if (str4 == null || str4.length() == 0) {
            return new y56(aj3Var, Boolean.TRUE);
        }
        if (vc0.f(aj3Var.e, aj3Var2.e)) {
            return new y56(aj3Var2, Boolean.FALSE);
        }
        HashMap map = new HashMap(aj3Var2.d.length + aj3Var.d.length, 1.0f);
        c42[] c42VarArr = aj3Var2.d;
        vc0.i(c42VarArr, "cachedResponse.configResults");
        for (c42 c42Var : c42VarArr) {
            String str5 = c42Var.d;
            vc0.i(str5, "result.configId");
            map.put(str5, c42Var);
        }
        c42[] c42VarArr2 = aj3Var.d;
        vc0.i(c42VarArr2, "configResults");
        for (c42 c42Var2 : c42VarArr2) {
            if (c42Var2.m) {
                map.remove(c42Var2.d);
            } else {
                String str6 = c42Var2.d;
                vc0.i(str6, "result.configId");
                map.put(str6, c42Var2);
            }
        }
        Collection collectionValues = map.values();
        vc0.i(collectionValues, "mergedConfigs.values");
        aj3Var.d = (c42[]) collectionValues.toArray(new c42[0]);
        return new y56(aj3Var, Boolean.TRUE);
    }
}
