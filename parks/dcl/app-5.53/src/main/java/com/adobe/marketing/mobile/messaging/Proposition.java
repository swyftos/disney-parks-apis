package com.adobe.marketing.mobile.messaging;

import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.util.DataReader;
import com.adobe.marketing.mobile.util.DataReaderException;
import com.adobe.marketing.mobile.util.MapUtils;
import com.adobe.marketing.mobile.util.StringUtils;
import java.io.Serializable;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class Proposition implements Serializable {
    private static final String PAYLOAD_ID = "id";
    private static final String PAYLOAD_ITEMS = "items";
    private static final String PAYLOAD_SCOPE = "scope";
    private static final String PAYLOAD_SCOPE_DETAILS = "scopeDetails";
    private static final String SELF_TAG = "Proposition";
    private final List<PropositionItem> propositionItems;
    private final String scope;
    private final Map<String, Object> scopeDetails;
    private final String uniqueId;

    public Proposition(String str, String str2, Map<String, Object> map, List<PropositionItem> list) throws MessageRequiredFieldMissingException {
        ArrayList<PropositionItem> arrayList = new ArrayList();
        this.propositionItems = arrayList;
        if (StringUtils.isNullOrEmpty(str) || StringUtils.isNullOrEmpty(str2) || MapUtils.isNullOrEmpty(map) || list == null) {
            throw new MessageRequiredFieldMissingException("Id, scope or scope details is missing");
        }
        this.uniqueId = str;
        this.scope = str2;
        this.scopeDetails = map;
        arrayList.addAll(list);
        for (PropositionItem propositionItem : arrayList) {
            if (propositionItem.propositionReference == null) {
                propositionItem.propositionReference = new SoftReference<>(this);
            }
        }
    }

    public String getUniqueId() {
        return this.uniqueId;
    }

    public List<PropositionItem> getItems() {
        return this.propositionItems;
    }

    public String getScope() {
        return this.scope;
    }

    public int getPriority() {
        Map<String, Object> activity = getActivity();
        if (MapUtils.isNullOrEmpty(activity)) {
            return 0;
        }
        return DataReader.optInt(activity, "priority", 0);
    }

    Map<String, Object> getScopeDetails() {
        return this.scopeDetails;
    }

    String getActivityId() {
        Map<String, Object> activity = getActivity();
        return MapUtils.isNullOrEmpty(activity) ? "" : DataReader.optString(activity, "id", "");
    }

    private Map<String, Object> getActivity() {
        if (MapUtils.isNullOrEmpty(this.scopeDetails)) {
            return null;
        }
        return DataReader.optTypedMap(Object.class, this.scopeDetails, "activity", (Map) null);
    }

    int getRank() {
        if (MapUtils.isNullOrEmpty(this.scopeDetails)) {
            return -1;
        }
        return DataReader.optInt(this.scopeDetails, "rank", -1);
    }

    public static Proposition fromEventData(Map<String, Object> map) {
        try {
            String string = DataReader.getString(map, "id");
            String string2 = DataReader.getString(map, PAYLOAD_SCOPE);
            Map typedMap = DataReader.getTypedMap(Object.class, map, PAYLOAD_SCOPE_DETAILS);
            List listOptTypedListOfMap = DataReader.optTypedListOfMap(Object.class, map, PAYLOAD_ITEMS, new ArrayList());
            ArrayList arrayList = new ArrayList();
            Iterator it = listOptTypedListOfMap.iterator();
            while (it.hasNext()) {
                PropositionItem propositionItemFromRuleConsequenceDetail = PropositionItem.fromRuleConsequenceDetail((Map) it.next());
                if (propositionItemFromRuleConsequenceDetail != null) {
                    arrayList.add(propositionItemFromRuleConsequenceDetail);
                }
            }
            return new Proposition(string, string2, typedMap, arrayList);
        } catch (DataReaderException | MessageRequiredFieldMissingException e) {
            Log.warning(MessagingConstants.LOG_TAG, SELF_TAG, "Exception occurred creating Proposition from event data map: %s", e.getLocalizedMessage());
            return null;
        }
    }

    public Map<String, Object> toEventData() {
        HashMap map = new HashMap();
        map.put("id", this.uniqueId);
        map.put(PAYLOAD_SCOPE, this.scope);
        map.put(PAYLOAD_SCOPE_DETAILS, this.scopeDetails);
        ArrayList arrayList = new ArrayList();
        Iterator<PropositionItem> it = this.propositionItems.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().toEventData());
        }
        map.put(PAYLOAD_ITEMS, arrayList);
        return map;
    }

    public boolean equals(Object obj) {
        if (obj instanceof Proposition) {
            return ((Proposition) obj).getActivityId().equals(getActivityId());
        }
        return false;
    }
}
