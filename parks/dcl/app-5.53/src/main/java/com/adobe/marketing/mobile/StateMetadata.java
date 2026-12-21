package com.adobe.marketing.mobile;

import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.util.JSONUtils;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
class StateMetadata {
    private static final String JSON_KEY_ENTRIES = "entries";
    private static final String LOG_SOURCE = "StateMetadata";
    private final JSONObject metadataPayload = new JSONObject();

    StateMetadata(Map<String, StoreResponsePayload> map) {
        if (map == null) {
            Log.debug("Edge", LOG_SOURCE, "Cannot init StateMetadata, payloadMap is null.", new Object[0]);
            return;
        }
        JSONArray jSONArray = new JSONArray();
        Iterator<StoreResponsePayload> it = map.values().iterator();
        while (it.hasNext()) {
            JSONObject jsonObject = it.next().toJsonObject();
            if (jsonObject != null) {
                jsonObject.remove("expiryDate");
                jSONArray.put(jsonObject);
            }
        }
        try {
            if (jSONArray.length() != 0) {
                this.metadataPayload.put(JSON_KEY_ENTRIES, jSONArray);
            }
        } catch (JSONException e) {
            Log.debug("Edge", LOG_SOURCE, "Could not add payload array to entries: %s", e.getLocalizedMessage());
        }
    }

    Map<String, Object> toObjectMap() {
        try {
            return JSONUtils.toMap(this.metadataPayload);
        } catch (JSONException e) {
            Log.debug("Edge", LOG_SOURCE, "Unable to create Object map for StateMetadata due to JSONException: %s", e.getLocalizedMessage());
            return null;
        }
    }
}
