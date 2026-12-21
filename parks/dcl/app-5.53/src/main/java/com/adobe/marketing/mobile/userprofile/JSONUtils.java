package com.adobe.marketing.mobile.userprofile;

import com.adobe.marketing.mobile.services.Log;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
class JSONUtils {
    private static final String CLASS_NAME = "JSONUtils";

    JSONUtils() {
    }

    static Map<String, Object> convertJsonObjectToNestedMap(JSONObject jSONObject) {
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            try {
                Object obj = jSONObject.get(next);
                if (obj instanceof JSONObject) {
                    map.put(next, convertJsonObjectToNestedMap((JSONObject) obj));
                } else if (obj instanceof JSONArray) {
                    Log.error("UserProfile", CLASS_NAME, "Profile Data doesn't support Array value.", new Object[0]);
                } else {
                    map.put(next, obj);
                }
            } catch (Exception e) {
                Log.error("UserProfile", CLASS_NAME, "The value of [%s] is not supported: %s", new Object[]{next, e});
            }
        }
        return map;
    }
}
