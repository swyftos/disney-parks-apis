package com.adobe.marketing.mobile;

import com.adobe.marketing.mobile.campaignclassic.internal.CampaignClassicExtension;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.util.StringUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class CampaignClassic {
    static final String ADDITIONAL_PARAMETERS = "additionalparameters";
    static final String DEVICE_TOKEN = "devicetoken";
    public static final Class<? extends Extension> EXTENSION = CampaignClassicExtension.class;
    public static final String EXTENSION_VERSION = "3.1.3";
    private static final String LOG_TAG = "CampaignClassicExtension";
    private static final String NULL_TOKEN_MESSAGE = "The provided token is null or empty";
    private static final String NULL_TRACK_INFO_MESSAGE = "The provided trackInfo map is null or empty";
    static final String REGISTER_DEVICE = "registerdevice";
    private static final String SELF_TAG = "CampaignClassic";
    static final String TRACK_CLICK = "trackclick";
    static final String TRACK_INFO = "trackinfo";
    static final String TRACK_RECEIVE = "trackreceive";
    static final String USER_KEY = "userkey";

    private CampaignClassic() {
    }

    public static String extensionVersion() {
        return EXTENSION_VERSION;
    }

    public static void registerDevice(String str, String str2, Map<String, Object> map) {
        if (StringUtils.isNullOrEmpty(str)) {
            Log.error(LOG_TAG, SELF_TAG, "Failed to register device for CampaignClassic (%s)", NULL_TOKEN_MESSAGE);
            return;
        }
        HashMap map2 = new HashMap();
        map2.put(REGISTER_DEVICE, Boolean.TRUE);
        map2.put(DEVICE_TOKEN, str);
        map2.put(USER_KEY, str2);
        map2.put(ADDITIONAL_PARAMETERS, map);
        MobileCore.dispatchEvent(new Event.Builder("CampaignClassic Register Device", EventType.CAMPAIGN, EventSource.REQUEST_CONTENT).setEventData(map2).build());
    }

    public static void trackNotificationReceive(Map<String, String> map) {
        if (map == null || map.isEmpty()) {
            Log.error(LOG_TAG, SELF_TAG, "Failed to track notification receive for CampaignClassic (%s)", NULL_TRACK_INFO_MESSAGE);
            return;
        }
        HashMap map2 = new HashMap();
        map2.put(TRACK_RECEIVE, Boolean.TRUE);
        map2.put(TRACK_INFO, map);
        MobileCore.dispatchEvent(new Event.Builder("CampaignClassic Track Notification Receive", EventType.CAMPAIGN, EventSource.REQUEST_CONTENT).setEventData(map2).build());
    }

    public static void trackNotificationClick(Map<String, String> map) {
        if (map == null || map.isEmpty()) {
            Log.error(LOG_TAG, SELF_TAG, "Failed to track notification click for CampaignClassic (%s)", NULL_TRACK_INFO_MESSAGE);
            return;
        }
        HashMap map2 = new HashMap();
        map2.put(TRACK_CLICK, Boolean.TRUE);
        map2.put(TRACK_INFO, map);
        MobileCore.dispatchEvent(new Event.Builder("CampaignClassic Track Notification Click", EventType.CAMPAIGN, EventSource.REQUEST_CONTENT).setEventData(map2).build());
    }
}
