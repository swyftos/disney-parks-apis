package com.adobe.marketing.mobile.edge.identity;

import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.util.DataReader;
import com.adobe.marketing.mobile.util.StringUtils;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
final class EventUtils {
    EventUtils() {
    }

    static boolean isAdIdEvent(Event event) {
        return event.getEventData().containsKey("advertisingidentifier");
    }

    static boolean isGetUrlVariablesRequestEvent(Event event) {
        return event != null && DataReader.optBoolean(event.getEventData(), "urlvariables", false);
    }

    static boolean isSharedStateUpdateFor(String str, Event event) {
        if (StringUtils.isNullOrEmpty(str) || event == null) {
            return false;
        }
        return str.equals(DataReader.optString(event.getEventData(), "stateowner", ""));
    }

    static String getAdId(Event event) {
        String strOptString = DataReader.optString(event.getEventData(), "advertisingidentifier", (String) null);
        return (strOptString == null || "00000000-0000-0000-0000-000000000000".equals(strOptString)) ? "" : strOptString;
    }

    static ECID getECID(Map<String, Object> map) {
        String strOptString = DataReader.optString(map, "mid", (String) null);
        if (strOptString == null) {
            return null;
        }
        return new ECID(strOptString);
    }

    static String getOrgId(Map<String, Object> map) {
        return DataReader.optString(map, "experienceCloud.org", (String) null);
    }
}
