package com.adobe.marketing.mobile.messaging;

import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.EventType;
import com.adobe.marketing.mobile.MessagingEdgeEventType;
import com.adobe.marketing.mobile.MobileCore;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.util.StringUtils;
import java.util.HashMap;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
final class PropositionHistory {
    private static final String SELF_TAG = "PropositionHistory";

    private PropositionHistory() {
    }

    static void record(String str, MessagingEdgeEventType messagingEdgeEventType, String str2) {
        if (StringUtils.isNullOrEmpty(str)) {
            Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "Ignoring request to record PropositionHistory - activityId is empty.", new Object[0]);
            return;
        }
        HashMap map = new HashMap();
        map.put("eventType", messagingEdgeEventType.getPropositionEventType());
        map.put("id", str);
        if (StringUtils.isNullOrEmpty(str2)) {
            str2 = "";
        }
        map.put("action", str2);
        HashMap map2 = new HashMap();
        map2.put("iam", map);
        MobileCore.dispatchEvent(new Event.Builder("Write IAM event to history", EventType.MESSAGING, "com.adobe.eventSource.eventHistoryWrite", new String[]{"iam.eventType", "iam.id", "iam.action"}).setEventData(map2).build());
    }
}
