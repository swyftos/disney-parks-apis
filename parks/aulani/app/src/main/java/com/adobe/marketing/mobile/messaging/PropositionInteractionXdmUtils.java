package com.adobe.marketing.mobile.messaging;

import com.adobe.marketing.mobile.MessagingEdgeEventType;
import com.adobe.marketing.mobile.util.StringUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
class PropositionInteractionXdmUtils {
    PropositionInteractionXdmUtils() {
    }

    static Map<String, Object> generateXdmMap(Map<String, Object> map, String str, MessagingEdgeEventType messagingEdgeEventType) {
        if (!StringUtils.isNullOrEmpty(str)) {
            Map<String, String> propositionActionMap = getPropositionActionMap(str, messagingEdgeEventType);
            if (!propositionActionMap.isEmpty()) {
                map.put("propositionAction", propositionActionMap);
            }
        }
        HashMap map2 = new HashMap();
        map2.put("decisioning", map);
        HashMap map3 = new HashMap();
        map3.put("eventType", messagingEdgeEventType.toString());
        map3.put("_experience", map2);
        return map3;
    }

    private static Map<String, String> getPropositionActionMap(String str, MessagingEdgeEventType messagingEdgeEventType) {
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
