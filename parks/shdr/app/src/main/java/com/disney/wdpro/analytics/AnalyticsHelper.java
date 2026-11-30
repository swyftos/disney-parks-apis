package com.disney.wdpro.analytics;

import android.app.Application;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public interface AnalyticsHelper {
    Map getDefaultContext();

    String getPreviousScreenType();

    void init(Application application);

    void lifecyclePause();

    void lifecycleStart(Application application);

    Map refreshDefaultContext();

    void trackAction(String str, Map map);

    void trackAction(String str, Map.Entry... entryArr);

    void trackEvent(String str, Map map);

    void trackEvent(String str, Map.Entry... entryArr);

    void trackSetUniqueId(String str);

    void trackStateWithSTEM(String str, String str2, Map map);

    void trackStateWithSTEM(String str, String str2, Map.Entry... entryArr);

    default void trackTimedActionEnd(String str) {
    }

    default void trackTimedActionStart(String str, Map map) {
    }
}
