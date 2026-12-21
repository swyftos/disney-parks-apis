package com.adobe.marketing.mobile.messaging;

import com.adobe.marketing.mobile.services.Log;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
class PropositionPayload implements Serializable {
    private static final String SELF_TAG = "PropositionPayload";
    final List<PayloadItem> items = new ArrayList();
    final PropositionInfo propositionInfo;

    private PropositionPayload(PropositionInfo propositionInfo, List<Map<String, Object>> list) {
        this.propositionInfo = propositionInfo;
        Iterator<Map<String, Object>> it = list.iterator();
        while (it.hasNext()) {
            try {
                this.items.add(new PayloadItem(it.next()));
            } catch (Exception e) {
                Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "Unable to create a PayloadItem, an exception occurred: %s.", e.getLocalizedMessage());
            }
        }
    }

    static PropositionPayload create(PropositionInfo propositionInfo, List<Map<String, Object>> list) {
        if (propositionInfo == null || MessagingUtils.isNullOrEmpty(list)) {
            return null;
        }
        return new PropositionPayload(propositionInfo, list);
    }
}
