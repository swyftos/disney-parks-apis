package com.adobe.marketing.mobile;

import ed.t;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class EdgeRequest {
    private RequestMetadata a;
    private Map<String, Object> b;

    EdgeRequest() {
    }

    JSONObject a(List<Map<String, Object>> list) {
        if (list == null || list.isEmpty()) {
            t.f("Edge", "EdgeRequest", "Unable to create Edge Request with no Events.", new Object[0]);
            return null;
        }
        HashMap map = new HashMap();
        td.h.b(map, "xdm", this.b);
        map.put("events", list);
        RequestMetadata requestMetadata = this.a;
        if (requestMetadata != null) {
            td.h.b(map, "meta", requestMetadata.e());
        }
        try {
            return new JSONObject(map);
        } catch (NullPointerException e) {
            t.f("Edge", "EdgeRequest", "Unable to create Edge Request with null keys: %s", e.getLocalizedMessage());
            return null;
        }
    }

    void b(RequestMetadata requestMetadata) {
        this.a = requestMetadata;
    }

    void c(Map<String, Object> map) {
        this.b = map;
    }
}
