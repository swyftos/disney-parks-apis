package com.disney.cruise.disneycruise.analytics;

import com.couchbase.lite.internal.core.C4Constants;
import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BottomNavigationAnalytics.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0006\u001a\u00020\u0007J\u0006\u0010\b\u001a\u00020\u0007J\u0006\u0010\t\u001a\u00020\u0007J\u0006\u0010\n\u001a\u00020\u0007J\u0006\u0010\u000b\u001a\u00020\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/cruise/disneycruise/analytics/BottomNavigationAnalytics;", "", "helper", "Lcom/go/disney/disneycruise/onboard/analytics/DclOnBoardAnalyticsHelper;", "<init>", "(Lcom/go/disney/disneycruise/onboard/analytics/DclOnBoardAnalyticsHelper;)V", "trackNavDashboardAction", "", "trackNavExploreAction", "trackNavMyPlansAction", "trackNavMoreAction", "trackAddPlansAction", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class BottomNavigationAnalytics {
    private final DclOnBoardAnalyticsHelper helper;

    @Inject
    public BottomNavigationAnalytics(DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(dclOnBoardAnalyticsHelper, "helper");
        this.helper = dclOnBoardAnalyticsHelper;
    }

    public final void trackNavDashboardAction() {
        this.helper.newAnalytics().addContextData(AnalyticsConstants.BOTTOM_NAVIGATION_CONTEXT).trackAction("NavDashboard");
    }

    public final void trackNavExploreAction() {
        this.helper.newAnalytics().addContextData(AnalyticsConstants.BOTTOM_NAVIGATION_CONTEXT).trackAction("NavExplore");
    }

    public final void trackNavMyPlansAction() {
        this.helper.newAnalytics().addContextData(AnalyticsConstants.BOTTOM_NAVIGATION_CONTEXT).trackAction("NavMyPlans");
    }

    public final void trackNavMoreAction() {
        this.helper.newAnalytics().addContextData(AnalyticsConstants.BOTTOM_NAVIGATION_CONTEXT).trackAction("NavMore");
    }

    public final void trackAddPlansAction() {
        this.helper.newAnalytics().addContextData(AnalyticsConstants.MY_STUFF_CONTEXT).trackAction("AddPlans");
    }
}
