package com.go.disney.disneycruise.onboard.content.feature.deckplans.analytics;

import com.go.disney.disneycruise.athome.utils.Constants;
import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.onboard.content.feature.deckplans.di.DclOnBoardDeckPlansScope;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@DclOnBoardDeckPlansScope
public class DeckPlansAnalytics {
    private static final String DECK_NUMBER = "Deck";
    private static final String LINK_CATEGORY = "DeckPlans";
    private final DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper;

    @Inject
    public DeckPlansAnalytics(DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper) {
        this.dclOnBoardAnalyticsHelper = dclOnBoardAnalyticsHelper;
    }

    public void trackDeckPlansState(String cmp) {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.CAMPAIGN_ID, cmp).addContextData("decknumber", getDeckNumberFromCmp(cmp)).addContextData("location", getLocationFromCmp(cmp)).trackState(AnalyticsConstants.DECK_PLANS_STATE);
    }

    public void trackDeckPlansSelectionAction(int deckNumber) {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.DECK_PLANS_CONTEXT).addContextData("decknumber", String.valueOf(deckNumber)).trackAction(AnalyticsConstants.DECK_PLANS_NEW_DECK);
    }

    public void trackDeckPlansCampaignAppLaunchAction() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.DECK_PLANS_CONTEXT).addContextData(AnalyticsConstants.LINK_CATEGORY_KEY, "DeckPlans").trackAction(AnalyticsConstants.CAMPAIGN_APP_LAUNCH_ACTION);
    }

    public void trackDeckPlansChatAction() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.DECK_PLANS_CONTEXT).trackAction("Chat");
    }

    private String getDeckNumberFromCmp(String cmp) {
        if (cmp == null) {
            return "";
        }
        Matcher matcher = Pattern.compile("Deck\\d+").matcher(cmp);
        return matcher.find() ? matcher.group().replaceAll("[^\\d.]", "") : "";
    }

    private String getLocationFromCmp(String cmp) {
        if (cmp == null) {
            return "";
        }
        String[] strArrSplit = cmp.split("_");
        String str = strArrSplit[strArrSplit.length - 1];
        return (str.length() <= 2 || str.matches(Constants.REGEX_HAS_NUMBERS)) ? "" : str;
    }
}
