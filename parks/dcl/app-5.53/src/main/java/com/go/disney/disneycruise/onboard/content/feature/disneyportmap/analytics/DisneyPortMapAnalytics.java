package com.go.disney.disneycruise.onboard.content.feature.disneyportmap.analytics;

import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.onboard.content.feature.disneyportmap.di.DclOnBoardDisneyPortMapScope;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@DclOnBoardDisneyPortMapScope
public class DisneyPortMapAnalytics {
    private final DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper;

    @Inject
    public DisneyPortMapAnalytics(DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper) {
        this.dclOnBoardAnalyticsHelper = dclOnBoardAnalyticsHelper;
    }

    public void trackDisneyPortMapState() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.ITINERARY_DAY, this.dclOnBoardAnalyticsHelper.getItineraryDay()).trackState(AnalyticsConstants.DISNEY_PORT_MAP_STATE);
    }

    public void trackDisneyPortMapState(String pageName) {
        if (pageName == null || pageName.isEmpty()) {
            trackDisneyPortMapState();
            return;
        }
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.ITINERARY_DAY, this.dclOnBoardAnalyticsHelper.getItineraryDay()).trackState("content/destinationinfo/" + pageName + AnalyticsConstants.DISNEY_PORT_MAP_STATE_SUFFIX);
    }

    public void trackPortShoppingMapState(String portName, boolean fromDeepLink, String cmp) {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData("entity.type", "PortShoppingMap").addContextData("assetid", portName).addContextData(AnalyticsConstants.PAGE_VARIANT, fromDeepLink ? AnalyticsConstants.QR_SCAN : AnalyticsConstants.NO_QR_SCAN).addContextData(AnalyticsConstants.CAMPAIGN_ID, cmp).trackState(AnalyticsConstants.PORT_SHOPPING_MAP_STATE);
    }
}
