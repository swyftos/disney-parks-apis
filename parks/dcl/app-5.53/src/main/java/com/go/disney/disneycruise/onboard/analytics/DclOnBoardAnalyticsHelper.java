package com.go.disney.disneycruise.onboard.analytics;

import com.go.disney.disneycruise.analytics.AdobeAnalyticsHelper;
import com.go.disney.disneycruise.app.state.AppVoyageState;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.cache.VoyageShipData;
import com.google.common.collect.Maps;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class DclOnBoardAnalyticsHelper {
    private final AdobeAnalyticsHelper adobeAnalyticsHelper;
    private String appState;
    private String cruiseDay;
    private final GuestData guestData;
    private String itineraryLocation;
    private String itineraryType;
    private final VoyageShipData voyageShipData;

    public DclOnBoardAnalyticsHelper(AdobeAnalyticsHelper adobeAnalyticsHelper, VoyageShipData voyageShipData, GuestData guestData) {
        this.adobeAnalyticsHelper = adobeAnalyticsHelper;
        this.voyageShipData = voyageShipData;
        this.guestData = guestData;
    }

    public void updateItineraryData(String cruiseDay, String itineraryLocation, String itineraryType) {
        this.cruiseDay = cruiseDay;
        this.itineraryLocation = itineraryLocation;
        this.itineraryType = itineraryType;
    }

    private Map<String, String> getItineraryContextData() {
        HashMap mapNewHashMap = Maps.newHashMap();
        mapNewHashMap.put(AnalyticsConstants.CASTAWAY_ID, this.guestData.getCastawayId());
        mapNewHashMap.put(AnalyticsConstants.CRUISE_DURATION, this.voyageShipData.getVoyageDuration());
        mapNewHashMap.put(AnalyticsConstants.SHIP_NAME, this.voyageShipData.getShipName());
        mapNewHashMap.put("voyagenumber", this.voyageShipData.getVoyageNumber());
        mapNewHashMap.put(AnalyticsConstants.CRUISE_DAY, this.cruiseDay);
        mapNewHashMap.put(AnalyticsConstants.ITINERARY_LOCATION, this.itineraryLocation);
        mapNewHashMap.put(AnalyticsConstants.ITINERARY_TYPE, this.itineraryType);
        return mapNewHashMap;
    }

    public void setAppState(AppVoyageState appState) {
        this.appState = appState.toString();
    }

    public AdobeAnalyticsHelper.AnalyticsBuilder newAnalytics() {
        return this.adobeAnalyticsHelper.newAnalytics().addContextData(getItineraryContextData()).addContextData("appstate", this.appState);
    }

    public Map<String, String> getGlobalContextData() {
        Map<String, String> itineraryContextData = getItineraryContextData();
        itineraryContextData.put("appstate", this.appState);
        return itineraryContextData;
    }

    public void setCastawayId(String castawayId) {
        this.adobeAnalyticsHelper.setCastawayIdLinkageFields(castawayId);
        this.adobeAnalyticsHelper.setCastawayIdTrackingInfo(castawayId);
    }

    public String getItineraryDay() {
        return this.cruiseDay;
    }
}
