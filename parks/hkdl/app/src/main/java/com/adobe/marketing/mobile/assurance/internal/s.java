package com.adobe.marketing.mobile.assurance.internal;

import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.MobileCore;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class s implements q {
    s() {
    }

    @Override // com.adobe.marketing.mobile.assurance.internal.q
    public void a() {
    }

    @Override // com.adobe.marketing.mobile.assurance.internal.q
    public void b() {
    }

    @Override // com.adobe.marketing.mobile.assurance.internal.q
    public String c() {
        return "fakeEvent";
    }

    @Override // com.adobe.marketing.mobile.assurance.internal.q
    public void d(k kVar) {
        HashMap<String, Object> mapA = kVar.a();
        if (mapA == null || mapA.isEmpty()) {
            ed.t.f("Assurance", "AssurancePluginFakeEventGenerator", "empty details obtained, Ignoring to generate fake event to eventHub", new Object[0]);
            return;
        }
        if (!(mapA.get("eventName") instanceof String)) {
            ed.t.f("Assurance", "AssurancePluginFakeEventGenerator", "Event name is invalid, Ignoring to generate fake event to eventHub", new Object[0]);
            return;
        }
        if (!(mapA.get("eventType") instanceof String)) {
            ed.t.f("Assurance", "AssurancePluginFakeEventGenerator", "Event type is invalid, Ignoring to generate fake event to eventHub", new Object[0]);
            return;
        }
        if (!(mapA.get("eventSource") instanceof String)) {
            ed.t.f("Assurance", "AssurancePluginFakeEventGenerator", "Event source is invalid, Ignoring to generate fake event to eventHub", new Object[0]);
            return;
        }
        Map<String, Object> map = new HashMap<>();
        if (mapA.get("eventData") instanceof Map) {
            map = (Map) mapA.get("eventData");
        }
        MobileCore.d(new Event.Builder((String) mapA.get("eventName"), (String) mapA.get("eventType"), (String) mapA.get("eventSource")).d(map).a());
    }

    @Override // com.adobe.marketing.mobile.assurance.internal.q
    public void e(x xVar) {
    }

    @Override // com.adobe.marketing.mobile.assurance.internal.q
    public String f() {
        return "com.adobe.griffon.mobile";
    }

    @Override // com.adobe.marketing.mobile.assurance.internal.q
    public void g(int i) {
    }
}
