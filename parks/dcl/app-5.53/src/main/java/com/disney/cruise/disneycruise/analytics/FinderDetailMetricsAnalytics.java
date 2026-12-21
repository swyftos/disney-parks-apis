package com.disney.cruise.disneycruise.analytics;

import com.couchbase.lite.internal.core.C4Constants;
import com.go.disney.disneycruise.analytics.AppMetricsBuilder;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsHelper;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FinderDetailMetricsAnalytics.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0002J\u000e\u0010\u000b\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0016\u0010\r\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0010\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/cruise/disneycruise/analytics/FinderDetailMetricsAnalytics;", "", "helper", "Lcom/go/disney/disneycruise/onboard/analytics/OnBoardMetricsAnalyticsHelper;", "<init>", "(Lcom/go/disney/disneycruise/onboard/analytics/OnBoardMetricsAnalyticsHelper;)V", "trackFinderDetailsAction", "", "trailName", "", "trackAction", "trackFinderDetailViewMenuAction", "trackFinderDetailSeeMoreDetailAction", "trackFinderDetailPlanFavoriteAction", "isFavorite", "", "trackFinderDetailRoomServiceMenuAction", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class FinderDetailMetricsAnalytics {
    private final OnBoardMetricsAnalyticsHelper helper;

    public FinderDetailMetricsAnalytics(OnBoardMetricsAnalyticsHelper onBoardMetricsAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(onBoardMetricsAnalyticsHelper, "helper");
        this.helper = onBoardMetricsAnalyticsHelper;
    }

    private final void trackFinderDetailsAction(String trailName, String trackAction) {
        AppMetricsBuilder appMetricsBuilderNewAnalytics = this.helper.newAnalytics();
        Map.Entry entry = OnBoardMetricsAnalyticsConstants.FINDER_DETAIL_LINK_CATEGORY_CONTEXT;
        Intrinsics.checkNotNullExpressionValue(entry, "FINDER_DETAIL_LINK_CATEGORY_CONTEXT");
        appMetricsBuilderNewAnalytics.addToBreadcrumb(entry).setBreadcrumbAction(trackAction).sendBreadcrumb(trailName);
    }

    public final void trackFinderDetailViewMenuAction(String trailName) {
        Intrinsics.checkNotNullParameter(trailName, "trailName");
        trackFinderDetailsAction(trailName, "ViewMenu");
    }

    public final void trackFinderDetailSeeMoreDetailAction(String trailName) {
        Intrinsics.checkNotNullParameter(trailName, "trailName");
        trackFinderDetailsAction(trailName, "SeeMoreDetails");
    }

    public final void trackFinderDetailPlanFavoriteAction(String trailName, boolean isFavorite) {
        Intrinsics.checkNotNullParameter(trailName, "trailName");
        if (isFavorite) {
            trackFinderDetailsAction(trailName, "Favorite");
        } else {
            trackFinderDetailsAction(trailName, "Unfavorite");
        }
    }

    public final void trackFinderDetailRoomServiceMenuAction(String trailName) {
        Intrinsics.checkNotNullParameter(trailName, "trailName");
        trackFinderDetailsAction(trailName, "RoomService");
    }
}
