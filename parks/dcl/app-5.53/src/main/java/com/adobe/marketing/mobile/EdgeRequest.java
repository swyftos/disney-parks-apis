package com.adobe.marketing.mobile;

import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.util.MapUtils;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
class EdgeRequest {
    private static final String JSON_KEY_EVENTS = "events";
    private static final String JSON_KEY_META = "meta";
    private static final String JSON_KEY_XDM = "xdm";
    private static final String LOG_SOURCE = "EdgeRequest";
    private RequestMetadata metadata;
    private Map<String, Object> xdmPayloads;

    EdgeRequest() {
    }

    void setRequestMetadata(RequestMetadata requestMetadata) {
        this.metadata = requestMetadata;
    }

    void setXdmPayloads(Map<String, Object> map) {
        this.xdmPayloads = map;
    }

    JSONObject asJsonObject(List<Map<String, Object>> list) {
        if (list == null || list.isEmpty()) {
            Log.warning("Edge", LOG_SOURCE, "Unable to create Edge Request with no Events.", new Object[0]);
            return null;
        }
        HashMap map = new HashMap();
        MapUtils.putIfNotEmpty(map, JSON_KEY_XDM, this.xdmPayloads);
        map.put(JSON_KEY_EVENTS, list);
        RequestMetadata requestMetadata = this.metadata;
        if (requestMetadata != null) {
            MapUtils.putIfNotEmpty(map, JSON_KEY_META, requestMetadata.toObjectMap());
        }
        try {
            return new JSONObject(map);
        } catch (NullPointerException e) {
            Log.warning("Edge", LOG_SOURCE, "Unable to create Edge Request with null keys: %s", e.getLocalizedMessage());
            return null;
        }
    }
}
