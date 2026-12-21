package com.adobe.marketing.mobile;

import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.util.CloneFailedException;
import com.adobe.marketing.mobile.util.EventDataUtils;
import com.adobe.marketing.mobile.util.JSONUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
final class Utils {
    private static final String LOG_SOURCE = "Utils";

    private Utils() {
    }

    static List<Map<String, Object>> toListOfMaps(JSONArray jSONArray) {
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
                Log.debug("Edge", LOG_SOURCE, "Unable to convert jsonObject to List for index %d, skipping.", Integer.valueOf(i));
                obj = null;
            }
            if (obj != null && (obj instanceof JSONObject)) {
                try {
                    arrayList.add(JSONUtils.toMap((JSONObject) obj));
                } catch (JSONException unused2) {
                    Log.debug("Edge", LOG_SOURCE, "Unable to convert jsonObject to Map for index %d, skipping.", Integer.valueOf(i));
                }
            }
        }
        return arrayList;
    }

    static Map<String, Object> deepCopy(Map<String, Object> map) {
        try {
            return EventDataUtils.clone(map);
        } catch (CloneFailedException e) {
            Log.debug("Edge", LOG_SOURCE, "Unable to deep copy map. CloneFailedException: %s", e.getLocalizedMessage());
            return null;
        }
    }

    static List<Map<String, Object>> deepCopy(List<Map<String, Object>> list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<Map<String, Object>> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(deepCopy(it.next()));
        }
        return arrayList;
    }
}
