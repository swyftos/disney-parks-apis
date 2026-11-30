package com.adobe.marketing.mobile;

import ed.t;
import ed.v;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import oc.SDKConfig;
import org.json.JSONObject;
import td.n;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class RequestBuilder {
    private static final Map<String, Object> g;
    private String a;
    private String b;
    private final StoreResponsePayloadManager c;
    private final Map<String, Object> d = new HashMap();
    private SDKConfig e;
    private Map<String, Object> f;

    static {
        HashMap map = new HashMap();
        g = map;
        map.put("operation", "update");
    }

    RequestBuilder(v vVar) {
        this.c = new StoreResponsePayloadManager(vVar);
    }

    private KonductorConfig d() {
        String str;
        KonductorConfig konductorConfig = new KonductorConfig();
        String str2 = this.a;
        if (str2 != null && !str2.isEmpty() && (str = this.b) != null && !str.isEmpty()) {
            konductorConfig.a(this.a, this.b);
        }
        return konductorConfig;
    }

    private List<Map<String, Object>> f(List<Event> list) {
        ArrayList arrayList = new ArrayList();
        for (Event event : list) {
            try {
                Map<String, Object> mapB = td.e.b(event.o());
                if (!td.h.a(mapB)) {
                    i(mapB);
                    k(mapB, event);
                    j(mapB, event);
                    if (mapB.containsKey("request")) {
                        mapB.remove("request");
                    }
                    if (mapB.containsKey("config")) {
                        mapB.remove("config");
                    }
                    arrayList.add(mapB);
                }
            } catch (td.a e) {
                t.f("Edge", "RequestBuilder", "Failed to extract and clone data for an experience event (id: %s), skipping. Exception details: %s", event.x(), e.getLocalizedMessage());
            }
        }
        return arrayList;
    }

    private void i(Map<String, Object> map) {
        String str = (String) map.remove("datasetId");
        if (str != null) {
            String strTrim = str.trim();
            if (strTrim.isEmpty()) {
                return;
            }
            Map map2 = (Map) map.get("meta");
            if (map2 == null) {
                map2 = new HashMap();
                map.put("meta", map2);
            }
            HashMap map3 = new HashMap();
            map3.put("datasetId", strTrim);
            map2.put("collect", map3);
        }
    }

    private void j(Map<String, Object> map, Event event) {
        Map map2 = (Map) map.get("xdm");
        if (map2 == null) {
            map2 = new HashMap();
            map.put("xdm", map2);
        }
        map2.put("_id", event.x());
    }

    private void k(Map<String, Object> map, Event event) {
        String strE;
        Map map2 = (Map) map.get("xdm");
        if (map2 == null) {
            map2 = new HashMap();
            map.put("xdm", map2);
        }
        try {
            strE = td.b.e(map2, "timestamp");
        } catch (td.c unused) {
            t.a("Edge", "RequestBuilder", "Unable to read the timestamp from the XDM payload due to unexpected format. Expected String.", new Object[0]);
            strE = null;
        }
        if (strE == null || strE.isEmpty()) {
            map2.put("timestamp", n.e(new Date(event.u())));
        }
    }

    void a(Map<String, Object> map) {
        if (td.h.a(map)) {
            return;
        }
        this.f = map;
    }

    void b(SDKConfig sDKConfig) {
        this.e = sDKConfig;
    }

    void c(Map<String, Object> map) {
        if (td.h.a(map)) {
            return;
        }
        this.d.putAll(map);
    }

    void e(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    JSONObject g(Event event) {
        if (event == null || td.h.a(event.o())) {
            t.a("Edge", "RequestBuilder", "RequestBuilder - Unable to process the consent update request, event/event data is null", new Object[0]);
            return null;
        }
        if (!event.o().containsKey("consents")) {
            t.a("Edge", "RequestBuilder", "Unable to process the consent update request, no consents data", new Object[0]);
            return null;
        }
        Map mapV = td.b.v(Object.class, event.o(), "consents", null);
        if (td.h.a(mapV)) {
            t.a("Edge", "RequestBuilder", "Failed to read consents from event data, not a valid map", new Object[0]);
            return null;
        }
        EdgeConsentUpdate edgeConsentUpdate = new EdgeConsentUpdate(mapV);
        QueryOptions queryOptions = new QueryOptions();
        queryOptions.a(g);
        edgeConsentUpdate.c(queryOptions);
        Map<String, Object> mapV2 = td.b.v(Object.class, this.d, "identityMap", null);
        if (td.h.a(mapV2)) {
            t.a("Edge", "RequestBuilder", "Failed to read identityMap from request payload, not a map", new Object[0]);
        } else {
            edgeConsentUpdate.b(mapV2);
        }
        edgeConsentUpdate.d(new RequestMetadata.Builder().c(d().f()).a());
        return edgeConsentUpdate.a();
    }

    JSONObject h(List<Event> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        EdgeRequest edgeRequest = new EdgeRequest();
        RequestMetadata.Builder builderC = new RequestMetadata.Builder().c(d().f());
        SDKConfig sDKConfig = this.e;
        edgeRequest.b(builderC.d(sDKConfig != null ? sDKConfig.a() : null).b(this.f).e(new StateMetadata(this.c.c()).a()).a());
        edgeRequest.c(this.d);
        return edgeRequest.a(f(list));
    }
}
