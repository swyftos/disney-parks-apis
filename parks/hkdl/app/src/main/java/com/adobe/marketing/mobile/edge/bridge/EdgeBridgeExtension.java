package com.adobe.marketing.mobile.edge.bridge;

import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.Extension;
import com.adobe.marketing.mobile.ExtensionApi;
import com.adobe.marketing.mobile.ExtensionEventListener;
import ed.t;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import td.e;
import td.h;
import td.m;
import td.n;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class EdgeBridgeExtension extends Extension {
    protected EdgeBridgeExtension(ExtensionApi extensionApi) {
        super(extensionApi);
    }

    private Map<String, String> k(Map<String, Object> map) {
        HashMap map2 = new HashMap();
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            if (entry.getValue() instanceof String) {
                map2.put(entry.getKey(), (String) entry.getValue());
            }
        }
        return map2;
    }

    private void l(Map<String, Object> map, Event event) {
        Map<String, Object> mapM = m(map);
        if (mapM == null) {
            t.f("EdgeBridge", "EdgeBridgeExtension", "Event '" + event.x() + "' did not contain any mappable data. Experience event not dispatched.", new Object[0]);
            return;
        }
        HashMap map2 = new HashMap();
        map2.put("eventType", "analytics.track");
        map2.put("timestamp", n.e(new Date(event.u())));
        HashMap map3 = new HashMap();
        map3.put("xdm", map2);
        map3.put("data", mapM);
        a().e(new Event.Builder("Edge Bridge Request", "com.adobe.eventType.edge", "com.adobe.eventSource.requestContent").b(event).d(map3).a());
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected String b() {
        return "Edge Bridge";
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected String e() {
        return "com.adobe.edge.bridge";
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected String f() {
        return "3.0.1";
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected void g() {
        a().j("com.adobe.eventType.generic.track", "com.adobe.eventSource.requestContent", new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.edge.bridge.b
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void a(Event event) {
                this.a.o(event);
            }
        });
        a().j("com.adobe.eventType.rulesEngine", "com.adobe.eventSource.responseContent", new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.edge.bridge.c
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void a(Event event) {
                this.a.n(event);
            }
        });
    }

    void j(Map<String, Object> map) {
        map.put("cp", d.b());
        String strA = d.a();
        if (m.a(strA)) {
            return;
        }
        Map mapV = td.b.v(Object.class, map, "contextData", new HashMap());
        if (mapV.isEmpty()) {
            map.put("contextData", mapV);
        }
        mapV.put("a.AppID", strA);
    }

    Map<String, Object> m(Map<String, Object> map) {
        boolean z;
        boolean z2;
        try {
            Map<String, Object> mapB = e.b(map);
            if (h.a(mapB)) {
                return null;
            }
            HashMap map2 = new HashMap();
            Map<String, Object> mapV = td.b.v(Object.class, mapB, "contextdata", null);
            mapB.remove("contextdata");
            String strQ = td.b.q(mapB, "action", null);
            mapB.remove("action");
            String strQ2 = td.b.q(mapB, "state", null);
            mapB.remove("state");
            boolean zA = m.a(strQ);
            boolean zA2 = m.a(strQ2);
            if (h.a(mapB) && h.a(mapV) && zA && zA2) {
                return null;
            }
            if (h.a(mapV)) {
                z = zA;
                z2 = zA2;
            } else {
                Map<String, String> mapK = k(mapV);
                HashMap map3 = new HashMap();
                HashMap map4 = new HashMap();
                Iterator<Map.Entry<String, String>> it = mapK.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry<String, String> next = it.next();
                    String key = next.getKey();
                    String value = next.getValue();
                    it = it;
                    zA = zA;
                    if (m.a(key)) {
                        t.a("EdgeBridge", "EdgeBridgeExtension", "formatData - Dropping Key(" + key + ") with Value(" + ((Object) value) + "). Key must be a non-empty String.", new Object[0]);
                    } else {
                        if (key.startsWith("&&")) {
                            String strSubstring = key.substring(2);
                            if (m.a(strSubstring)) {
                                t.a("EdgeBridge", "EdgeBridgeExtension", "formatData - Dropping Key(" + key + " -> " + strSubstring + ") with Value(" + ((Object) value) + "). Key must be a non-empty String.", new Object[0]);
                            } else {
                                map3.put(strSubstring, value);
                            }
                        } else {
                            map4.put(key, value);
                        }
                        zA2 = zA2;
                    }
                }
                z = zA;
                z2 = zA2;
                if (!map3.isEmpty()) {
                    map2.putAll(map3);
                }
                if (!map4.isEmpty()) {
                    map2.put("contextData", map4);
                }
            }
            if (!z) {
                map2.put("linkName", strQ);
                map2.put("linkType", "other");
            }
            if (!z2) {
                map2.put("pageName", strQ2);
            }
            if (!map2.isEmpty()) {
                j(map2);
                HashMap map5 = new HashMap();
                map5.put("analytics", map2);
                mapB.put("__adobe", map5);
            }
            return mapB;
        } catch (td.a e) {
            t.f("EdgeBridge", "EdgeBridgeExtension", "Failed to format data due to map clone failure: " + e.getMessage(), new Object[0]);
            return null;
        }
    }

    void n(Event event) {
        Map<String, Object> mapO = event.o();
        if (h.a(mapO)) {
            t.e("EdgeBridge", "EdgeBridgeExtension", "Ignoring Rules Engine response event with id '%s': event data is missing or empty.", event.x());
            return;
        }
        Map mapV = td.b.v(Object.class, mapO, "triggeredconsequence", null);
        if (h.a(mapV)) {
            t.e("EdgeBridge", "EdgeBridgeExtension", "Ignoring Rule Engine response event with id '%s': consequence data is invalid or empty.", event.x());
            return;
        }
        if ("an".equals(td.b.q(mapV, "type", null))) {
            if (m.a(td.b.q(mapV, "id", null))) {
                t.e("EdgeBridge", "EdgeBridgeExtension", "Ignoring Rule Engine response event with id '%s': consequence id is invalid or empty.", event.x());
                return;
            }
            Map<String, Object> mapV2 = td.b.v(Object.class, mapV, "detail", null);
            if (h.a(mapV2)) {
                t.e("EdgeBridge", "EdgeBridgeExtension", "Ignoring Rule Engine response event with id '%s': consequence detail is invalid or empty.", event.x());
            } else {
                l(mapV2, event);
            }
        }
    }

    void o(Event event) {
        Map<String, Object> mapO = event.o();
        if (h.a(mapO)) {
            t.e("EdgeBridge", "EdgeBridgeExtension", "Unable to handle track request event with id '%s': event data is missing or empty.", event.x());
        } else {
            l(mapO, event);
        }
    }
}
