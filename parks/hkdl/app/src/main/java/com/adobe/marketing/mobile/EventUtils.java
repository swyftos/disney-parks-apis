package com.adobe.marketing.mobile;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
final class EventUtils {
    EventUtils() {
    }

    static Map<String, Object> a(Event event) {
        return td.b.v(Object.class, event.o(), "config", null);
    }

    static Map<String, Object> b(Map<String, Object> map) {
        String[] strArr = {"edge.configId", "edge.environment", "edge.domain"};
        HashMap map2 = new HashMap();
        for (int i = 0; i < 3; i++) {
            String str = strArr[i];
            td.h.b(map2, str, td.b.q(map, str, null));
        }
        return map2;
    }

    static boolean c(Event event) {
        return "com.adobe.eventType.edge".equalsIgnoreCase(event.w()) && "com.adobe.eventSource.requestContent".equalsIgnoreCase(event.t());
    }

    static boolean d(Event event) {
        return "com.adobe.eventType.edgeIdentity".equalsIgnoreCase(event.w()) && "com.adobe.eventSource.resetComplete".equalsIgnoreCase(event.t());
    }

    static boolean e(Event event) {
        return "com.adobe.eventType.edge".equalsIgnoreCase(event.w()) && "com.adobe.eventSource.updateConsent".equalsIgnoreCase(event.t());
    }
}
