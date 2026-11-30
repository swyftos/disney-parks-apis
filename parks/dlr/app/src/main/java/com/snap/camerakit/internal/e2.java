package com.snap.camerakit.internal;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class e2 implements n3 {
    public static final e2 a = new e2();

    @Override // com.snap.camerakit.internal.n3
    public final Object a(Object obj, Object obj2) {
        Map map = (Map) obj;
        y56 y56Var = (y56) obj2;
        vc0.j(map, "selections");
        vc0.j(y56Var, "<name for destructuring parameter 1>");
        tb0 tb0Var = (tb0) y56Var.a;
        kw0 kw0Var = (kw0) y56Var.b;
        y56 y56Var2 = new y56(tb0Var, kw0Var);
        if (map.isEmpty()) {
            return i45.b(y56Var2);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.put(tb0Var, kw0Var);
        return linkedHashMap;
    }
}
