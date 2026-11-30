package com.adobe.marketing.mobile.messaging;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class h implements m0 {
    private Map<String, Object> a;
    private String b;

    h(JSONObject jSONObject) {
        try {
            this.b = jSONObject.getString("operation");
            this.a = td.g.e(jSONObject.getJSONObject("content"));
        } catch (Exception e) {
            ed.t.e("Messaging", "EventHistoryOperationSchemaData", "Error parsing EventHistoryOperationSchemaData: %s", e.getMessage());
        }
    }

    String a() {
        return td.b.q(this.a, "iam.id", null);
    }

    String b() {
        return td.b.q(this.a, "iam.eventType", null);
    }
}
