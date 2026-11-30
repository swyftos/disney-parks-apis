package com.snap.camerakit.internal;

import com.snap.camerakit.lenses.LensesComponent;
import com.venuenext.vncoredata.utils.Utils;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class ds0 {
    public static final Set a = bu5.d("Accept-Ranges", "Cache-Control", "Content-Language", "Content-Length", "Content-Type", "Date", "ETag", "Expires", "Last-Modified", "Location");

    public static final LensesComponent.HttpHandler.Request a(wb0 wb0Var, g43 g43Var, Map map) {
        String str = wb0Var.a.a;
        kw0 kw0Var = wb0Var.b;
        String str2 = kw0Var instanceof tb0 ? ((tb0) kw0Var).a : Utils.Str.EMPTY_STRING;
        String str3 = g43Var.i;
        for (LensesComponent.HttpHandler.Request.Method method : LensesComponent.HttpHandler.Request.Method.values()) {
            if (vc0.f(method.name(), wb0Var.e)) {
                return new LensesComponent.HttpHandler.Request(str, str2, str3, method, wb0Var.d, map);
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    public static final LinkedHashMap b(b75 b75Var, Map map) throws au2 {
        int iA = i45.a(b75Var.size());
        if (iA < 16) {
            iA = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
        Iterator<E> it = b75Var.iterator();
        while (it.hasNext()) {
            j6 j6Var = (j6) it.next();
            String strW = j6Var.w();
            vc0.j(map, "parameterValues");
            String strU = (String) map.get(j6Var.w());
            if (j6Var.t() && !vc0.f(strU, j6Var.u())) {
                throw new au2("Expected constant header '" + j6Var.w() + "' with value '" + j6Var.u() + "', but found '" + strU + "'.");
            }
            String str = null;
            if (j6Var.t()) {
                strU = j6Var.u();
            } else if (!j6Var.x()) {
                if (strU != null) {
                    if (strU.length() <= 0) {
                        strU = null;
                    }
                    if (strU == null) {
                    }
                }
                throw new au2("Required header '" + j6Var.w() + "' is missing or empty.");
            }
            if (strU != null && strU.length() > 0) {
                str = strU;
            }
            linkedHashMap.put(strW, str);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null) {
                linkedHashMap2.put(key, value);
            }
        }
        return linkedHashMap2;
    }
}
