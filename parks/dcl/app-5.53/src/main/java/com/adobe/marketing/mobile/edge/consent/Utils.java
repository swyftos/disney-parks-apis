package com.adobe.marketing.mobile.edge.consent;

import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.util.CloneFailedException;
import com.adobe.marketing.mobile.util.EventDataUtils;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
final class Utils {
    private static final String LOG_SOURCE = "Utils";

    private Utils() {
    }

    static Map<String, Object> deepCopy(Map<String, Object> map) {
        try {
            return EventDataUtils.clone(map);
        } catch (CloneFailedException e) {
            Log.debug("Consent", LOG_SOURCE, "Unable to deep copy map. CloneFailedException: %s", e.getLocalizedMessage());
            return null;
        }
    }

    static Map<String, Object> optDeepCopy(Map<String, Object> map, Map<String, Object> map2) {
        Map<String, Object> mapDeepCopy = deepCopy(map);
        return mapDeepCopy != null ? mapDeepCopy : map2;
    }
}
