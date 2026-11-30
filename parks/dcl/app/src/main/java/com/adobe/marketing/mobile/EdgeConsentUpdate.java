package com.adobe.marketing.mobile;

import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.util.MapUtils;
import com.newrelic.agent.android.util.Constants;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
class EdgeConsentUpdate {
    private static final String LOG_SOURCE = "EdgeConsentUpdate";
    private final Map<String, Object> consents;
    private Map<String, Object> identityMap;
    private RequestMetadata metadata;
    private QueryOptions query;

    EdgeConsentUpdate(Map<String, Object> map) {
        this.consents = map;
    }

    void setRequestMetadata(RequestMetadata requestMetadata) {
        this.metadata = requestMetadata;
    }

    void setQueryOptions(QueryOptions queryOptions) {
        this.query = queryOptions;
    }

    void setIdentityMap(Map<String, Object> map) {
        this.identityMap = map;
    }

    JSONObject asJsonObject() {
        if (MapUtils.isNullOrEmpty(this.consents)) {
            Log.debug("Edge", LOG_SOURCE, "Invalid consent update request, consents payload was null/empty.", new Object[0]);
            return null;
        }
        HashMap map = new HashMap();
        RequestMetadata requestMetadata = this.metadata;
        if (requestMetadata != null) {
            MapUtils.putIfNotEmpty(map, "meta", requestMetadata.toObjectMap());
        }
        QueryOptions queryOptions = this.query;
        if (queryOptions != null) {
            MapUtils.putIfNotEmpty(map, "query", queryOptions.toObjectMap());
        }
        MapUtils.putIfNotEmpty(map, "identityMap", this.identityMap);
        HashMap map2 = new HashMap();
        map2.put(Constants.SessionReplay.PAYLOAD_TYPE_STANDARD, "Adobe");
        map2.put("version", "2.0");
        map2.put("value", this.consents);
        map.put(OTVendorUtils.CONSENT_TYPE, new ArrayList<Map<String, Object>>(map2) { // from class: com.adobe.marketing.mobile.EdgeConsentUpdate.1
            final /* synthetic */ Map val$consent;

            {
                this.val$consent = map2;
                add(map2);
            }
        });
        return new JSONObject((Map<?, ?>) map);
    }
}
