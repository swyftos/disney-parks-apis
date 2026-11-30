package com.adobe.marketing.mobile.messaging;

import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.MessagingEdgeEventType;
import com.adobe.marketing.mobile.MobileCore;
import java.util.HashMap;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
final class e0 {
    static void a(String str, MessagingEdgeEventType messagingEdgeEventType, String str2) {
        if (td.m.a(str)) {
            ed.t.a("Messaging", "PropositionHistory", "Ignoring request to record PropositionHistory - activityId is empty.", new Object[0]);
            return;
        }
        HashMap map = new HashMap();
        map.put("eventType", messagingEdgeEventType.getPropositionEventType());
        map.put("id", str);
        if (td.m.a(str2)) {
            str2 = "";
        }
        map.put("action", str2);
        HashMap map2 = new HashMap();
        map2.put("iam", map);
        MobileCore.d(new Event.Builder("Write IAM event to history", "com.adobe.eventType.messaging", "com.adobe.eventSource.eventHistoryWrite", new String[]{"iam.eventType", "iam.id", "iam.action"}).d(map2).a());
    }
}
