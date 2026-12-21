package com.disney.wdpro.analytics;

import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public interface AnalyticsHelper {
    Map<String, String> getDefaultContext();

    default void setEdgeAsDefaultTracker(Boolean bool) {
    }

    void trackAction(String str, Map<String, String> map);

    void trackAction(String str, Map.Entry<String, String>... entryArr);

    void trackStateWithSTEM(String str, String str2, Map<String, String> map);
}
