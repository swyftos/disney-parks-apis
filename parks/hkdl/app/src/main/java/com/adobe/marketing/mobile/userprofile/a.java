package com.adobe.marketing.mobile.userprofile;

import ed.t;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class a {
    static Map<String, Object> a(JSONObject jSONObject) {
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            try {
                Object obj = jSONObject.get(next);
                if (obj instanceof JSONObject) {
                    map.put(next, a((JSONObject) obj));
                } else if (obj instanceof JSONArray) {
                    t.b("UserProfile", "JSONUtils", "Profile Data doesn't support Array value.", new Object[0]);
                } else {
                    map.put(next, obj);
                }
            } catch (Exception e) {
                t.b("UserProfile", "JSONUtils", "The value of [%s] is not supported: %s", next, e);
            }
        }
        return map;
    }
}
