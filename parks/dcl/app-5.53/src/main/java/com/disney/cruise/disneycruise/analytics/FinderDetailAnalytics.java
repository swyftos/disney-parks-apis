package com.disney.cruise.disneycruise.analytics;

import android.text.TextUtils;
import com.disney.cruise.disneycruise.model.FinderListItemInfo;
import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class FinderDetailAnalytics extends BaseFinderAnalytics {
    public static String BOOKABLE_SPLIT = "bookables/";
    private final DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper;

    public FinderDetailAnalytics(DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper) {
        this.dclOnBoardAnalyticsHelper = dclOnBoardAnalyticsHelper;
    }

    private void trackFinderDetailsAction(FinderListItemInfo info, String tabName, String trackAction, String itineraryDay, String mealPeriodType) {
        String titleName = BaseFinderAnalytics.getTitleName(info.getActivityName(), info.getVenueName(), info.getStartTime());
        String venueId = TextUtils.isEmpty(info.getActivityId()) ? info.getVenueId() : info.getActivityId();
        if (trackAction.equals("ViewMenu")) {
            trackAction = "View".concat(mealPeriodType).concat("Menu");
        }
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.FINDER_DETAIL_LINK_CATEGORY_CONTEXT).addContextData("itinerary.day=", itineraryDay).addContextData("entity.type", info.getTabName()).addContextData("page.detailname", titleName).addContextData("onesourceid", venueId).addContextData("location", info.getVenueArea()).addContextData("view.type", tabName).trackAction(trackAction);
    }

    public void trackFinderDetailViewMenuAction(FinderListItemInfo info, String tabName, String itineraryDay, String mealPeriodType) {
        trackFinderDetailsAction(info, tabName, "ViewMenu", itineraryDay, mealPeriodType);
    }

    public void trackFinderDetailSeeMoreDetailAction(FinderListItemInfo info, String tabName, String itineraryDay) {
        trackFinderDetailsAction(info, tabName, "SeeMoreDetails", itineraryDay, "");
    }

    public void trackFinderDetailPlanFavoriteAction(FinderListItemInfo info, boolean isFavorite, String tabName, String itineraryDay) {
        trackFinderDetailsAction(info, tabName, isFavorite ? "Favorite" : "Unfavorite", itineraryDay, "");
    }

    public void trackFinderDetailRoomServiceMenuAction(FinderListItemInfo info, String tabName, String itineraryDay) {
        trackFinderDetailsAction(info, tabName, "RoomService", itineraryDay, "");
    }

    public void trackBookableCTAActionTap(String label, String actionUrl) {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.FINDER_DETAIL_LINK_CATEGORY_CONTEXT).addContextData("entity.type", label).addContextData("page.variant", getPageVariant(actionUrl)).trackAction("FinderDetailBookables");
    }

    public void trackLearnMoreCTAActionTap() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.FINDER_DETAIL_LINK_CATEGORY_CONTEXT).trackAction("LearnMoreDining");
    }

    private String getPageVariant(String action) {
        String[] strArrSplit = action.split(BOOKABLE_SPLIT);
        if (strArrSplit.length == 2) {
            return strArrSplit[strArrSplit.length - 1];
        }
        return "";
    }
}
