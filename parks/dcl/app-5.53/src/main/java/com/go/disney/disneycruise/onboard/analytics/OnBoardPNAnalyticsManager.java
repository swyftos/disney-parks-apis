package com.go.disney.disneycruise.onboard.analytics;

import com.go.disney.disneycruise.analytics.AdobeAnalyticsHelper;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OnBoardPNAnalyticsManager.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\"\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/go/disney/disneycruise/onboard/analytics/OnBoardPNAnalyticsManager;", "", "onBoardAnalyticsHelper", "Lcom/go/disney/disneycruise/onboard/analytics/DclOnBoardAnalyticsHelper;", "<init>", "(Lcom/go/disney/disneycruise/onboard/analytics/DclOnBoardAnalyticsHelper;)V", "trackNotification", "", OnBoardMetricsAnalyticsConstants.ACTION, "", "title", "message", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class OnBoardPNAnalyticsManager {
    private final DclOnBoardAnalyticsHelper onBoardAnalyticsHelper;

    @Inject
    public OnBoardPNAnalyticsManager(DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(dclOnBoardAnalyticsHelper, "onBoardAnalyticsHelper");
        this.onBoardAnalyticsHelper = dclOnBoardAnalyticsHelper;
    }

    public static /* synthetic */ void trackNotification$default(OnBoardPNAnalyticsManager onBoardPNAnalyticsManager, String str, String str2, String str3, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = null;
        }
        onBoardPNAnalyticsManager.trackNotification(str, str2, str3);
    }

    public final void trackNotification(String action, String title, String message) {
        Intrinsics.checkNotNullParameter(action, OnBoardMetricsAnalyticsConstants.ACTION);
        Intrinsics.checkNotNullParameter(title, "title");
        AdobeAnalyticsHelper.AnalyticsBuilder analyticsBuilderNewAnalytics = this.onBoardAnalyticsHelper.newAnalytics();
        Intrinsics.checkNotNullExpressionValue(analyticsBuilderNewAnalytics, "newAnalytics(...)");
        if (title.length() > 0) {
            analyticsBuilderNewAnalytics.addContextData("alert.title", title);
        }
        if (message != null && message.length() != 0) {
            analyticsBuilderNewAnalytics.addContextData(AnalyticsConstants.ALERT_MESSAGE, message);
        }
        analyticsBuilderNewAnalytics.trackAction(action);
    }
}
