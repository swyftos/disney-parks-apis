package com.adobe.marketing.mobile;

import ed.t;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class StateMetadata {
    private final JSONObject a = new JSONObject();

    StateMetadata(Map<String, StoreResponsePayload> map) {
        if (map == null) {
            t.a("Edge", "StateMetadata", "Cannot init StateMetadata, payloadMap is null.", new Object[0]);
            return;
        }
        JSONArray jSONArray = new JSONArray();
        Iterator<StoreResponsePayload> it = map.values().iterator();
        while (it.hasNext()) {
            JSONObject jSONObjectE = it.next().e();
            if (jSONObjectE != null) {
                jSONObjectE.remove("expiryDate");
                jSONArray.put(jSONObjectE);
            }
        }
        try {
            if (jSONArray.length() != 0) {
                this.a.put("entries", jSONArray);
            }
        } catch (JSONException e) {
            t.a("Edge", "StateMetadata", "Could not add payload array to entries: %s", e.getLocalizedMessage());
        }
    }

    Map<String, Object> a() {
        try {
            return td.g.e(this.a);
        } catch (JSONException e) {
            t.a("Edge", "StateMetadata", "Unable to create Object map for StateMetadata due to JSONException: %s", e.getLocalizedMessage());
            return null;
        }
    }
}
