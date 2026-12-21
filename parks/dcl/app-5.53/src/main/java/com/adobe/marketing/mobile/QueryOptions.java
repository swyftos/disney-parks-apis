package com.adobe.marketing.mobile;

import com.adobe.marketing.mobile.util.MapUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
class QueryOptions {
    private static final String JSON_KEY_CONSENT = "consent";
    private Map<String, Object> consent;

    QueryOptions() {
    }

    void setConsentOptions(Map<String, Object> map) {
        this.consent = map != null ? new HashMap(map) : new HashMap();
    }

    Map<String, Object> toObjectMap() {
        HashMap map = new HashMap();
        MapUtils.putIfNotEmpty(map, JSON_KEY_CONSENT, this.consent);
        return map;
    }
}
