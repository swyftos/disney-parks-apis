package com.go.disney.disneycruise.onboard.legacyfolio.analytics;

import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class FolioMetricsAnalytics {
    private final AppMetricsHelper appMetricsHelper;

    public FolioMetricsAnalytics(AppMetricsHelper appMetricsHelper) {
        this.appMetricsHelper = appMetricsHelper;
    }

    private void trackCustomEvent(final String eventType, final String eventName, final String eventInfo) {
        HashMap map = new HashMap();
        map.put(com.go.disney.disneycruise.onboard.folio.analytics.FolioMetricsConstants.KEY_EVENT_INFO, eventInfo);
        trackCustomEvent(eventType, eventName, map);
    }

    private void trackCustomEvent(final String eventType, final String eventName, Map<String, Object> eventAttributes) {
        this.appMetricsHelper.recordCustomEvent(eventType, eventName, eventAttributes);
    }

    public void trackGetFolioErrorEvent(final String eventInfo) {
        trackCustomEvent("getFolioFailed", "failure", eventInfo);
    }

    public void trackGetGuestFolioDownloadErrorEvent(final String eventInfo) {
        trackCustomEvent("getGuestFolioDownloadFailed", "failure", eventInfo);
    }
}
