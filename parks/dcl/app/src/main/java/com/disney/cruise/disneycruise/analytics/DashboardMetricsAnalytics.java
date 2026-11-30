package com.disney.cruise.disneycruise.analytics;

import com.disney.cruise.disneycruise.model.Plan;
import com.go.disney.disneycruise.analytics.AppMetricsBuilder;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsHelper;
import com.go.disney.disneycruise.util.StringUtils;
import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jivesoftware.smackx.jingle_filetransfer.element.JingleFileTransferChild;

/* JADX INFO: compiled from: DashboardMetricsAnalytics.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0011\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0014\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0012J\u001d\u0010\u0016\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0006¢\u0006\u0004\b\u0016\u0010\u0012J\u0015\u0010\u0017\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\u0018J\u001d\u0010\u001b\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0006¢\u0006\u0004\b\u001b\u0010\u0012J\u001d\u0010\u001e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010 \u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b \u0010\u001fJ\u001d\u0010\"\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u000b¢\u0006\u0004\b\"\u0010\u000fJ\u001d\u0010#\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u000b¢\u0006\u0004\b#\u0010\u000fJ\u001d\u0010'\u001a\u00020\r2\u000e\u0010&\u001a\n\u0018\u00010$j\u0004\u0018\u0001`%¢\u0006\u0004\b'\u0010(R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010)¨\u0006*"}, d2 = {"Lcom/disney/cruise/disneycruise/analytics/DashboardMetricsAnalytics;", "", "Lcom/go/disney/disneycruise/onboard/analytics/OnBoardMetricsAnalyticsHelper;", "helper", "<init>", "(Lcom/go/disney/disneycruise/onboard/analytics/OnBoardMetricsAnalyticsHelper;)V", "", "nameToBeFormatted", "getStringFormatted", "(Ljava/lang/String;)Ljava/lang/String;", "trailName", "", JingleFileTransferChild.ELEM_SIZE, "", "trackDashboardTapUserPlansState", "(Ljava/lang/String;I)V", "myItinerary", "trackDashboardTapMyItinerary", "(Ljava/lang/String;Ljava/lang/String;)V", "debarkationInformation", "trackDashboardTapDebarkationInformation", "futureCruiseSection", "trackDashboardTapFutureCruiseSection", "trackDashboardTapPlanningDeskRemoveMeFromQueue", "(Ljava/lang/String;)V", "trackDashboardTapPlanningDeskLearnMore", "viewAllMyPlans", "trackDashboardTapViewAllMyPlans", "Lcom/disney/cruise/disneycruise/model/Plan;", "plan", "trackDashboardTapUnfavorite", "(Ljava/lang/String;Lcom/disney/cruise/disneycruise/model/Plan;)V", "trackDashboardTapViewMenu", "cardPosition", "trackDashboardViewSpotlightCardAction", "trackDashboardTapSpotlightCardAction", "Ljava/lang/Exception;", "Lkotlin/Exception;", "e", "recordHandledException", "(Ljava/lang/Exception;)V", "Lcom/go/disney/disneycruise/onboard/analytics/OnBoardMetricsAnalyticsHelper;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DashboardMetricsAnalytics {
    private final OnBoardMetricsAnalyticsHelper helper;

    public DashboardMetricsAnalytics(OnBoardMetricsAnalyticsHelper helper) {
        Intrinsics.checkNotNullParameter(helper, "helper");
        this.helper = helper;
    }

    public final void trackDashboardTapUserPlansState(String trailName, int size) {
        Intrinsics.checkNotNullParameter(trailName, "trailName");
        this.helper.newAnalytics().addToBreadcrumb("plans.total", String.valueOf(size)).setBreadcrumbState("content/dashboard").sendBreadcrumb(trailName);
    }

    public final void trackDashboardTapMyItinerary(String trailName, String myItinerary) {
        Intrinsics.checkNotNullParameter(trailName, "trailName");
        Intrinsics.checkNotNullParameter(myItinerary, "myItinerary");
        AppMetricsBuilder appMetricsBuilderNewAnalytics = this.helper.newAnalytics();
        Map.Entry<String, String> DASHBOARD_CONTEXT = OnBoardMetricsAnalyticsConstants.DASHBOARD_CONTEXT;
        Intrinsics.checkNotNullExpressionValue(DASHBOARD_CONTEXT, "DASHBOARD_CONTEXT");
        appMetricsBuilderNewAnalytics.addToBreadcrumb(DASHBOARD_CONTEXT).setBreadcrumbAction(getStringFormatted(myItinerary)).sendBreadcrumb(trailName);
    }

    public final void trackDashboardTapDebarkationInformation(String trailName, String debarkationInformation) {
        Intrinsics.checkNotNullParameter(trailName, "trailName");
        Intrinsics.checkNotNullParameter(debarkationInformation, "debarkationInformation");
        AppMetricsBuilder appMetricsBuilderNewAnalytics = this.helper.newAnalytics();
        Map.Entry<String, String> DASHBOARD_CONTEXT = OnBoardMetricsAnalyticsConstants.DASHBOARD_CONTEXT;
        Intrinsics.checkNotNullExpressionValue(DASHBOARD_CONTEXT, "DASHBOARD_CONTEXT");
        appMetricsBuilderNewAnalytics.addToBreadcrumb(DASHBOARD_CONTEXT).setBreadcrumbAction(getStringFormatted(debarkationInformation)).sendBreadcrumb(trailName);
    }

    public final void trackDashboardTapFutureCruiseSection(String trailName, String futureCruiseSection) {
        Intrinsics.checkNotNullParameter(trailName, "trailName");
        Intrinsics.checkNotNullParameter(futureCruiseSection, "futureCruiseSection");
        AppMetricsBuilder appMetricsBuilderNewAnalytics = this.helper.newAnalytics();
        Map.Entry<String, String> DASHBOARD_CONTEXT = OnBoardMetricsAnalyticsConstants.DASHBOARD_CONTEXT;
        Intrinsics.checkNotNullExpressionValue(DASHBOARD_CONTEXT, "DASHBOARD_CONTEXT");
        appMetricsBuilderNewAnalytics.addToBreadcrumb(DASHBOARD_CONTEXT).setBreadcrumbAction(getStringFormatted(futureCruiseSection)).sendBreadcrumb(trailName);
    }

    public final void trackDashboardTapPlanningDeskRemoveMeFromQueue(String trailName) {
        Intrinsics.checkNotNullParameter(trailName, "trailName");
        AppMetricsBuilder appMetricsBuilderNewAnalytics = this.helper.newAnalytics();
        Map.Entry<String, String> DASHBOARD_CONTEXT = OnBoardMetricsAnalyticsConstants.DASHBOARD_CONTEXT;
        Intrinsics.checkNotNullExpressionValue(DASHBOARD_CONTEXT, "DASHBOARD_CONTEXT");
        appMetricsBuilderNewAnalytics.addToBreadcrumb(DASHBOARD_CONTEXT).setBreadcrumbAction("RemoveMeVirtualQueue").sendBreadcrumb(trailName);
    }

    public final void trackDashboardTapPlanningDeskLearnMore(String trailName) {
        Intrinsics.checkNotNullParameter(trailName, "trailName");
        AppMetricsBuilder appMetricsBuilderNewAnalytics = this.helper.newAnalytics();
        Map.Entry<String, String> DASHBOARD_CONTEXT = OnBoardMetricsAnalyticsConstants.DASHBOARD_CONTEXT;
        Intrinsics.checkNotNullExpressionValue(DASHBOARD_CONTEXT, "DASHBOARD_CONTEXT");
        appMetricsBuilderNewAnalytics.addToBreadcrumb(DASHBOARD_CONTEXT).setBreadcrumbAction("PlanningDeskLearnMore").sendBreadcrumb(trailName);
    }

    public final void trackDashboardTapViewAllMyPlans(String trailName, String viewAllMyPlans) {
        Intrinsics.checkNotNullParameter(trailName, "trailName");
        Intrinsics.checkNotNullParameter(viewAllMyPlans, "viewAllMyPlans");
        AppMetricsBuilder appMetricsBuilderNewAnalytics = this.helper.newAnalytics();
        Map.Entry<String, String> DASHBOARD_CONTEXT = OnBoardMetricsAnalyticsConstants.DASHBOARD_CONTEXT;
        Intrinsics.checkNotNullExpressionValue(DASHBOARD_CONTEXT, "DASHBOARD_CONTEXT");
        appMetricsBuilderNewAnalytics.addToBreadcrumb(DASHBOARD_CONTEXT).setBreadcrumbAction(getStringFormatted(viewAllMyPlans)).sendBreadcrumb(trailName);
    }

    public final void trackDashboardTapUnfavorite(String trailName, Plan plan) {
        Intrinsics.checkNotNullParameter(trailName, "trailName");
        Intrinsics.checkNotNullParameter(plan, "plan");
        AppMetricsBuilder appMetricsBuilderNewAnalytics = this.helper.newAnalytics();
        Map.Entry<String, String> DASHBOARD_CONTEXT = OnBoardMetricsAnalyticsConstants.DASHBOARD_CONTEXT;
        Intrinsics.checkNotNullExpressionValue(DASHBOARD_CONTEXT, "DASHBOARD_CONTEXT");
        appMetricsBuilderNewAnalytics.addToBreadcrumb(DASHBOARD_CONTEXT).setBreadcrumbAction("Unfavorite").sendBreadcrumb(trailName);
    }

    public final void trackDashboardTapViewMenu(String trailName, Plan plan) {
        Intrinsics.checkNotNullParameter(trailName, "trailName");
        Intrinsics.checkNotNullParameter(plan, "plan");
        AppMetricsBuilder appMetricsBuilderNewAnalytics = this.helper.newAnalytics();
        Map.Entry<String, String> DASHBOARD_CONTEXT = OnBoardMetricsAnalyticsConstants.DASHBOARD_CONTEXT;
        Intrinsics.checkNotNullExpressionValue(DASHBOARD_CONTEXT, "DASHBOARD_CONTEXT");
        appMetricsBuilderNewAnalytics.addToBreadcrumb(DASHBOARD_CONTEXT).setBreadcrumbAction("ViewMenu").sendBreadcrumb(trailName);
    }

    public final void trackDashboardViewSpotlightCardAction(String trailName, int cardPosition) {
        Intrinsics.checkNotNullParameter(trailName, "trailName");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.getDefault(), "SpotlightCard_%d", Arrays.copyOf(new Object[]{Integer.valueOf(cardPosition)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        AppMetricsBuilder appMetricsBuilderNewAnalytics = this.helper.newAnalytics();
        Map.Entry<String, String> DASHBOARD_CONTEXT = OnBoardMetricsAnalyticsConstants.DASHBOARD_CONTEXT;
        Intrinsics.checkNotNullExpressionValue(DASHBOARD_CONTEXT, "DASHBOARD_CONTEXT");
        appMetricsBuilderNewAnalytics.addToBreadcrumb(DASHBOARD_CONTEXT).setBreadcrumbAction(str).sendBreadcrumb(trailName);
    }

    public final void trackDashboardTapSpotlightCardAction(String trailName, int cardPosition) {
        Intrinsics.checkNotNullParameter(trailName, "trailName");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.getDefault(), "SpotlightCardTap_%d", Arrays.copyOf(new Object[]{Integer.valueOf(cardPosition)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        AppMetricsBuilder appMetricsBuilderNewAnalytics = this.helper.newAnalytics();
        Map.Entry<String, String> DASHBOARD_CONTEXT = OnBoardMetricsAnalyticsConstants.DASHBOARD_CONTEXT;
        Intrinsics.checkNotNullExpressionValue(DASHBOARD_CONTEXT, "DASHBOARD_CONTEXT");
        appMetricsBuilderNewAnalytics.addToBreadcrumb(DASHBOARD_CONTEXT).setBreadcrumbAction(str).sendBreadcrumb(trailName);
    }

    private final String getStringFormatted(String nameToBeFormatted) {
        String strConvertToCamelCaseWithNewLine = StringUtils.convertToCamelCaseWithNewLine(nameToBeFormatted);
        Intrinsics.checkNotNullExpressionValue(strConvertToCamelCaseWithNewLine, "convertToCamelCaseWithNewLine(...)");
        return strConvertToCamelCaseWithNewLine;
    }

    public final void recordHandledException(Exception e) {
        this.helper.recordHandledException(e);
    }
}
