package com.disney.cruise.disneycruise.analytics;

import android.text.TextUtils;
import com.disney.cruise.disneycruise.UserDataSession;
import com.disney.cruise.disneycruise.model.FinderListItemInfo;
import com.disney.cruise.disneycruise.model.ScheduleElement;
import com.go.disney.disneycruise.analytics.AdobeAnalyticsHelper;
import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.util.DateUtils;
import com.go.disney.disneycruise.util.StringUtils;
import java.util.Arrays;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: FinderAnalytics.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0013\u0018\u0000 ?2\u00020\u0001:\u0001?B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\b\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\b\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u000eJ\r\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0015\u0010\u000eJ5\u0010\u001c\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u001e\u0010\u000eJ\u001f\u0010!\u001a\u00020\f2\u0006\u0010 \u001a\u00020\u001f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b!\u0010\"J\u0015\u0010%\u001a\u00020\f2\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&J\u001f\u0010'\u001a\u00020\f2\u0006\u0010$\u001a\u00020#2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b'\u0010(J\r\u0010)\u001a\u00020\f¢\u0006\u0004\b)\u0010\u0012J\r\u0010*\u001a\u00020\f¢\u0006\u0004\b*\u0010\u0012J%\u0010/\u001a\u00020\f2\b\u0010,\u001a\u0004\u0018\u00010+2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00060-¢\u0006\u0004\b/\u00100J\r\u00101\u001a\u00020\f¢\u0006\u0004\b1\u0010\u0012J\u0015\u00101\u001a\u00020\f2\u0006\u00102\u001a\u00020+¢\u0006\u0004\b1\u00103J\u0015\u00104\u001a\u00020\f2\u0006\u00102\u001a\u00020+¢\u0006\u0004\b4\u00103J\r\u00105\u001a\u00020\f¢\u0006\u0004\b5\u0010\u0012J\r\u00106\u001a\u00020\f¢\u0006\u0004\b6\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00107R\u001a\u00108\u001a\u00020\u00068\u0006X\u0086D¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u001a\u0010<\u001a\u00020\u00068\u0006X\u0086D¢\u0006\f\n\u0004\b<\u00109\u001a\u0004\b=\u0010;R\u0014\u0010>\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\b>\u00109¨\u0006@"}, d2 = {"Lcom/disney/cruise/disneycruise/analytics/FinderAnalytics;", "Lcom/disney/cruise/disneycruise/analytics/BaseFinderAnalytics;", "Lcom/go/disney/disneycruise/onboard/analytics/DclOnBoardAnalyticsHelper;", "helper", "<init>", "(Lcom/go/disney/disneycruise/onboard/analytics/DclOnBoardAnalyticsHelper;)V", "", "venueArea", "getDeckNumber", "(Ljava/lang/String;)Ljava/lang/String;", AnalyticsConstants.CAMPAIGN_ID, "getLocationFromCmp", "", "trackFinderState", "(Ljava/lang/String;)V", "defaultDeckPlanNumber", "trackFinderTapDeckPlansCtaAction", "trackFinderTapChatCtaAction", "()V", "trackFinderTapItineraryDayChangerAction", "tabName", "trackFiltersOpenedAction", "labelName", "eventName", "eventId", "startTime", "", "favorite", "trackFinderTapFavorite", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "trackFinderTabState", "Lcom/disney/cruise/disneycruise/model/ScheduleElement;", "scheduleElement", "trackScheduleElementSelectedAction", "(Lcom/disney/cruise/disneycruise/model/ScheduleElement;Ljava/lang/String;)V", "Lcom/disney/cruise/disneycruise/model/FinderListItemInfo;", "info", "trackFinderDetailsState", "(Lcom/disney/cruise/disneycruise/model/FinderListItemInfo;)V", "trackFinderDetailsTabState", "(Lcom/disney/cruise/disneycruise/model/FinderListItemInfo;Ljava/lang/String;)V", "trackFilterState", "trackFilterClearAction", "", "filterResults", "", "filtersNames", "trackFilterApplyAction", "(Ljava/lang/Integer;Ljava/util/List;)V", "trackFinderDetailPlanningDeskJoinVirtualQueue", "position", "(I)V", "trackFinderDetailPlanningDeskRemoveMeFromQueue", "trackExploreActivitiesCampaignAppLaunchAction", "trackFinderTapSearchEntryAction", "Lcom/go/disney/disneycruise/onboard/analytics/DclOnBoardAnalyticsHelper;", "ANALYTICS_FILTERS_LIST_DELIMITER", "Ljava/lang/String;", "getANALYTICS_FILTERS_LIST_DELIMITER", "()Ljava/lang/String;", "ANALYTICS_FILTERS_ENTITY_TYPE", "getANALYTICS_FILTERS_ENTITY_TYPE", "DAILY_ACTIVITIES_LINK_CATEGORY", "Companion", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FinderAnalytics extends BaseFinderAnalytics {
    private final String ANALYTICS_FILTERS_ENTITY_TYPE;
    private final String ANALYTICS_FILTERS_LIST_DELIMITER;
    private final String DAILY_ACTIVITIES_LINK_CATEGORY;
    private final DclOnBoardAnalyticsHelper helper;

    @Inject
    public FinderAnalytics(DclOnBoardAnalyticsHelper helper) {
        Intrinsics.checkNotNullParameter(helper, "helper");
        this.helper = helper;
        this.ANALYTICS_FILTERS_LIST_DELIMITER = com.go.disney.disneycruise.athome.utils.AnalyticsConstants.ANALYTICS_DELIMITER;
        this.ANALYTICS_FILTERS_ENTITY_TYPE = AnalyticsConstants.EXPLORE_ENTITY_TYPE;
        this.DAILY_ACTIVITIES_LINK_CATEGORY = "DailyActivities";
    }

    public final void trackFinderState(String cmp) {
        this.helper.newAnalytics().addContextData("entity.type", AnalyticsConstants.EXPLORE_ENTITY_TYPE).addContextData(AnalyticsConstants.CAMPAIGN_ID, cmp).addContextData("location", getLocationFromCmp(cmp)).trackState(AnalyticsConstants.EXPLORE_STATE);
    }

    public final void trackFinderTapDeckPlansCtaAction(String defaultDeckPlanNumber) {
        Intrinsics.checkNotNullParameter(defaultDeckPlanNumber, "defaultDeckPlanNumber");
        this.helper.newAnalytics().addContextData(AnalyticsConstants.FINDER_LINK_CATEGORY_CONTEXT).addContextData("decknumber", defaultDeckPlanNumber).trackAction("DeckPlans");
    }

    public final void trackFinderTapChatCtaAction() {
        this.helper.newAnalytics().addContextData(AnalyticsConstants.FINDER_LINK_CATEGORY_CONTEXT).trackAction("Chat");
    }

    public final void trackFinderTapItineraryDayChangerAction() {
        this.helper.newAnalytics().addContextData(AnalyticsConstants.FINDER_LINK_CATEGORY_CONTEXT).trackAction(AnalyticsConstants.ITINERARY_DAY_CHANGER_ACTION);
    }

    public final void trackFiltersOpenedAction(String tabName) {
        this.helper.newAnalytics().addContextData(AnalyticsConstants.FINDER_LINK_CATEGORY_CONTEXT).addContextData("entity.type", tabName).trackAction("Filter");
    }

    public final void trackFinderTapFavorite(String labelName, String eventName, String eventId, String startTime, boolean favorite) {
        String str;
        Intrinsics.checkNotNullParameter(labelName, "labelName");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(eventId, "eventId");
        Intrinsics.checkNotNullParameter(startTime, "startTime");
        if (favorite) {
            str = "Favorite";
        } else {
            str = "Unfavorite";
        }
        AdobeAnalyticsHelper.AnalyticsBuilder analyticsBuilderNewAnalytics = this.helper.newAnalytics();
        analyticsBuilderNewAnalytics.addContextData(AnalyticsConstants.FINDER_LINK_CATEGORY_CONTEXT);
        analyticsBuilderNewAnalytics.addContextData("entity.type", labelName);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str2 = String.format("%s:%s", Arrays.copyOf(new Object[]{eventName, startTime}, 2));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        analyticsBuilderNewAnalytics.addContextData("page.detailname", str2);
        analyticsBuilderNewAnalytics.addContextData("onesourceid", eventId);
        analyticsBuilderNewAnalytics.addContextData(AnalyticsConstants.ITINERARY_DAY, UserDataSession.getInstance().getDaySelectDay());
        analyticsBuilderNewAnalytics.trackAction(str);
    }

    public final void trackFinderTabState(String tabName) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(AnalyticsConstants.FINDER_TABS_STATE_FORMAT, Arrays.copyOf(new Object[]{StringUtils.transformToAnalyticsString(tabName)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        this.helper.newAnalytics().trackState(str);
    }

    public final void trackScheduleElementSelectedAction(ScheduleElement scheduleElement, String tabName) {
        Intrinsics.checkNotNullParameter(scheduleElement, "scheduleElement");
        String str = DateUtils.format12HourTime(scheduleElement.getStartDate());
        String titleName = BaseFinderAnalytics.INSTANCE.getTitleName(scheduleElement.getActivityName(), scheduleElement.getVenueName(), str);
        AdobeAnalyticsHelper.AnalyticsBuilder analyticsBuilderNewAnalytics = this.helper.newAnalytics();
        analyticsBuilderNewAnalytics.addContextData(AnalyticsConstants.FINDER_LINK_CATEGORY_CONTEXT);
        analyticsBuilderNewAnalytics.addContextData("entity.type", tabName);
        analyticsBuilderNewAnalytics.addContextData("page.detailname", titleName);
        analyticsBuilderNewAnalytics.addContextData("location", scheduleElement.getVenueName());
        analyticsBuilderNewAnalytics.addContextData("itinerary.time", str);
        analyticsBuilderNewAnalytics.addContextData("onesourceid", scheduleElement.getActivityId());
        analyticsBuilderNewAnalytics.trackAction("Choose_" + tabName);
    }

    public final void trackFinderDetailsState(FinderListItemInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        String titleName = BaseFinderAnalytics.INSTANCE.getTitleName(info.getActivityName(), info.getVenueName(), "");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("content/finder/detail/%s", Arrays.copyOf(new Object[]{com.go.disney.disneycruise.common.ext.StringUtils.transformToAnalyticsString(titleName)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        String deckNumber = getDeckNumber(info.getVenueArea());
        AdobeAnalyticsHelper.AnalyticsBuilder analyticsBuilderNewAnalytics = this.helper.newAnalytics();
        analyticsBuilderNewAnalytics.addContextData("decknumber", deckNumber);
        analyticsBuilderNewAnalytics.addContextData("page.detailname", titleName);
        String tabName = info.getTabName();
        analyticsBuilderNewAnalytics.addContextData("entity.type", tabName != null ? tabName : "");
        analyticsBuilderNewAnalytics.addContextData(AnalyticsConstants.ITINERARY_DAY, UserDataSession.getInstance().getDaySelectDay());
        analyticsBuilderNewAnalytics.addContextData(AnalyticsConstants.CAMPAIGN_ID, info.getCampaignId());
        analyticsBuilderNewAnalytics.trackState(str);
    }

    public final void trackFinderDetailsTabState(FinderListItemInfo info, String tabName) {
        Intrinsics.checkNotNullParameter(info, "info");
        String titleName = BaseFinderAnalytics.INSTANCE.getTitleName(info.getActivityName(), info.getVenueName(), "");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("content/finder/detail/%s", Arrays.copyOf(new Object[]{StringUtils.transformToAnalyticsString(titleName)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        String deckNumber = getDeckNumber(info.getVenueArea());
        AdobeAnalyticsHelper.AnalyticsBuilder analyticsBuilderNewAnalytics = this.helper.newAnalytics();
        analyticsBuilderNewAnalytics.addContextData("decknumber", deckNumber);
        analyticsBuilderNewAnalytics.addContextData("page.detailname", titleName);
        analyticsBuilderNewAnalytics.addContextData("entity.type", info.getTabName());
        analyticsBuilderNewAnalytics.addContextData("view.type", tabName);
        analyticsBuilderNewAnalytics.addContextData(AnalyticsConstants.ITINERARY_DAY, UserDataSession.getInstance().getDaySelectDay());
        analyticsBuilderNewAnalytics.addContextData(AnalyticsConstants.CAMPAIGN_ID, info.getCampaignId());
        analyticsBuilderNewAnalytics.trackState(str);
    }

    public final void trackFilterState() {
        this.helper.newAnalytics().addContextData("entity.type", this.ANALYTICS_FILTERS_ENTITY_TYPE).trackState(AnalyticsConstants.FILTER_STATE);
    }

    public final void trackFilterClearAction() {
        this.helper.newAnalytics().addContextData(AnalyticsConstants.FINDER_LINK_CATEGORY_CONTEXT).addContextData("entity.type", this.ANALYTICS_FILTERS_ENTITY_TYPE).trackAction(AnalyticsConstants.CLEAR_FILTER_ACTION);
    }

    public final void trackFilterApplyAction(Integer filterResults, List<String> filtersNames) {
        Intrinsics.checkNotNullParameter(filtersNames, "filtersNames");
        AdobeAnalyticsHelper.AnalyticsBuilder analyticsBuilderNewAnalytics = this.helper.newAnalytics();
        analyticsBuilderNewAnalytics.addContextData(AnalyticsConstants.FINDER_LINK_CATEGORY_CONTEXT);
        analyticsBuilderNewAnalytics.addContextData("entity.type", this.ANALYTICS_FILTERS_ENTITY_TYPE);
        analyticsBuilderNewAnalytics.addContextData(AnalyticsConstants.FILTER_SEARCH_RESULTS, String.valueOf(filterResults));
        analyticsBuilderNewAnalytics.addContextData(AnalyticsConstants.FILTER_CATEGORY, TextUtils.join(this.ANALYTICS_FILTERS_LIST_DELIMITER, filtersNames));
        analyticsBuilderNewAnalytics.trackAction(AnalyticsConstants.APPLY_FILTER_ACTION);
    }

    public final void trackFinderDetailPlanningDeskJoinVirtualQueue() {
        this.helper.newAnalytics().addContextData(AnalyticsConstants.DETAIL_CONTEXT).trackAction("JoinVirtualQueue");
    }

    public final void trackFinderDetailPlanningDeskJoinVirtualQueue(int position) {
        this.helper.newAnalytics().addContextData(AnalyticsConstants.DETAIL_CONTEXT).addContextData("waittime", AnalyticsConstants.QUEUE_POSITION + position).trackAction(AnalyticsConstants.AFTER_JOINING_QUEUE);
    }

    public final void trackFinderDetailPlanningDeskRemoveMeFromQueue(int position) {
        this.helper.newAnalytics().addContextData(AnalyticsConstants.DETAIL_CONTEXT).addContextData("waittime", AnalyticsConstants.QUEUE_POSITION + position).trackAction("RemoveMeVirtualQueue");
    }

    public final void trackExploreActivitiesCampaignAppLaunchAction() {
        this.helper.newAnalytics().addContextData("entity.type", AnalyticsConstants.EXPLORE_ENTITY_TYPE).addContextData(AnalyticsConstants.LINK_CATEGORY_KEY, this.DAILY_ACTIVITIES_LINK_CATEGORY).trackAction(AnalyticsConstants.CAMPAIGN_APP_LAUNCH_ACTION);
    }

    public final void trackFinderTapSearchEntryAction() {
        this.helper.newAnalytics().addContextData(AnalyticsConstants.LINK_CATEGORY_KEY, "Search").trackAction(AnalyticsConstants.SEARCH_ENTRY);
    }

    private final String getDeckNumber(String venueArea) {
        if (TextUtils.isEmpty(venueArea)) {
            return "";
        }
        Intrinsics.checkNotNull(venueArea);
        String strReplace = new Regex("[^0-9,]+").replace(venueArea, "");
        if (!StringsKt.endsWith$default(strReplace, com.go.disney.disneycruise.athome.utils.AnalyticsConstants.ANALYTICS_DELIMITER, false, 2, (Object) null)) {
            return strReplace;
        }
        String strSubstring = strReplace.substring(0, strReplace.length() - 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return StringsKt.replace$default(strSubstring, com.go.disney.disneycruise.athome.utils.AnalyticsConstants.ANALYTICS_DELIMITER, ", ", false, 4, (Object) null);
    }

    private final String getLocationFromCmp(String cmp) {
        List listSplit$default = cmp != null ? StringsKt.split$default((CharSequence) cmp, new String[]{"_"}, false, 0, 6, (Object) null) : null;
        List list = listSplit$default;
        if (list != null && !list.isEmpty()) {
            String str = (String) CollectionsKt.last(listSplit$default);
            return (str.length() <= 2 || new Regex("\\d").matches(str)) ? "" : str;
        }
        return "";
    }
}
