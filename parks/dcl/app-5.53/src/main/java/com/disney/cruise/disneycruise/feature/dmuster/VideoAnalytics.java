package com.disney.cruise.disneycruise.feature.dmuster;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.Guest;
import com.go.disney.disneycruise.analytics.AdobeAnalyticsHelper;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VideoAnalytics.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/dmuster/VideoAnalytics;", "", "helper", "Lcom/go/disney/disneycruise/onboard/analytics/DclOnBoardAnalyticsHelper;", "<init>", "(Lcom/go/disney/disneycruise/onboard/analytics/DclOnBoardAnalyticsHelper;)V", "trackVideoEnd", "", "analyticsAction", "", Guest.DATA, "", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class VideoAnalytics {
    private final DclOnBoardAnalyticsHelper helper;

    @Inject
    public VideoAnalytics(DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(dclOnBoardAnalyticsHelper, "helper");
        this.helper = dclOnBoardAnalyticsHelper;
    }

    public final void trackVideoEnd(String analyticsAction, Map<String, String> data) {
        Intrinsics.checkNotNullParameter(data, Guest.DATA);
        AdobeAnalyticsHelper.AnalyticsBuilder analyticsBuilderNewAnalytics = this.helper.newAnalytics();
        analyticsBuilderNewAnalytics.addContextData(data);
        if (analyticsAction == null) {
            analyticsAction = "ExitVideo";
        }
        analyticsBuilderNewAnalytics.trackAction(analyticsAction);
    }
}
