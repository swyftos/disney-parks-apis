package com.adobe.marketing.mobile;

import com.adobe.marketing.mobile.campaign.CampaignExtension;
import com.adobe.marketing.mobile.services.Log;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class Campaign {
    public static final Class<? extends Extension> EXTENSION = CampaignExtension.class;
    public static final String EXTENSION_VERSION = "3.0.3";
    private static final String LINKAGE_FIELDS = "linkagefields";
    private static final String LOG_TAG = "Campaign";

    private Campaign() {
    }

    public static String extensionVersion() {
        return "3.0.3";
    }

    public static void setLinkageFields(Map<String, String> map) {
        if (map == null || map.isEmpty()) {
            Log.warning(LOG_TAG, "setLinkageFields", "Provided LinkageFields Map is null or empty. Ignoring the setLinkageField request.", new Object[0]);
            return;
        }
        HashMap map2 = new HashMap();
        map2.put(LINKAGE_FIELDS, map);
        MobileCore.dispatchEvent(new Event.Builder("setLinkageFields Event", EventType.CAMPAIGN, EventSource.REQUEST_IDENTITY).setEventData(map2).build());
    }

    public static void resetLinkageFields() {
        MobileCore.dispatchEvent(new Event.Builder("resetLinkageFields Event", EventType.CAMPAIGN, EventSource.REQUEST_RESET).build());
    }
}
