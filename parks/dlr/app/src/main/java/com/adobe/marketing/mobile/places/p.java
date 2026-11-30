package com.adobe.marketing.mobile.places;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import ld.t;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
public class p {
    public static List<h> a(List<Map> list) {
        ArrayList arrayList = new ArrayList();
        for (Map map : list) {
            h hVar = new h(ae.b.q(map, "regionid", null), ae.b.q(map, "regionname", null), ae.b.m(map, "latitude", 0.0d), ae.b.m(map, "longitude", 0.0d), ae.b.o(map, "radius", 0), ae.b.q(map, "libraryid", null), ae.b.o(map, "weight", 0), ae.b.s(map, "regionmetadata", null));
            hVar.i(ae.b.l(map, "useriswithin", false));
            arrayList.add(hVar);
        }
        return arrayList;
    }

    static List<Map<String, Object>> b(List<h> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<h> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().k());
        }
        return arrayList;
    }

    static Map<String, String> c(JSONObject jSONObject) {
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            try {
                Object obj = jSONObject.get(next);
                if ((obj instanceof JSONObject) || (obj instanceof JSONArray)) {
                    t.f("Places", "PlacesUtil", String.format("Ignoring POI metadata with key: %s which contains invalid datatype.", next), new Object[0]);
                } else {
                    map.put(next, obj.toString());
                }
            } catch (Exception e) {
                t.f("Places", "PlacesUtil", "The value of [%s] is not supported: %s", next, e);
            }
        }
        return map;
    }

    public static boolean d(double d) {
        return d >= -90.0d && d <= 90.0d;
    }

    public static boolean e(double d) {
        return d >= -180.0d && d <= 180.0d;
    }
}
