package com.adobe.marketing.mobile.messaging;

import com.adobe.marketing.mobile.MessagingEdgeEventType;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class i0 {
    static Map<String, Object> a(Map<String, Object> map, String str, MessagingEdgeEventType messagingEdgeEventType) {
        if (!td.m.a(str)) {
            Map<String, String> mapB = b(str, messagingEdgeEventType);
            if (!mapB.isEmpty()) {
                map.put("propositionAction", mapB);
            }
        }
        HashMap map2 = new HashMap();
        map2.put("decisioning", map);
        HashMap map3 = new HashMap();
        map3.put("eventType", messagingEdgeEventType.toString());
        map3.put("_experience", map2);
        return map3;
    }

    private static Map<String, String> b(String str, MessagingEdgeEventType messagingEdgeEventType) {
        HashMap map = new HashMap();
        if (messagingEdgeEventType == MessagingEdgeEventType.INTERACT) {
            map.put("id", str);
            map.put("label", str);
            return map;
        }
        if (messagingEdgeEventType == MessagingEdgeEventType.SUPPRESS_DISPLAY) {
            map.put("reason", str);
        }
        return map;
    }
}
