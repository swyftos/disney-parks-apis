package com.adobe.marketing.mobile.messaging;

import com.adobe.marketing.mobile.util.DataReader;
import com.adobe.marketing.mobile.util.MapUtils;
import com.adobe.marketing.mobile.util.StringUtils;
import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
class PropositionInfo implements Serializable {
    final String activityId;
    final String correlationId;
    final String id;
    final String scope;
    final Map<String, Object> scopeDetails;

    private PropositionInfo(Map<String, Object> map) throws Exception {
        this(DataReader.getString(map, "id"), DataReader.getString(map, "scope"), DataReader.getTypedMap(Object.class, map, "scopeDetails"));
    }

    private PropositionInfo(String str, String str2, Map<String, Object> map) {
        this.id = str;
        this.scope = str2;
        this.scopeDetails = map;
        this.correlationId = DataReader.optString(map, "correlationID", "");
        Map mapOptTypedMap = DataReader.optTypedMap(Object.class, map, "activity", (Map) null);
        if (MapUtils.isNullOrEmpty(mapOptTypedMap)) {
            this.activityId = "";
        } else {
            this.activityId = DataReader.optString(mapOptTypedMap, "id", "");
        }
    }

    static PropositionInfo create(Map<String, Object> map) {
        try {
            PropositionInfo propositionInfo = new PropositionInfo(map);
            if (StringUtils.isNullOrEmpty(propositionInfo.id) || StringUtils.isNullOrEmpty(propositionInfo.scope) || MapUtils.isNullOrEmpty(propositionInfo.scopeDetails)) {
                return null;
            }
            return propositionInfo;
        } catch (Exception unused) {
        }
    }

    static PropositionInfo createFromProposition(Proposition proposition) {
        if (proposition == null) {
            return null;
        }
        try {
            return new PropositionInfo(proposition.getUniqueId(), proposition.getScope(), proposition.getScopeDetails());
        } catch (Exception unused) {
            return null;
        }
    }
}
