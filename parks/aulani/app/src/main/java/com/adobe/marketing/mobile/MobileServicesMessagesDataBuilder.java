package com.adobe.marketing.mobile;

import com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
class MobileServicesMessagesDataBuilder {
    final MobileServicesExtension extension;

    protected MobileServicesMessagesDataBuilder(MobileServicesExtension mobileServicesExtension) {
        this.extension = mobileServicesExtension;
    }

    void process(Event event, Map<String, EventData> map, Map<String, String> map2) {
        if (event == null || event.getData() == null) {
            Log.debug("Mobile Services Extension", "Failed to process this event; invalid event or null data", new Object[0]);
        } else {
            checkForMessages(event, map, map2);
        }
    }

    private void checkForMessages(Event event, Map<String, EventData> map, Map<String, String> map2) {
        EventData eventData = map.get("com.adobe.module.configuration");
        EventData eventData2 = map.get("com.adobe.module.lifecycle");
        EventData eventData3 = map.get("com.adobe.module.analytics");
        EventData eventData4 = map.get("com.adobe.module.identity");
        EventData eventData5 = map.get("com.adobe.module.userProfile");
        Map<String, Object> mapGenerateBasicVars = generateBasicVars(event);
        mapGenerateBasicVars.putAll(generateAnalyticsVars(eventData3));
        mapGenerateBasicVars.putAll(generateIdentityVars(eventData4));
        Map<String, Object> mapGenerateData = generateData(event, eventData2, eventData);
        Map<String, Object> mapGenerateLifecycleData = generateLifecycleData(eventData2);
        Map<String, String> mapGenerateProfileData = generateProfileData(eventData5);
        mapGenerateLifecycleData.putAll(map2);
        mapGenerateLifecycleData.putAll(mapGenerateProfileData);
        Iterator<Map.Entry<String, Object>> it = mapGenerateData.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, Object> next = it.next();
            String key = next.getKey();
            if (key == null) {
                it.remove();
            } else if (key.startsWith(AnalyticsConstants.VAR_ESCAPE_PREFIX)) {
                mapGenerateBasicVars.put(key.substring(AnalyticsConstants.VAR_ESCAPE_PREFIX.length()), next.getValue());
                it.remove();
            }
        }
        this.extension.checkV4Messages(mapGenerateBasicVars, mapGenerateData, mapGenerateLifecycleData);
    }

    private long getTimeSinceLaunch(EventData eventData) {
        if (eventData == null) {
            return 0L;
        }
        return TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis()) - Long.valueOf(eventData.optLong(AnalyticsConstants.EventDataKeys.Lifecycle.SESSION_START_TIMESTAMP, 0L)).longValue();
    }

    private Map<String, Object> generateBasicVars(Event event) {
        HashMap map = new HashMap();
        String strOptString = event.getData().optString("action", (String) null);
        String strOptString2 = event.getData().optString("state", (String) null);
        boolean zOptBoolean = event.getData().optBoolean(AnalyticsConstants.EventDataKeys.Analytics.TRACK_INTERNAL, false);
        if (!StringUtils.isNullOrEmpty(strOptString)) {
            map.put(AnalyticsConstants.ANALYTICS_REQUEST_IGNORE_PAGE_NAME_KEY, AnalyticsConstants.IGNORE_PAGE_NAME_VALUE);
            map.put(AnalyticsConstants.ANALYTICS_REQUEST_ACTION_NAME_KEY, (zOptBoolean ? AnalyticsConstants.INTERNAL_ACTION_PREFIX : AnalyticsConstants.ACTION_PREFIX) + strOptString);
            map.put(AnalyticsConstants.ANALYTICS_REQUEST_PAGE_NAME_KEY, LegacyStaticMethods.getApplicationID());
        } else {
            if (strOptString2 == null || strOptString2.length() <= 0) {
                strOptString2 = LegacyStaticMethods.getApplicationID();
            }
            map.put(AnalyticsConstants.ANALYTICS_REQUEST_PAGE_NAME_KEY, strOptString2);
        }
        map.put(AnalyticsConstants.ANALYTICS_REQUEST_STRING_TIMESTAMP_KEY, Long.toString(event.getTimestampInSeconds()));
        map.put(AnalyticsConstants.ANALYTICS_REQUEST_FORMATTED_TIMESTAMP_KEY, LegacyStaticMethods.getTimestampString());
        map.put(AnalyticsConstants.ANALYTICS_REQUEST_CUSTOMER_PERSPECTIVE_KEY, AppLifecycleListener.getInstance().getAppState() == UIService.AppState.FOREGROUND ? AnalyticsConstants.APP_STATE_FOREGROUND : AnalyticsConstants.APP_STATE_BACKGROUND);
        return map;
    }

    private Map<String, Object> generateAnalyticsVars(EventData eventData) {
        HashMap map = new HashMap();
        if (eventData != null) {
            String strOptString = eventData.optString("aid", (String) null);
            if (!StringUtils.isNullOrEmpty(strOptString)) {
                map.put("aid", strOptString);
            }
            String strOptString2 = eventData.optString("vid", (String) null);
            if (!StringUtils.isNullOrEmpty(strOptString2)) {
                map.put("vid", strOptString2);
            }
        }
        return map;
    }

    private Map<String, Object> generateIdentityVars(EventData eventData) {
        HashMap map = new HashMap();
        if (eventData != null) {
            String strOptString = eventData.optString("mid", (String) null);
            String strOptString2 = eventData.optString("blob", (String) null);
            String strOptString3 = eventData.optString(AnalyticsConstants.EventDataKeys.Identity.VISITOR_ID_LOCATION_HINT, (String) null);
            if (!StringUtils.isNullOrEmpty(strOptString)) {
                map.put("mid", strOptString);
            }
            if (!StringUtils.isNullOrEmpty(strOptString2)) {
                map.put(AnalyticsConstants.ANALYTICS_PARAMETER_KEY_BLOB, strOptString2);
            }
            if (!StringUtils.isNullOrEmpty(strOptString3)) {
                map.put(AnalyticsConstants.ANALYTICS_PARAMETER_KEY_LOCATION_HINT, strOptString3);
            }
        }
        return map;
    }

    private Map<String, Object> generateData(Event event, EventData eventData, EventData eventData2) {
        HashMap map = new HashMap();
        String strOptString = event.getData().optString("action", (String) null);
        boolean zOptBoolean = event.getData().optBoolean(AnalyticsConstants.EventDataKeys.Analytics.TRACK_INTERNAL, false);
        if (!StringUtils.isNullOrEmpty(strOptString)) {
            if (zOptBoolean) {
                map.put(AnalyticsConstants.ContextDataKeys.INTERNAL_ACTION_KEY, strOptString);
            } else {
                map.put(AnalyticsConstants.ContextDataKeys.ACTION_KEY, strOptString);
            }
        }
        map.putAll(LegacyStaticMethods.getDefaultData());
        long timeSinceLaunch = getTimeSinceLaunch(eventData);
        if (timeSinceLaunch > 0) {
            map.put(AnalyticsConstants.ContextDataKeys.TIME_SINCE_LAUNCH_KEY, String.valueOf(timeSinceLaunch));
        }
        if (event.getData().containsKey(AnalyticsConstants.EventDataKeys.Lifecycle.LIFECYCLE_CONTEXT_DATA)) {
            Map mapOptStringMap = event.getData().optStringMap(AnalyticsConstants.EventDataKeys.Lifecycle.LIFECYCLE_CONTEXT_DATA, new HashMap());
            HashMap map2 = new HashMap(mapOptStringMap);
            HashMap map3 = new HashMap();
            for (Map.Entry<String, String> entry : MobileServicesConstants.MAP_TO_CONTEXT_DATA_KEYS.entrySet()) {
                String str = (String) mapOptStringMap.get(entry.getKey());
                if (!StringUtils.isNullOrEmpty(str)) {
                    map3.put(entry.getValue(), str);
                    map2.remove(entry.getKey());
                }
            }
            map3.putAll(map2);
            map.putAll(map3);
        }
        Map mapOptStringMap2 = event.getData().optStringMap("contextdata", new HashMap());
        Map<String, Object> mapGenerateLifecycleData = generateLifecycleData(event.getData());
        map.putAll(mapOptStringMap2);
        map.putAll(mapGenerateLifecycleData);
        if (MobilePrivacyStatus.fromString(eventData2.optString("global.privacy", MobilePrivacyStatus.UNKNOWN.getValue())) == MobilePrivacyStatus.UNKNOWN) {
            map.put(AnalyticsConstants.ANALYTICS_REQUEST_PRIVACY_MODE_KEY, AnalyticsConstants.ANALYTICS_REQUEST_PRIVACY_MODE_UNKNOWN);
        }
        return map;
    }

    private Map<String, String> generateProfileData(EventData eventData) {
        if (eventData == null) {
            return new HashMap();
        }
        return eventData.optStringMap("userprofiledata", new HashMap());
    }

    private Map<String, Object> generateLifecycleData(EventData eventData) {
        Map mapOptStringMap = eventData.optStringMap(AnalyticsConstants.EventDataKeys.Lifecycle.LIFECYCLE_CONTEXT_DATA, new HashMap());
        HashMap map = new HashMap(mapOptStringMap);
        HashMap map2 = new HashMap();
        for (Map.Entry<String, String> entry : MobileServicesConstants.MAP_TO_CONTEXT_DATA_KEYS.entrySet()) {
            String str = (String) mapOptStringMap.get(entry.getKey());
            if (!StringUtils.isNullOrEmpty(str)) {
                map2.put(entry.getValue(), str);
                map.remove(entry.getKey());
            }
        }
        map2.putAll(map);
        HashMap map3 = new HashMap();
        for (Map.Entry entry2 : map2.entrySet()) {
            map3.put(((String) entry2.getKey()).toLowerCase(), entry2.getValue());
        }
        return map3;
    }
}
