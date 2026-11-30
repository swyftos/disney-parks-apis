package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class i45 {
    public static int a(int i) {
        if (i < 0) {
            return i;
        }
        if (i < 3) {
            return i + 1;
        }
        return i < 1073741824 ? (int) ((i / 0.75f) + 1.0f) : IntCompanionObject.MAX_VALUE;
    }

    public static Map b(y56 y56Var) {
        vc0.j(y56Var, "pair");
        Map mapSingletonMap = Collections.singletonMap(y56Var.a, y56Var.b);
        vc0.i(mapSingletonMap, "singletonMap(pair.first, pair.second)");
        return mapSingletonMap;
    }

    public static Map c(ArrayList arrayList) {
        int size = arrayList.size();
        if (size == 0) {
            return bi.a;
        }
        if (size == 1) {
            return b((y56) arrayList.get(0));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(a(arrayList.size()));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            y56 y56Var = (y56) it.next();
            linkedHashMap.put(y56Var.a, y56Var.b);
        }
        return linkedHashMap;
    }

    public static Map d(LinkedHashMap linkedHashMap) {
        vc0.j(linkedHashMap, "<this>");
        int size = linkedHashMap.size();
        if (size == 0) {
            return bi.a;
        }
        if (size != 1) {
            return new LinkedHashMap(linkedHashMap);
        }
        Map.Entry entry = (Map.Entry) linkedHashMap.entrySet().iterator().next();
        Map mapSingletonMap = Collections.singletonMap(entry.getKey(), entry.getValue());
        vc0.i(mapSingletonMap, "with(entries.iterator().…ingletonMap(key, value) }");
        return mapSingletonMap;
    }

    public static Map e(y56... y56VarArr) {
        if (y56VarArr.length <= 0) {
            return bi.a;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(a(y56VarArr.length));
        for (y56 y56Var : y56VarArr) {
            linkedHashMap.put(y56Var.a, y56Var.b);
        }
        return linkedHashMap;
    }
}
