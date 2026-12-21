package com.adobe.marketing.mobile.assurance.internal;

import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.ExtensionEventListener;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.util.DataReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
class AssuranceListenerHubPlacesResponses implements ExtensionEventListener {
    private static final String LOG_TAG = "AssuranceListenerHubPlacesResponses";
    private static final String NEARBY_PLACES_EVENT_NAME = "responsegetnearbyplaces";
    private static final String NEARBY_POI_KEY = "nearbypois";
    private static final String REGION_EVENT_EVENT_NAME = "responseprocessregionevent";
    private static final String REGION_EVENT_TYPE_KEY = "regioneventtype";
    private static final String REGION_NAME_KEY = "regionname";
    private static final String TRIGGERING_REGION_KEY = "triggeringregion";
    private static final String USER_WITHIN_KEY = "useriswithin";
    private final AssuranceExtension parent;

    AssuranceListenerHubPlacesResponses(AssuranceExtension assuranceExtension) {
        this.parent = assuranceExtension;
    }

    @Override // com.adobe.marketing.mobile.ExtensionEventListener
    public void hear(Event event) {
        String strOptString;
        String strOptString2;
        String name = event.getName();
        Map<String, Object> eventData = event.getEventData();
        if (name == null || eventData == null) {
            Log.debug("Assurance", LOG_TAG, "[hear] Event data is null", new Object[0]);
            return;
        }
        if (name.equals(NEARBY_PLACES_EVENT_NAME)) {
            List<Map> listOptTypedList = DataReader.optTypedList(Map.class, eventData, NEARBY_POI_KEY, new ArrayList());
            StringBuilder sb = new StringBuilder();
            sb.append(String.format(Locale.US, "Places - Found %d nearby POIs%s", Integer.valueOf(listOptTypedList.size()), !listOptTypedList.isEmpty() ? ":" : "."));
            for (Map map : listOptTypedList) {
                if (AssuranceUtil.isStringMap(map) && (strOptString2 = DataReader.optString(map, "regionname", (String) null)) != null) {
                    sb.append(String.format(Locale.US, "\n\t- %s%s", strOptString2, DataReader.optBoolean(map, USER_WITHIN_KEY, false) ? " (inside)" : ""));
                }
            }
            this.parent.logLocalUI(AssuranceConstants.UILogColorVisibility.NORMAL, sb.toString());
            return;
        }
        if (!name.equals(REGION_EVENT_EVENT_NAME) || (strOptString = DataReader.optString(DataReader.optTypedMap(Object.class, eventData, TRIGGERING_REGION_KEY, new HashMap()), "regionname", (String) null)) == null) {
            return;
        }
        this.parent.logLocalUI(AssuranceConstants.UILogColorVisibility.HIGH, String.format(Locale.US, "Places - Processed %s for region \"%s\".", DataReader.optString(eventData, REGION_EVENT_TYPE_KEY, ""), strOptString));
    }
}
