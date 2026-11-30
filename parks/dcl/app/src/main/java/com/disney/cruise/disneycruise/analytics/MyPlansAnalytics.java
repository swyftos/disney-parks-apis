package com.disney.cruise.disneycruise.analytics;

import com.disney.cruise.disneycruise.UserDataSession;
import com.disney.cruise.disneycruise.model.Plan;
import com.disney.cruise.disneycruise.model.ScheduleTime;
import com.go.disney.disneycruise.analytics.AdobeAnalyticsHelper;
import com.go.disney.disneycruise.common.model.Analytics;
import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.onboard.content.feature.destinationinfo.ui.DestinationInfoFragment;
import com.go.disney.disneycruise.util.StringUtils;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MyPlansAnalytics.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010&\n\u0002\b\u0010\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J-\u0010\u0014\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00062\u0014\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J-\u0010\u0016\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00062\u0014\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0012¢\u0006\u0004\b\u0016\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\nJ\r\u0010\u0019\u001a\u00020\b¢\u0006\u0004\b\u0019\u0010\fJ\r\u0010\u001a\u001a\u00020\b¢\u0006\u0004\b\u001a\u0010\fJ\r\u0010\u001b\u001a\u00020\b¢\u0006\u0004\b\u001b\u0010\fJ\r\u0010\u001c\u001a\u00020\b¢\u0006\u0004\b\u001c\u0010\fJ)\u0010!\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u001f¢\u0006\u0004\b!\u0010\"J'\u0010%\u001a\u00020\b2\u0006\u0010#\u001a\u00020\u00062\u0006\u0010$\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b%\u0010&J/\u0010(\u001a\u00020\b2\u0006\u0010#\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u00062\u0006\u0010$\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b(\u0010)J'\u0010*\u001a\u00020\b2\u0006\u0010#\u001a\u00020\u00062\u0006\u0010$\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b*\u0010&J/\u0010+\u001a\u00020\b2\u0006\u0010#\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u00062\u0006\u0010$\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b+\u0010)J\u0019\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0012¢\u0006\u0004\b,\u0010-R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010.¨\u0006/"}, d2 = {"Lcom/disney/cruise/disneycruise/analytics/MyPlansAnalytics;", "", "Lcom/go/disney/disneycruise/onboard/analytics/DclOnBoardAnalyticsHelper;", "helper", "<init>", "(Lcom/go/disney/disneycruise/onboard/analytics/DclOnBoardAnalyticsHelper;)V", "", DestinationInfoFragment.ARGS_KEY_VOYAGE_DAY, "", "trackDiningRotationState", "(Ljava/lang/String;)V", "trackMyPlansState", "()V", "Lcom/go/disney/disneycruise/common/model/Analytics;", "analytics", "trackAnalytics", "(Lcom/go/disney/disneycruise/common/model/Analytics;)V", "value", "", "data", "trackState", "(Ljava/lang/String;Ljava/util/Map;)V", "trackAction", "location", "trackMyPlansDestinationTap", "trackPushNotificationsTapped", "trackMyPlansAddActivitiesTap", "trackLearnMoreCTATap", "trackDiningRotationLearnMoreCTATap", "Lcom/disney/cruise/disneycruise/model/Plan;", "plan", "", "linkCategory", "trackViewMenuCTATap", "(Lcom/disney/cruise/disneycruise/model/Plan;Ljava/util/Map$Entry;)V", "title", "mealType", "trackDiningMenuListState", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "menuSelected", "trackMenuSelectionTap", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "trackDiningMenuDetailsState", "trackDiningMenuDetailsTabActionTap", "getGlobalContextData", "()Ljava/util/Map;", "Lcom/go/disney/disneycruise/onboard/analytics/DclOnBoardAnalyticsHelper;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMyPlansAnalytics.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MyPlansAnalytics.kt\ncom/disney/cruise/disneycruise/analytics/MyPlansAnalytics\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,125:1\n1#2:126\n*E\n"})
public final class MyPlansAnalytics {
    private final DclOnBoardAnalyticsHelper helper;

