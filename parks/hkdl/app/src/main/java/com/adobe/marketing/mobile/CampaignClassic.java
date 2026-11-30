package com.adobe.marketing.mobile;

import com.adobe.marketing.mobile.campaignclassic.internal.CampaignClassicExtension;
import ed.t;
import java.util.HashMap;
import java.util.Map;
import td.m;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class CampaignClassic {
    public static final Class<? extends Extension> a = CampaignClassicExtension.class;

    private CampaignClassic() {
    }

    public static String a() {
        return "3.1.4";
    }

    public static void b(String str, String str2, Map<String, Object> map) {
        if (m.a(str)) {
            t.b("CampaignClassicExtension", "CampaignClassic", "Failed to register device for CampaignClassic (%s)", "The provided token is null or empty");
            return;
        }
        HashMap map2 = new HashMap();
        map2.put("registerdevice", Boolean.TRUE);
        map2.put("devicetoken", str);
        map2.put("userkey", str2);
        map2.put("additionalparameters", map);
        MobileCore.d(new Event.Builder("CampaignClassic Register Device", "com.adobe.eventType.campaign", "com.adobe.eventSource.requestContent").d(map2).a());
    }

    public static void c(Map<String, String> map) {
        if (map == null || map.isEmpty()) {
            t.b("CampaignClassicExtension", "CampaignClassic", "Failed to track notification click for CampaignClassic (%s)", "The provided trackInfo map is null or empty");
            return;
        }
        HashMap map2 = new HashMap();
        map2.put("trackclick", Boolean.TRUE);
        map2.put("trackinfo", map);
        MobileCore.d(new Event.Builder("CampaignClassic Track Notification Click", "com.adobe.eventType.campaign", "com.adobe.eventSource.requestContent").d(map2).a());
    }

    public static void d(Map<String, String> map) {
        if (map == null || map.isEmpty()) {
            t.b("CampaignClassicExtension", "CampaignClassic", "Failed to track notification receive for CampaignClassic (%s)", "The provided trackInfo map is null or empty");
            return;
        }
        HashMap map2 = new HashMap();
        map2.put("trackreceive", Boolean.TRUE);
        map2.put("trackinfo", map);
        MobileCore.d(new Event.Builder("CampaignClassic Track Notification Receive", "com.adobe.eventType.campaign", "com.adobe.eventSource.requestContent").d(map2).a());
    }
}
