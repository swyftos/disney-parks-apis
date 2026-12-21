package com.go.disney.disneycruise.analytics;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import java.util.HashMap;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: NewRelicDeepLinkHandler.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J3\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/go/disney/disneycruise/analytics/NewRelicDeepLinkHandler;", "", "Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;", "appMetricsHelper", "<init>", "(Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;)V", "", OnBoardMetricsAnalyticsConstants.AFFECTED_VIEW, "invalidUrl", "dataPoint", "", "stateRoom", "", "trackInvalidDeepLinkError", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V", "Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;", "getAppMetricsHelper", "()Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nNewRelicDeepLinkHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NewRelicDeepLinkHandler.kt\ncom/go/disney/disneycruise/analytics/NewRelicDeepLinkHandler\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,41:1\n1#2:42\n*E\n"})
public final class NewRelicDeepLinkHandler {
    private final AppMetricsHelper appMetricsHelper;

    @Inject
    public NewRelicDeepLinkHandler(AppMetricsHelper appMetricsHelper) {
        Intrinsics.checkNotNullParameter(appMetricsHelper, "appMetricsHelper");
        this.appMetricsHelper = appMetricsHelper;
    }

    public final void trackInvalidDeepLinkError(String affectedView, String invalidUrl, String dataPoint, Long stateRoom) {
        Intrinsics.checkNotNullParameter(affectedView, OnBoardMetricsAnalyticsConstants.AFFECTED_VIEW);
        HashMap map = new HashMap();
        if (stateRoom != null) {
            map.put("stateroom", String.valueOf(stateRoom.longValue()));
        }
        if (invalidUrl != null) {
            map.put("errorInfo", invalidUrl);
        }
        if (dataPoint != null) {
            map.put("typeValue", dataPoint);
        }
        map.put(OnBoardMetricsAnalyticsConstants.AFFECTED_VIEW, affectedView);
        this.appMetricsHelper.recordCustomEvent("DeepLinkEvent", "invalid.url", map);
    }
}