    @Inject
    public MyPlansAnalytics(DclOnBoardAnalyticsHelper helper) {
        Intrinsics.checkNotNullParameter(helper, "helper");
        this.helper = helper;
    }

    public final void trackDiningRotationState(String voyageDay) {
        this.helper.newAnalytics().addContextData(AnalyticsConstants.ITINERARY_DAY, voyageDay).trackState("content/mydiningrotation");
    }

    public final void trackMyPlansState() {
        this.helper.newAnalytics().addContextData("entity.type", "My Plans").addContextData(AnalyticsConstants.MY_PLANS_CONTEXT).trackState("content/myplans");
    }

    public final void trackAnalytics(Analytics analytics) {
        String type = analytics != null ? analytics.getType() : null;
        if (Intrinsics.areEqual(type, "trackState")) {
            trackState(analytics.getValue(), analytics.getData());
        } else if (Intrinsics.areEqual(type, "trackAction")) {
            trackAction(analytics.getValue(), analytics.getData());
        }
    }

    public final void trackState(String value, Map<String, String> data) {
        AdobeAnalyticsHelper.AnalyticsBuilder analyticsBuilderNewAnalytics = this.helper.newAnalytics();
        if (data != null) {
            analyticsBuilderNewAnalytics.addContextData(data);
        }
        if (value != null) {
            analyticsBuilderNewAnalytics.trackState(value);
        }
    }

    public final void trackAction(String value, Map<String, String> data) {
        AdobeAnalyticsHelper.AnalyticsBuilder analyticsBuilderNewAnalytics = this.helper.newAnalytics();
        if (data != null) {
            analyticsBuilderNewAnalytics.addContextData(data);
        }
        if (value != null) {
            analyticsBuilderNewAnalytics.trackAction(value);
        }
    }

    public final void trackMyPlansDestinationTap(String location) {
        Intrinsics.checkNotNullParameter(location, "location");
        this.helper.newAnalytics().addContextData("view.type", location).addContextData(AnalyticsConstants.MY_PLANS_CONTEXT).trackAction(AnalyticsConstants.MY_PLANS_DESTINATION_ACTION, 1);
    }

    public final void trackPushNotificationsTapped() {
        this.helper.newAnalytics().trackAction(AnalyticsConstants.REMINDER_PUSH_ACTION);
    }

    public final void trackMyPlansAddActivitiesTap() {
        this.helper.newAnalytics().addContextData("entity.type", AnalyticsConstants.ADD_ACTIVITIES).addContextData(AnalyticsConstants.MY_PLANS_CONTEXT).trackAction(AnalyticsConstants.MYPLANS_BOOKABLES);
    }

    public final void trackLearnMoreCTATap() {
        this.helper.newAnalytics().addContextData(AnalyticsConstants.MY_PLANS_CONTEXT).trackAction(AnalyticsConstants.LEARN_MORE_DINING_ACTION);
    }

    public final void trackDiningRotationLearnMoreCTATap() {
        this.helper.newAnalytics().addContextData(AnalyticsConstants.DINING_ROTATION_LINK_CATEGORY_CONTEXT).trackAction(AnalyticsConstants.LEARN_MORE_DINING_ACTION);
    }

    public final void trackViewMenuCTATap(Plan plan, Map.Entry<String, String> linkCategory) {
        String mealPeriodType;
        Intrinsics.checkNotNullParameter(plan, "plan");
        Intrinsics.checkNotNullParameter(linkCategory, "linkCategory");
        ScheduleTime scheduleTime = plan.getScheduleTime();
        if (scheduleTime == null || (mealPeriodType = scheduleTime.getMealPeriodType()) == null) {
            mealPeriodType = plan.mealPeriodType;
        }
        this.helper.newAnalytics().addContextData(linkCategory).addContextData(AnalyticsConstants.ITINERARY_DAY, plan.getVoyageDay().getDay()).addContextData("page.detailname", plan.getTitle()).trackAction(AnalyticsConstants.VIEW + StringUtils.capitalize(mealPeriodType) + AnalyticsConstants.MENU);
    }

