package com.adobe.marketing.mobile.messaging;

import com.adobe.marketing.mobile.MessagingEdgeEventType;
import com.adobe.marketing.mobile.notificationbuilder.PushTemplateConstants;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.util.StringUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
class PropositionInteraction {
    private static final String SELF_TAG = "PropositionInteraction";
    private final MessagingEdgeEventType eventType;
    private final String interaction;
    private final String itemId;
    private final PropositionInfo propositionInfo;
    private final List<String> tokens;

    PropositionInteraction(MessagingEdgeEventType messagingEdgeEventType, String str, PropositionInfo propositionInfo, String str2, List<String> list) {
        this.eventType = messagingEdgeEventType;
        this.interaction = str;
        this.propositionInfo = propositionInfo;
        this.itemId = str2;
        this.tokens = list;
    }

    Map<String, Object> getPropositionInteractionXDM() {
        if (this.propositionInfo == null) {
            Log.warning(MessagingConstants.LOG_TAG, SELF_TAG, "Unable to create proposition interaction data, PropositionInfo was not found for this message.", new Object[0]);
            return null;
        }
        if (this.eventType == null) {
            Log.warning(MessagingConstants.LOG_TAG, SELF_TAG, "Unable to create proposition interaction data, MessagingEdgeEventType was not found for this message.", new Object[0]);
            return null;
        }
        HashMap map = new HashMap();
        map.put("id", this.propositionInfo.id);
        map.put("scope", this.propositionInfo.scope);
        Object map2 = this.propositionInfo.scopeDetails;
        if (map2 == null) {
            map2 = new HashMap();
        }
        map.put("scopeDetails", map2);
        if (!StringUtils.isNullOrEmpty(this.itemId)) {
            HashMap map3 = new HashMap();
            map3.put("id", this.itemId);
            if (!MessagingUtils.isNullOrEmpty(this.tokens)) {
                HashMap map4 = new HashMap();
                map4.put("tokens", String.join(",", this.tokens));
                map3.put("characteristics", map4);
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(map3);
            map.put("items", arrayList);
        }
        HashMap map5 = new HashMap();
        map5.put(this.eventType.getPropositionEventType(), 1);
        HashMap map6 = new HashMap();
        map6.put("propositionEventType", map5);
        map6.put("propositions", Collections.singletonList(map));
        if (!StringUtils.isNullOrEmpty(this.interaction)) {
            HashMap map7 = new HashMap();
            MessagingEdgeEventType messagingEdgeEventType = this.eventType;
            if (messagingEdgeEventType == MessagingEdgeEventType.INTERACT) {
                map7.put("id", this.interaction);
                map7.put(PushTemplateConstants.ActionButtons.LABEL, this.interaction);
            } else if (messagingEdgeEventType == MessagingEdgeEventType.SUPPRESS_DISPLAY) {
                map7.put("reason", this.interaction);
            }
            if (!map7.isEmpty()) {
                map6.put("propositionAction", map7);
            }
        }
        HashMap map8 = new HashMap();
        map8.put("decisioning", map6);
        HashMap map9 = new HashMap();
        map9.put("eventType", this.eventType.toString());
        map9.put("_experience", map8);
        return map9;
    }
}
