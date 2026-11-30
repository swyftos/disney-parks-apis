package com.disney.cruise.disneycruise.analytics;

import com.disney.cruise.disneycruise.UserDataSession;
import com.disney.cruise.disneycruise.model.Plan;
import com.disney.cruise.disneycruise.model.ScheduleTime;
import com.disney.cruise.disneycruise.model.VoyageDay;
import com.go.disney.disneycruise.analytics.AdobeAnalyticsHelper;
import com.go.disney.disneycruise.common.ext.StringUtils;
import com.go.disney.disneycruise.home.HomeScreenContent;
import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.onboard.content.feature.spotlight.ui.SpotlightDetailsFragment;
import com.go.disney.disneycruise.onboard.content.feature.spotlight.vo.SpotlightItem;
import com.go.disney.disneycruise.util.DateUtils;
import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: compiled from: DashboardAnalytics.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\bJ\r\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\bJ\r\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\bJ\r\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\bJ\r\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\bJ\r\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\bJ\r\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\bJ\u0015\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\bJ\r\u0010\u0015\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\bJ\r\u0010\u0016\u001a\u00020\u0006¢\u0006\u0004\b\u0016\u0010\bJ\r\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\u0017\u0010\bJ\u0015\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0006¢\u0006\u0004\b\u001c\u0010\bJ\r\u0010\u001d\u001a\u00020\u0006¢\u0006\u0004\b\u001d\u0010\bJ\r\u0010\u001e\u001a\u00020\u0006¢\u0006\u0004\b\u001e\u0010\bJ\u0015\u0010!\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J\u001d\u0010&\u001a\u00020\u00062\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020\u0018¢\u0006\u0004\b&\u0010'J\u001d\u0010(\u001a\u00020\u00062\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020\u0018¢\u0006\u0004\b(\u0010'J\u0015\u0010+\u001a\u00020\u00062\u0006\u0010*\u001a\u00020)¢\u0006\u0004\b+\u0010,J\r\u0010-\u001a\u00020\u0006¢\u0006\u0004\b-\u0010\bJ\u0015\u0010.\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b.\u0010\"J)\u00102\u001a\u00020\u00062\u0006\u0010/\u001a\u00020\u00102\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u001000¢\u0006\u0004\b2\u00103J\r\u00104\u001a\u00020\u0006¢\u0006\u0004\b4\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00105¨\u00066"}, d2 = {"Lcom/disney/cruise/disneycruise/analytics/DashboardAnalytics;", "", "Lcom/go/disney/disneycruise/onboard/analytics/DclOnBoardAnalyticsHelper;", "helper", "<init>", "(Lcom/go/disney/disneycruise/onboard/analytics/DclOnBoardAnalyticsHelper;)V", "", "trackDashboardAuthenticatedState", "()V", "trackGoToLinkYourStateroomAction", "trackExploreActivitiesAction", "trackNoStateroomLinkedState", "trackDashboardTapShipTimeAction", "trackDashboardTapShipTimeHalfStackCloseAction", "trackDashboardTapChatAction", "trackDashboardTapViewAllPurchasesAction", "", "transactionTitleText", "trackDashboardTapViewReceiptAction", "(Ljava/lang/String;)V", "trackDashboardViewPurchaseAvailableAction", "trackDashboardTapMyItinerary", "trackDashboardTapDebarkationInformation", "trackDashboardTapFutureCruiseSection", "", "position", "trackDashboardTapPlanningDeskRemoveMeFromQueue", "(I)V", "trackDashboardTapPlanningDeskLearnMore", "trackDashboardTapViewAllMyPlans", "trackDashboardViewMyPlansSection", "Lcom/disney/cruise/disneycruise/model/Plan;", "plan", "trackDashboardTapUnfavorite", "(Lcom/disney/cruise/disneycruise/model/Plan;)V", "Lcom/go/disney/disneycruise/onboard/content/feature/spotlight/vo/SpotlightItem;", SpotlightDetailsFragment.ARGS_KEY_SPOTLIGHT_ITEM, "cardPosition", "trackDashboardViewSpotlightCardAction", "(Lcom/go/disney/disneycruise/onboard/content/feature/spotlight/vo/SpotlightItem;I)V", "trackDashboardTapSpotlightCardAction", "Lcom/go/disney/disneycruise/home/HomeScreenContent$Bookables$Section$Tile;", "bookableTile", "trackDashboardTapBookable", "(Lcom/go/disney/disneycruise/home/HomeScreenContent$Bookables$Section$Tile;)V", "trackLearnMoreCTAActionTap", "trackViewMenuCTAActionTap", "value", "", "data", "trackCardTapAction", "(Ljava/lang/String;Ljava/util/Map;)V", "trackDisneyUnchartedAdventureCardViewState", "Lcom/go/disney/disneycruise/onboard/analytics/DclOnBoardAnalyticsHelper;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DashboardAnalytics {
    private final DclOnBoardAnalyticsHelper helper;

    @Inject
    public DashboardAnalytics(DclOnBoardAnalyticsHelper helper) {
        Intrinsics.checkNotNullParameter(helper, "helper");
        this.helper = helper;
    }

    public final void trackDashboardAuthenticatedState() {
        this.helper.newAnalytics().addContextData("entity.type", "Dashboard").addContextData(AnalyticsConstants.DASHBOARD_CONTEXT).trackState("content/dashboard");
    }

    public final void trackGoToLinkYourStateroomAction() {
        this.helper.newAnalytics().addContextData("link.category=", AnalyticsConstants.NO_STATEROOM_LINKED).trackAction(AnalyticsConstants.GO_TO_LINK_YOUR_STATEROOM_ACTION);
    }

    public final void trackExploreActivitiesAction() {
        this.helper.newAnalytics().addContextData("link.category=", AnalyticsConstants.NO_STATEROOM_LINKED).trackAction(AnalyticsConstants.EXPLORE_ACTIVITIES_ACTION);
    }

    public final void trackNoStateroomLinkedState() {
        this.helper.newAnalytics().addContextData("entity.type", AnalyticsConstants.NO_STATEROOM_LINKED).trackState(AnalyticsConstants.NO_STATEROOM_LINKED_STATE);
    }

    public final void trackDashboardTapShipTimeAction() {
        this.helper.newAnalytics().addContextData(AnalyticsConstants.DASHBOARD_CONTEXT).trackAction(AnalyticsConstants.DASHBOARD_SHIP_TIME);
    }

    public final void trackDashboardTapShipTimeHalfStackCloseAction() {
        this.helper.newAnalytics().addContextData(AnalyticsConstants.DASHBOARD_CONTEXT).trackAction(AnalyticsConstants.DASHBOARD_SHIP_TIME_HALFSTACK_CLOSE);
    }

    public final void trackDashboardTapChatAction() {
        this.helper.newAnalytics().addContextData(AnalyticsConstants.DASHBOARD_CONTEXT).trackAction("Chat");
    }

    public final void trackDashboardTapViewAllPurchasesAction() {
        this.helper.newAnalytics().addContextData(AnalyticsConstants.DASHBOARD_CONTEXT).trackAction(AnalyticsConstants.DASHBOARD_VIEW_ALL_PURCHASES);
    }

    public final void trackDashboardTapViewReceiptAction(String transactionTitleText) {
        Intrinsics.checkNotNullParameter(transactionTitleText, "transactionTitleText");
        this.helper.newAnalytics().addContextData(AnalyticsConstants.DASHBOARD_CONTEXT).trackAction(AnalyticsConstants.VIEW_RECEIPT_PREFIX + StringUtils.removeNonAlphanumericWithSlashAndSpace(transactionTitleText));
    }

    public final void trackDashboardViewPurchaseAvailableAction() {
        this.helper.newAnalytics().addContextData(AnalyticsConstants.DASHBOARD_CONTEXT).trackAction(AnalyticsConstants.DASHBOARD_VIEW_PURCHASE_AVAILABLE);
    }

    public final void trackDashboardTapMyItinerary() {
        this.helper.newAnalytics().addContextData(AnalyticsConstants.DASHBOARD_CONTEXT).trackAction(AnalyticsConstants.DASHBOARD_DESTINATION_INFO);
    }

    public final void trackDashboardTapDebarkationInformation() {
        this.helper.newAnalytics().addContextData(AnalyticsConstants.DASHBOARD_CONTEXT).trackAction(AnalyticsConstants.DEBARKATION_INFO_ACTION);
    }

    public final void trackDashboardTapFutureCruiseSection() {
        this.helper.newAnalytics().addContextData(AnalyticsConstants.DASHBOARD_CONTEXT).trackAction(AnalyticsConstants.FUTURE_CRUISE_DISCOUNT_ACTION);
    }

    public final void trackDashboardTapPlanningDeskRemoveMeFromQueue(int position) {
        this.helper.newAnalytics().addContextData(AnalyticsConstants.DASHBOARD_CONTEXT).addContextData("waittime", String.valueOf(position)).trackAction("RemoveMeVirtualQueue");
    }

    public final void trackDashboardTapPlanningDeskLearnMore() {
        this.helper.newAnalytics().addContextData(AnalyticsConstants.DASHBOARD_CONTEXT).trackAction("PlanningDeskLearnMore");
    }

    public final void trackDashboardTapViewAllMyPlans() {
        this.helper.newAnalytics().addContextData(AnalyticsConstants.DASHBOARD_CONTEXT).trackAction(AnalyticsConstants.DASHBOARD_SEE_ALL_PLANS);
    }

    public final void trackDashboardViewMyPlansSection() {
        this.helper.newAnalytics().addContextData(AnalyticsConstants.DASHBOARD_CONTEXT).trackAction(AnalyticsConstants.DASHBOARD_MY_PLANS_VIEW_ACTION);
    }

    public final void trackDashboardTapUnfavorite(Plan plan) {
        Intrinsics.checkNotNullParameter(plan, "plan");
        this.helper.newAnalytics().addContextData(AnalyticsConstants.DASHBOARD_CONTEXT).addContextData("entity.type", plan.getDisplayCategory()).addContextData("page.detailname", plan.getTitle()).addContextData("onesourceid", plan.getId()).addContextData("location", plan.getLocationName()).addContextData(AnalyticsConstants.ITINERARY_DAY, UserDataSession.getInstance().getDaySelectDay()).addContextData("itinerary.time", DateUtils.format12HourTime(plan.getStartDate())).trackAction("Unfavorite");
    }

    public final void trackDashboardViewSpotlightCardAction(SpotlightItem spotlightItem, int cardPosition) {
        Intrinsics.checkNotNullParameter(spotlightItem, "spotlightItem");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.getDefault(), "SpotlightCard_%d", Arrays.copyOf(new Object[]{Integer.valueOf(cardPosition)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        this.helper.newAnalytics().addContextData(AnalyticsConstants.DASHBOARD_CONTEXT).addContextData("assetid", spotlightItem.getName()).trackAction(str);
    }

    public final void trackDashboardTapSpotlightCardAction(SpotlightItem spotlightItem, int cardPosition) {
        Intrinsics.checkNotNullParameter(spotlightItem, "spotlightItem");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.getDefault(), "SpotlightCardTap_%d", Arrays.copyOf(new Object[]{Integer.valueOf(cardPosition)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        this.helper.newAnalytics().addContextData(AnalyticsConstants.DASHBOARD_CONTEXT).addContextData("assetid", spotlightItem.getName()).trackAction(str);
    }

    public final void trackDashboardTapBookable(HomeScreenContent.Bookables.Section.Tile bookableTile) {
        Intrinsics.checkNotNullParameter(bookableTile, "bookableTile");
        this.helper.newAnalytics().addContextData(AnalyticsConstants.DASHBOARD_CONTEXT).addContextData("entity.type", bookableTile.getLabel()).addContextData(com.go.disney.disneycruise.athome.utils.AnalyticsConstants.SELF_SERVICE_INITIATED, "1").addContextData(com.go.disney.disneycruise.athome.utils.AnalyticsConstants.SELF_SERVICE_TYPE, com.go.disney.disneycruise.athome.utils.AnalyticsConstants.ENTITY_TYPES_TO_SELFSERVICE_TYPES.getOrDefault(bookableTile.getLabel(), "unknown")).trackAction(com.go.disney.disneycruise.util.StringUtils.convertToCamelCaseNoSpacing(bookableTile.getLabel()) + AnalyticsConstants.BOOKABLES);
    }

    public final void trackLearnMoreCTAActionTap() {
        this.helper.newAnalytics().addContextData(AnalyticsConstants.DASHBOARD_CONTEXT).trackAction(AnalyticsConstants.LEARN_MORE_DINING_ACTION);
    }

    public final void trackViewMenuCTAActionTap(Plan plan) {
        String mealPeriodType;
        String day;
        Intrinsics.checkNotNullParameter(plan, "plan");
        ScheduleTime scheduleTime = plan.getScheduleTime();
        if (scheduleTime == null || (mealPeriodType = scheduleTime.getMealPeriodType()) == null) {
            mealPeriodType = plan.mealPeriodType;
        }
        String str = AnalyticsConstants.VIEW + com.go.disney.disneycruise.util.StringUtils.capitalize(mealPeriodType) + AnalyticsConstants.MENU;
        AdobeAnalyticsHelper.AnalyticsBuilder analyticsBuilderAddContextData = this.helper.newAnalytics().addContextData(AnalyticsConstants.DASHBOARD_CONTEXT);
        VoyageDay voyageDay = plan.getVoyageDay();
        if (voyageDay == null || (day = voyageDay.getDay()) == null) {
            day = "N/A";
        }
        analyticsBuilderAddContextData.addContextData(AnalyticsConstants.ITINERARY_DAY, day).addContextData("page.detailname", plan.getTitle()).trackAction(str);
    }

    public final void trackCardTapAction(String value, Map<String, String> data) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(data, "data");
        this.helper.newAnalytics().addContextData(data).trackAction(value);
    }

    public final void trackDisneyUnchartedAdventureCardViewState() {
        this.helper.newAnalytics().addContextData(AnalyticsConstants.DASHBOARD_CONTEXT).trackAction(AnalyticsConstants.DISNEY_UNCHARTED_ADVENTURE);
    }
}
