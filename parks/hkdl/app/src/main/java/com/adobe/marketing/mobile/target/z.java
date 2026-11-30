package com.adobe.marketing.mobile.target;

import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.TimeZone;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class z {
    static Map<String, String> a(String str) {
        if (td.m.a(str)) {
            return null;
        }
        HashMap map = new HashMap();
        for (String str2 : str.split("&")) {
            if (!td.m.a(str2)) {
                String[] strArrSplit = str2.split("=", 2);
                if (strArrSplit.length == 2 && !strArrSplit[0].isEmpty() && !strArrSplit[1].isEmpty()) {
                    map.put(strArrSplit[0], strArrSplit[1]);
                }
            }
        }
        return map;
    }

    static double b() {
        return (((double) TimeZone.getDefault().getOffset(new Date().getTime())) / 1000.0d) / 60.0d;
    }

    static boolean c(Collection<?> collection) {
        return collection == null || collection.isEmpty();
    }

    static boolean d(Map<?, ?> map) {
        return map == null || map.isEmpty();
    }

    static Map<String, String> e(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        Iterator<String> itKeys = jSONObject.keys();
        HashMap map = new HashMap();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            try {
                map.put(next, jSONObject.getString(next));
            } catch (JSONException e) {
                ed.t.f("Target", "TargetUtils", "The value of [%s] is not a string: %s", next, e);
            }
        }
        if (d(map)) {
            return null;
        }
        return map;
    }
}
