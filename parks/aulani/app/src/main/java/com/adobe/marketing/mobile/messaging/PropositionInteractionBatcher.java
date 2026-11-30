package com.adobe.marketing.mobile.messaging;

import com.adobe.marketing.mobile.MessagingEdgeEventType;
import com.adobe.marketing.mobile.services.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
class PropositionInteractionBatcher {
    private static final String SELF_TAG = "BatchedPropositionInteraction";
    private final MessagingEdgeEventType eventType;
    private final String interaction;
    private final List<PropositionItem> propositionItems;

    PropositionInteractionBatcher(MessagingEdgeEventType messagingEdgeEventType, String str, List<PropositionItem> list) {
        this.eventType = messagingEdgeEventType;
        this.interaction = str;
        this.propositionItems = list;
    }

    Map<String, Object> generateBatchedXdmMap() {
        List<PropositionItem> list = this.propositionItems;
        if (list == null || list.isEmpty()) {
            Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "Cannot generate batched interaction XDM, proposition items collection is null or empty.", new Object[0]);
            return null;
        }
        if (this.eventType == null) {
            Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "Cannot generate batched interaction XDM, MessagingEdgeEventType was not found for this message.", new Object[0]);
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (PropositionItem propositionItem : this.propositionItems) {
            if (propositionItem != null) {
                if (propositionItem.propositionReference == null || propositionItem.propositionReference.get() == null) {
                    Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "Cannot include proposition item (%s) in batched interaction, proposition reference is not available.", propositionItem.getItemId());
                } else {
                    PropositionInfo propositionInfoCreateFromProposition = PropositionInfo.createFromProposition(propositionItem.getProposition());
                    if (propositionInfoCreateFromProposition == null) {
                        Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "Cannot include proposition item (%s) in batched interaction, could not create PropositionInfo.", propositionItem.getItemId());
                    } else {
                        arrayList.add(propositionInfoCreateFromProposition);
                        arrayList2.add(propositionItem.getItemId());
                    }
                }
            }
        }
        if (arrayList.isEmpty()) {
            Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "Cannot generate batched interaction XDM, no valid proposition items found.", new Object[0]);
            return null;
        }
        return getPropositionInteractionXDM(arrayList, arrayList2);
    }

    private Map<String, Object> getPropositionInteractionXDM(List<PropositionInfo> list, List<String> list2) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i < list.size()) {
            arrayList.add(new PropositionInteraction(this.eventType, this.interaction, list.get(i), i < list2.size() ? list2.get(i) : null, null));
            i++;
        }
        List<Map<String, Object>> listGeneratePropositionDetailsList = generatePropositionDetailsList(arrayList);
        if (MessagingUtils.isNullOrEmpty(listGeneratePropositionDetailsList)) {
            Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "Unable to create batched proposition interaction data, no valid proposition details found.", new Object[0]);
            return Collections.emptyMap();
        }
        HashMap map = new HashMap();
        map.put(this.eventType.getPropositionEventType(), 1);
        HashMap map2 = new HashMap();
        map2.put("propositionEventType", map);
        map2.put("propositions", listGeneratePropositionDetailsList);
        return PropositionInteractionXdmUtils.generateXdmMap(map2, this.interaction, this.eventType);
    }

    private List<Map<String, Object>> generatePropositionDetailsList(List<PropositionInteraction> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<PropositionInteraction> it = list.iterator();
        while (it.hasNext()) {
            Map<String, Object> mapGeneratePropositionDetails = it.next().generatePropositionDetails();
            if (mapGeneratePropositionDetails == null) {
                Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "Invalid PropositionInteraction, unable to create proposition details.", new Object[0]);
            } else {
                arrayList.add(mapGeneratePropositionDetails);
            }
        }
        return arrayList;
    }
}
