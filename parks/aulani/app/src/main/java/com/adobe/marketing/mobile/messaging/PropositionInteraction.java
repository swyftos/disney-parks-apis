package com.adobe.marketing.mobile.messaging;

import com.adobe.marketing.mobile.MessagingEdgeEventType;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.util.StringUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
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
        Map<String, Object> mapGeneratePropositionDetails = generatePropositionDetails();
        if (mapGeneratePropositionDetails == null) {
            Log.warning(MessagingConstants.LOG_TAG, SELF_TAG, "Unable to create proposition interaction data, proposition details were unable to be generated for this message.", new Object[0]);
            return null;
        }
        HashMap map = new HashMap();
        map.put(this.eventType.getPropositionEventType(), 1);
        HashMap map2 = new HashMap();
        map2.put("propositionEventType", map);
        map2.put("propositions", Collections.singletonList(mapGeneratePropositionDetails));
        return PropositionInteractionXdmUtils.generateXdmMap(map2, this.interaction, this.eventType);
    }

    Map<String, Object> generatePropositionDetails() {
        Object map;
        if (this.propositionInfo == null) {
            Log.warning(MessagingConstants.LOG_TAG, SELF_TAG, "Unable to create proposition details data, PropositionInfo was not found for this message.", new Object[0]);
            return null;
        }
        if (this.eventType == null) {
            Log.warning(MessagingConstants.LOG_TAG, SELF_TAG, "Unable to create proposition details data, MessagingEdgeEventType was not found for this message.", new Object[0]);
            return null;
        }
        HashMap map2 = new HashMap();
        map2.put("id", this.propositionInfo.id);
        map2.put("scope", this.propositionInfo.scope);
        if (this.propositionInfo.scopeDetails == null) {
            map = new HashMap();
        } else {
            map = this.propositionInfo.scopeDetails;
        }
        map2.put("scopeDetails", map);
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
            map2.put("items", arrayList);
        }
        return map2;
    }
}
