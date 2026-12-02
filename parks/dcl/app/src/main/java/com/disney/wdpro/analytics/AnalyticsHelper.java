package com.disney.wdpro.analytics;

import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public interface AnalyticsHelper {
    Map<String, String> getDefaultContext();

    default void setEdgeAsDefaultTracker(Boolean bool) {
    }

    void trackAction(String str, Map<String, String> map);

    void trackAction(String str, Map.Entry<String, String>... entryArr);

    void trackStateWithSTEM(String str, String str2, Map<String, String> map);
}
