package com.adobe.marketing.mobile;

import com.adobe.marketing.mobile.internal.configuration.ConfigurationDownloader;
import com.adobe.marketing.mobile.util.DataReader;
import com.adobe.marketing.mobile.util.MapUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
final class EventUtils {
    EventUtils() {
    }

    static boolean isExperienceEvent(Event event) {
        return EventType.EDGE.equalsIgnoreCase(event.getType()) && EventSource.REQUEST_CONTENT.equalsIgnoreCase(event.getSource());
    }

    static boolean isUpdateConsentEvent(Event event) {
        return EventType.EDGE.equalsIgnoreCase(event.getType()) && EventSource.UPDATE_CONSENT.equalsIgnoreCase(event.getSource());
    }

    static boolean isResetComplete(Event event) {
        return EventType.EDGE_IDENTITY.equalsIgnoreCase(event.getType()) && EventSource.RESET_COMPLETE.equalsIgnoreCase(event.getSource());
    }

    static Map<String, Object> getEdgeConfiguration(Map<String, Object> map) {
        String[] strArr = {"edge.configId", "edge.environment", "edge.domain"};
        HashMap map2 = new HashMap();
        for (int i = 0; i < 3; i++) {
            String str = strArr[i];
            MapUtils.putIfNotEmpty(map2, str, DataReader.optString(map, str, (String) null));
        }
        return map2;
    }

    static Map<String, Object> getConfig(Event event) {
        return DataReader.optTypedMap(Object.class, event.getEventData(), ConfigurationDownloader.CONFIG_CACHE_NAME, (Map) null);
    }
}
