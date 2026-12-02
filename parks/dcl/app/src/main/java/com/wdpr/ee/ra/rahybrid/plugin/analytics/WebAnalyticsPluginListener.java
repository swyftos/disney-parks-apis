package com.wdpr.ee.ra.rahybrid.plugin.analytics;

import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes6.dex */
public interface WebAnalyticsPluginListener {
    @Deprecated
    default void onReceivedData(WebAnalyticsPlugin webAnalyticsPlugin, String str) {
    }

    void onReceivedTrackActionData(WebAnalyticsPlugin webAnalyticsPlugin, String str, Map<String, Object> map);

    void onReceivedTrackStateData(WebAnalyticsPlugin webAnalyticsPlugin, String str, Map<String, Object> map);
}
