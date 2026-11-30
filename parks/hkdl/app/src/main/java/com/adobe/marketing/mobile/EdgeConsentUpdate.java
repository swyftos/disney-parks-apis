package com.adobe.marketing.mobile;

import com.apptentive.android.sdk.Version;
import ed.t;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class EdgeConsentUpdate {
    private RequestMetadata a;
    private QueryOptions b;
    private Map<String, Object> c;
    private final Map<String, Object> d;

    EdgeConsentUpdate(Map<String, Object> map) {
        this.d = map;
    }

    JSONObject a() {
        if (td.h.a(this.d)) {
            t.a("Edge", "EdgeConsentUpdate", "Invalid consent update request, consents payload was null/empty.", new Object[0]);
            return null;
        }
        HashMap map = new HashMap();
        RequestMetadata requestMetadata = this.a;
        if (requestMetadata != null) {
            td.h.b(map, "meta", requestMetadata.e());
        }
        QueryOptions queryOptions = this.b;
        if (queryOptions != null) {
            td.h.b(map, "query", queryOptions.b());
        }
        td.h.b(map, "identityMap", this.c);
        HashMap map2 = new HashMap();
        map2.put("standard", "Adobe");
        map2.put(Version.TYPE, "2.0");
        map2.put("value", this.d);
        map.put("consent", new ArrayList<Map<String, Object>>(map2) { // from class: com.adobe.marketing.mobile.EdgeConsentUpdate.1
            final /* synthetic */ Map a;

            {
                this.a = map2;
                add(map2);
            }
        });
        return new JSONObject(map);
    }

    void b(Map<String, Object> map) {
        this.c = map;
    }

    void c(QueryOptions queryOptions) {
        this.b = queryOptions;
    }

    void d(RequestMetadata requestMetadata) {
        this.a = requestMetadata;
    }
}
