package com.adobe.marketing.mobile;

import com.adobe.marketing.mobile.internal.configuration.ConfigurationDownloader;
import com.adobe.marketing.mobile.util.DataReader;
import com.adobe.marketing.mobile.util.MapUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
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
            MapUtils.putIfNotEmpty(map2, str, DataReader.optString(map, str, null));
        }
        return map2;
    }

    static Map<String, Object> getConfig(Event event) {
        return DataReader.optTypedMap(Object.class, event.getEventData(), ConfigurationDownloader.CONFIG_CACHE_NAME, null);
    }
}
