package com.adobe.marketing.mobile;

import ed.t;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
final class Utils {
    private Utils() {
    }

    static List<Map<String, Object>> a(List<Map<String, Object>> list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<Map<String, Object>> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(b(it.next()));
        }
        return arrayList;
    }

    static Map<String, Object> b(Map<String, Object> map) {
        try {
            return td.e.b(map);
        } catch (td.a e) {
            t.a("Edge", "Utils", "Unable to deep copy map. CloneFailedException: %s", e.getLocalizedMessage());
            return null;
        }
    }

    static List<Map<String, Object>> c(JSONArray jSONArray) {
        Object obj;
        if (jSONArray == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            try {
                obj = jSONArray.get(i);
            } catch (JSONException unused) {
                t.a("Edge", "Utils", "Unable to convert jsonObject to List for index %d, skipping.", Integer.valueOf(i));
                obj = null;
            }
            if (obj != null && (obj instanceof JSONObject)) {
                try {
                    arrayList.add(td.g.e((JSONObject) obj));
                } catch (JSONException unused2) {
                    t.a("Edge", "Utils", "Unable to convert jsonObject to Map for index %d, skipping.", Integer.valueOf(i));
                }
            }
        }
        return arrayList;
    }
}