    public final void trackDiningMenuListState(String title, String mealType, String voyageDay) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(mealType, "mealType");
        AdobeAnalyticsHelper.AnalyticsBuilder analyticsBuilderNewAnalytics = this.helper.newAnalytics();
        if (voyageDay == null || voyageDay.length() == 0) {
            voyageDay = UserDataSession.getInstance().getDaySelectDay();
        }
        analyticsBuilderNewAnalytics.addContextData(AnalyticsConstants.ITINERARY_DAY, voyageDay).addContextData("entity.type", AnalyticsConstants.DINING_MENU_LIST_ENTITY_TYPE).addContextData("page.detailname", title).addContextData("view.type", StringUtils.capitalize(mealType)).trackState(AnalyticsConstants.DINING_MENU_SELECTION_STATE);
    }

    public final void trackMenuSelectionTap(String title, String menuSelected, String mealType, String voyageDay) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(menuSelected, "menuSelected");
        Intrinsics.checkNotNullParameter(mealType, "mealType");
        AdobeAnalyticsHelper.AnalyticsBuilder analyticsBuilderAddContextData = this.helper.newAnalytics().addContextData("assetid", menuSelected);
        if (voyageDay == null || voyageDay.length() == 0) {
            voyageDay = UserDataSession.getInstance().getDaySelectDay();
        }
        analyticsBuilderAddContextData.addContextData(AnalyticsConstants.ITINERARY_DAY, voyageDay).addContextData("entity.type", AnalyticsConstants.DINING_MENU_LIST_ENTITY_TYPE).addContextData("page.detailname", title).addContextData("view.type", StringUtils.capitalize(mealType)).trackAction(AnalyticsConstants.MENU_SELECTION);
    }

    public final void trackDiningMenuDetailsState(String title, String mealType, String voyageDay) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(mealType, "mealType");
        AdobeAnalyticsHelper.AnalyticsBuilder analyticsBuilderNewAnalytics = this.helper.newAnalytics();
        if (voyageDay == null || voyageDay.length() == 0) {
            voyageDay = UserDataSession.getInstance().getDaySelectDay();
        }
        analyticsBuilderNewAnalytics.addContextData(AnalyticsConstants.ITINERARY_DAY, voyageDay).addContextData("entity.type", AnalyticsConstants.DINING_MENU_LIST_ENTITY_TYPE).addContextData("page.detailname", title).addContextData("view.type", StringUtils.capitalize(mealType)).trackState(AnalyticsConstants.DINING_MENU_STATE);
    }

    public final void trackDiningMenuDetailsTabActionTap(String title, String menuSelected, String mealType, String voyageDay) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(menuSelected, "menuSelected");
        Intrinsics.checkNotNullParameter(mealType, "mealType");
        AdobeAnalyticsHelper.AnalyticsBuilder analyticsBuilderAddContextData = this.helper.newAnalytics().addContextData("assetid", menuSelected);
        if (voyageDay == null || voyageDay.length() == 0) {
            voyageDay = UserDataSession.getInstance().getDaySelectDay();
        }
        analyticsBuilderAddContextData.addContextData(AnalyticsConstants.ITINERARY_DAY, voyageDay).addContextData(AnalyticsConstants.DINING_LINK_CATEGORY_CONTEXT).addContextData("page.detailname", title).addContextData("view.type", StringUtils.capitalize(mealType)).trackAction(AnalyticsConstants.MENU_NAV);
    }

    public final Map<String, String> getGlobalContextData() {
        Map<String, String> globalContextData = this.helper.getGlobalContextData();
        Intrinsics.checkNotNullExpressionValue(globalContextData, "getGlobalContextData(...)");
        return globalContextData;
    }
}
