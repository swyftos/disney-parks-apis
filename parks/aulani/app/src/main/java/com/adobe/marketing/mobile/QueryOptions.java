package com.adobe.marketing.mobile;

import com.adobe.marketing.mobile.util.MapUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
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
        MapUtils.putIfNotEmpty(map, "consent", this.consent);
        return map;
    }
}
