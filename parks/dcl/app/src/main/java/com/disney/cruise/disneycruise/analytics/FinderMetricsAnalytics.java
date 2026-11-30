package com.disney.cruise.disneycruise.analytics;

import com.disney.cruise.disneycruise.model.FinderListItemInfo;
import com.disney.cruise.disneycruise.model.ScheduleElement;
import com.go.disney.disneycruise.analytics.AppMetricsBuilder;
import com.go.disney.disneycruise.common.ext.StringUtils;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsHelper;
import com.go.disney.disneycruise.util.DateUtils;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: compiled from: FinderMetricsAnalytics.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u001e\u0010\u000b\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\tJ\u0016\u0010\u000f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0011J\u001e\u0010\u0012\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\tJ\u0016\u0010\u0013\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\tJ\u000e\u0010\u0014\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0016\u0010\u0015\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0017J\u0010\u0010\u0018\u001a\u00020\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/disney/cruise/disneycruise/analytics/FinderMetricsAnalytics;", "", "helper", "Lcom/go/disney/disneycruise/onboard/analytics/OnBoardMetricsAnalyticsHelper;", "<init>", "(Lcom/go/disney/disneycruise/onboard/analytics/OnBoardMetricsAnalyticsHelper;)V", "trackFinderTapDeckPlansCtaAction", "", "trailName", "", "trackFinderTapChatCtaAction", "trackScheduleElementSelectedAction", "scheduleElement", "Lcom/disney/cruise/disneycruise/model/ScheduleElement;", "tabName", "trackFinderDetailsState", "info", "Lcom/disney/cruise/disneycruise/model/FinderListItemInfo;", "trackFinderDetailsTabState", "trackFiltersOpenedAction", "trackFinderDetailPlanningDeskJoinVirtualQueue", "trackFinderDetailPlanningDeskRemoveMeFromQueue", "position", "", "trackBookableCtaInvalidDeeplink", "url", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FinderMetricsAnalytics {
    private final OnBoardMetricsAnalyticsHelper helper;

    public FinderMetricsAnalytics(OnBoardMetricsAnalyticsHelper helper) {
        Intrinsics.checkNotNullParameter(helper, "helper");
        this.helper = helper;
    }

    public final void trackFinderTapDeckPlansCtaAction(String trailName) {
        Intrinsics.checkNotNullParameter(trailName, "trailName");
        AppMetricsBuilder appMetricsBuilderNewAnalytics = this.helper.newAnalytics();
        Map.Entry<String, String> FINDER_LINK_CATEGORY_CONTEXT = OnBoardMetricsAnalyticsConstants.FINDER_LINK_CATEGORY_CONTEXT;
        Intrinsics.checkNotNullExpressionValue(FINDER_LINK_CATEGORY_CONTEXT, "FINDER_LINK_CATEGORY_CONTEXT");
        appMetricsBuilderNewAnalytics.addToBreadcrumb(FINDER_LINK_CATEGORY_CONTEXT).setBreadcrumbAction("DeckPlans").sendBreadcrumb(trailName);
    }

    public final void trackFinderTapChatCtaAction(String trailName) {
        Intrinsics.checkNotNullParameter(trailName, "trailName");
        AppMetricsBuilder appMetricsBuilderNewAnalytics = this.helper.newAnalytics();
        Map.Entry<String, String> FINDER_LINK_CATEGORY_CONTEXT = OnBoardMetricsAnalyticsConstants.FINDER_LINK_CATEGORY_CONTEXT;
        Intrinsics.checkNotNullExpressionValue(FINDER_LINK_CATEGORY_CONTEXT, "FINDER_LINK_CATEGORY_CONTEXT");
        appMetricsBuilderNewAnalytics.addToBreadcrumb(FINDER_LINK_CATEGORY_CONTEXT).setBreadcrumbAction("Chat").sendBreadcrumb(trailName);
    }

    public final void trackScheduleElementSelectedAction(String trailName, ScheduleElement scheduleElement, String tabName) {
        Intrinsics.checkNotNullParameter(trailName, "trailName");
        Intrinsics.checkNotNullParameter(scheduleElement, "scheduleElement");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        String str = DateUtils.format12HourTime(scheduleElement.getStartDate());
        String titleName = BaseFinderAnalytics.INSTANCE.getTitleName(scheduleElement.getActivityName(), scheduleElement.getVenueName(), str);
        AppMetricsBuilder appMetricsBuilderNewAnalytics = this.helper.newAnalytics();
        Map.Entry<String, String> FINDER_LINK_CATEGORY_CONTEXT = OnBoardMetricsAnalyticsConstants.FINDER_LINK_CATEGORY_CONTEXT;
        Intrinsics.checkNotNullExpressionValue(FINDER_LINK_CATEGORY_CONTEXT, "FINDER_LINK_CATEGORY_CONTEXT");
        AppMetricsBuilder appMetricsBuilderAddToBreadcrumb = appMetricsBuilderNewAnalytics.addToBreadcrumb(FINDER_LINK_CATEGORY_CONTEXT).addToBreadcrumb("entity.type", tabName).addToBreadcrumb("page.detailname", titleName);
        String venueName = scheduleElement.getVenueName();
        Intrinsics.checkNotNullExpressionValue(venueName, "getVenueName(...)");
        AppMetricsBuilder appMetricsBuilderAddToBreadcrumb2 = appMetricsBuilderAddToBreadcrumb.addToBreadcrumb("location", venueName);
        Intrinsics.checkNotNull(str);
        AppMetricsBuilder appMetricsBuilderAddToBreadcrumb3 = appMetricsBuilderAddToBreadcrumb2.addToBreadcrumb("itinerary.time", str);
        String activityId = scheduleElement.getActivityId();
        Intrinsics.checkNotNullExpressionValue(activityId, "getActivityId(...)");
        AppMetricsBuilder appMetricsBuilderAddToBreadcrumb4 = appMetricsBuilderAddToBreadcrumb3.addToBreadcrumb("onesourceid", activityId);
        String str2 = "Choose_" + tabName;
        Intrinsics.checkNotNullExpressionValue(str2, "toString(...)");
        appMetricsBuilderAddToBreadcrumb4.setBreadcrumbAction(str2).sendBreadcrumb(trailName);
    }

    public final void trackFinderDetailsState(String trailName, FinderListItemInfo info) {
        Intrinsics.checkNotNullParameter(trailName, "trailName");
        Intrinsics.checkNotNullParameter(info, "info");
        String titleName = BaseFinderAnalytics.INSTANCE.getTitleName(info.getActivityName(), info.getVenueName(), info.getStartTime());
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("content/finder/detail/%s", Arrays.copyOf(new Object[]{StringUtils.transformToAnalyticsString(titleName)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        AppMetricsBuilder appMetricsBuilderNewAnalytics = this.helper.newAnalytics();
        String venueArea = info.getVenueArea();
        if (venueArea == null) {
            venueArea = "";
        }
        AppMetricsBuilder appMetricsBuilderAddToBreadcrumb = appMetricsBuilderNewAnalytics.addToBreadcrumb("decknumber", venueArea).addToBreadcrumb("page.detailname", titleName);
        String tabName = info.getTabName();
        appMetricsBuilderAddToBreadcrumb.addToBreadcrumb("entity.type", tabName != null ? tabName : "").setBreadcrumbState(str).sendBreadcrumb(trailName);
    }

    public final void trackFinderDetailsTabState(String trailName, FinderListItemInfo info, String tabName) {
        Intrinsics.checkNotNullParameter(trailName, "trailName");
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        String startTime = info.getStartTime();
        Intrinsics.checkNotNullExpressionValue(startTime, "getStartTime(...)");
        String upperCase = startTime.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        String titleName = BaseFinderAnalytics.INSTANCE.getTitleName(info.getActivityName(), info.getVenueName(), upperCase);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("content/finder/detail/%s", Arrays.copyOf(new Object[]{com.go.disney.disneycruise.util.StringUtils.transformToAnalyticsString(titleName)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        AppMetricsBuilder appMetricsBuilderNewAnalytics = this.helper.newAnalytics();
        String venueArea = info.getVenueArea();
        if (venueArea == null) {
            venueArea = "";
        }
        AppMetricsBuilder appMetricsBuilderAddToBreadcrumb = appMetricsBuilderNewAnalytics.addToBreadcrumb("decknumber", venueArea).addToBreadcrumb("page.detailname", titleName);
        String tabName2 = info.getTabName();
        Intrinsics.checkNotNullExpressionValue(tabName2, "getTabName(...)");
        appMetricsBuilderAddToBreadcrumb.addToBreadcrumb("entity.type", tabName2).addToBreadcrumb("view.type", tabName).setBreadcrumbState(str).sendBreadcrumb(trailName);
    }

    public final void trackFiltersOpenedAction(String trailName, String tabName) {
        Intrinsics.checkNotNullParameter(trailName, "trailName");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        AppMetricsBuilder appMetricsBuilderNewAnalytics = this.helper.newAnalytics();
        Map.Entry<String, String> FINDER_LINK_CATEGORY_CONTEXT = OnBoardMetricsAnalyticsConstants.FINDER_LINK_CATEGORY_CONTEXT;
        Intrinsics.checkNotNullExpressionValue(FINDER_LINK_CATEGORY_CONTEXT, "FINDER_LINK_CATEGORY_CONTEXT");
        appMetricsBuilderNewAnalytics.addToBreadcrumb(FINDER_LINK_CATEGORY_CONTEXT).addToBreadcrumb("entity.type", tabName).setBreadcrumbAction("Filter").sendBreadcrumb(trailName);
    }

    public final void trackFinderDetailPlanningDeskJoinVirtualQueue(String trailName) {
        Intrinsics.checkNotNullParameter(trailName, "trailName");
        AppMetricsBuilder appMetricsBuilderNewAnalytics = this.helper.newAnalytics();
        Map.Entry<String, String> DETAIL_CONTEXT = OnBoardMetricsAnalyticsConstants.DETAIL_CONTEXT;
        Intrinsics.checkNotNullExpressionValue(DETAIL_CONTEXT, "DETAIL_CONTEXT");
        appMetricsBuilderNewAnalytics.addToBreadcrumb(DETAIL_CONTEXT).setBreadcrumbAction("JoinVirtualQueue").sendBreadcrumb(trailName);
    }

    public final void trackFinderDetailPlanningDeskRemoveMeFromQueue(String trailName, int position) {
        Intrinsics.checkNotNullParameter(trailName, "trailName");
        AppMetricsBuilder appMetricsBuilderNewAnalytics = this.helper.newAnalytics();
        Map.Entry<String, String> DETAIL_CONTEXT = OnBoardMetricsAnalyticsConstants.DETAIL_CONTEXT;
        Intrinsics.checkNotNullExpressionValue(DETAIL_CONTEXT, "DETAIL_CONTEXT");
        appMetricsBuilderNewAnalytics.addToBreadcrumb(DETAIL_CONTEXT).addToBreadcrumb("waittime", String.valueOf(position)).setBreadcrumbAction("RemoveMeVirtualQueue").sendBreadcrumb(trailName);
    }

    public final void trackBookableCtaInvalidDeeplink(String url) {
        HashMap map = new HashMap();
        if (url == null) {
            map.put("errorInfo", "");
        } else {
            map.put("errorInfo", url);
        }
        this.helper.recordCustomEvent("deepLinkEvent", "invalid.url", map);
    }
}
