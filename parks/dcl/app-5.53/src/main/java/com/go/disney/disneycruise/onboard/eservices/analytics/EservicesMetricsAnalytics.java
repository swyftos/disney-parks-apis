package com.go.disney.disneycruise.onboard.eservices.analytics;

import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import java.util.HashMap;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class EservicesMetricsAnalytics {
    public static final String EVENT_NAME_DISMISS = "dismiss";
    public static final String EVENT_NAME_HISTORY = "order.history";
    public static final String EVENT_NAME_OKAY = "okay";
    public static final String EVENT_NAME_ORDER = "order.drinks";
    private static final String EVENT_TYPE = "tapEvent";
    private static final String FEATURE_KEY = "feature";
    private static final String FEATURE_VALUE = "poc.cove";
    private final AppMetricsHelper appMetricsHelper;

    public EservicesMetricsAnalytics(AppMetricsHelper appMetricsHelper) {
        this.appMetricsHelper = appMetricsHelper;
    }

    public void trackCustomEnvent(String str) {
        HashMap map = new HashMap();
        map.put(FEATURE_KEY, FEATURE_VALUE);
        this.appMetricsHelper.recordCustomEvent(EVENT_TYPE, str, map);
    }

    public void recordHandledException(Exception exc) {
        this.appMetricsHelper.recordHandledException(exc);
    }
}
