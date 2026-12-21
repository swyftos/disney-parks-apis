package com.go.disney.disneycruise.onboard.folio.analytics;

import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.util.HashMap;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FolioMetricsAnalytics.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J \u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0002J,\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\rH\u0002J\u000e\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\tJ\u000e\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/go/disney/disneycruise/onboard/folio/analytics/FolioMetricsAnalytics;", "", "appMetricsHelper", "Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;", "<init>", "(Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;)V", "trackCustomEvent", "", "eventType", "", "eventName", FolioMetricsConstants.KEY_EVENT_INFO, "eventAttributes", "", "trackGetFolioErrorEvent", "trackGetGuestFolioDownloadErrorEvent", "dcl-onboard-folio_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class FolioMetricsAnalytics {
    private final AppMetricsHelper appMetricsHelper;

    @Inject
    public FolioMetricsAnalytics(AppMetricsHelper appMetricsHelper) {
        Intrinsics.checkNotNullParameter(appMetricsHelper, "appMetricsHelper");
        this.appMetricsHelper = appMetricsHelper;
    }

    private final void trackCustomEvent(String eventType, String eventName, String eventInfo) {
        HashMap map = new HashMap();
        map.put(FolioMetricsConstants.KEY_EVENT_INFO, eventInfo);
        trackCustomEvent(eventType, eventName, map);
    }

    private final void trackCustomEvent(String eventType, String eventName, Map<String, ? extends Object> eventAttributes) {
        this.appMetricsHelper.recordCustomEvent(eventType, eventName, eventAttributes);
    }

    public final void trackGetFolioErrorEvent(String eventInfo) {
        Intrinsics.checkNotNullParameter(eventInfo, FolioMetricsConstants.KEY_EVENT_INFO);
        trackCustomEvent("getFolioFailed", "failure", eventInfo);
    }

    public final void trackGetGuestFolioDownloadErrorEvent(String eventInfo) {
        Intrinsics.checkNotNullParameter(eventInfo, FolioMetricsConstants.KEY_EVENT_INFO);
        trackCustomEvent("getGuestFolioDownloadFailed", "failure", eventInfo);
    }
}
