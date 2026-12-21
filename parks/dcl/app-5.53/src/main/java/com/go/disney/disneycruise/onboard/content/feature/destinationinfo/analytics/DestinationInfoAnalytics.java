package com.go.disney.disneycruise.onboard.content.feature.destinationinfo.analytics;

import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.onboard.content.feature.destinationinfo.di.DclOnBoardDestinationInfoScope;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@DclOnBoardDestinationInfoScope
public class DestinationInfoAnalytics {
    private final DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper;

    @Inject
    public DestinationInfoAnalytics(DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper) {
        this.dclOnBoardAnalyticsHelper = dclOnBoardAnalyticsHelper;
    }

    public void trackDestinationInfoState(String destination) {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData("view.type", destination).trackState(AnalyticsConstants.MY_ITINERARY_INFO_STATE, 1);
    }

    public void trackGoingAshoreAction() {
        trackAction(AnalyticsConstants.GOING_ASHORE_ACTION);
    }

    public void trackPortShoppingMapAction(String portName) {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.DESTINATION_INFO_LINK_CATEGORY_CONTEXT).addContextData("assetid", portName).trackAction("PortShoppingMap");
    }

    public void trackDisneyPortMapAction(String name) {
        trackAction(String.format(AnalyticsConstants.DISNEY_PORT_MAP_ACTION, name.replace(" ", "")));
    }

    private void trackAction(String action) {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.DESTINATION_INFO_LINK_CATEGORY_CONTEXT).trackAction(action);
    }
}
