package com.go.disney.disneycruise.onboard.analytics;

import com.go.disney.disneycruise.analytics.AppMetricsBuilder;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.app.state.AppVoyageState;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.data.content.model.Ship;
import com.go.disney.disneycruise.data.content.model.Voyage;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsScope;
import com.go.disney.disneycruise.onboard.util.OnBoardDateUtils;
import java.util.Map;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@DclOnBoardCommonsScope
public class OnBoardMetricsAnalyticsHelper {
    private AppMetricsHelper appMetricsHelper;

    @Inject
    public OnBoardMetricsAnalyticsHelper(AppMetricsHelper appMetricsHelper) {
        this.appMetricsHelper = appMetricsHelper;
    }

    public void setVoyageStateAttr(AppVoyageState voyageState) {
        this.appMetricsHelper.setCustomAttribute("state", voyageState.toString());
    }

    public void setVoyageShipDataAttrs(Voyage voyage, Ship ship) {
        this.appMetricsHelper.setCustomAttribute("voyageStart", voyage.getStartDate());
        this.appMetricsHelper.setCustomAttribute("voyageEnd", voyage.getEndDate());
        this.appMetricsHelper.setCustomAttribute("voyageNumber", voyage.getNumber());
        this.appMetricsHelper.setCustomAttribute("shipName", ship.getName());
        this.appMetricsHelper.setCustomAttribute("firstDay", isFisrtDayOfVoyage(voyage));
        this.appMetricsHelper.setCustomAttribute("lastDay", isLastDayOfVoyage(voyage));
    }

    public void setGuestDataAttrs(GuestData guestData) {
        this.appMetricsHelper.setCustomAttribute("stateroom", String.valueOf(guestData.getStateroom()));
        this.appMetricsHelper.setCustomAttribute(AnalyticsConstants.CASTAWAY_ID, String.valueOf(guestData.getCastawayId()));
    }

    public void setNetworkDataAttrs(String macAddress, String ssid) {
        this.appMetricsHelper.setCustomAttribute(OnBoardMetricsAnalyticsConstants.KEY_MAC_ADDRESS, macAddress);
        this.appMetricsHelper.setCustomAttribute(OnBoardMetricsAnalyticsConstants.KEY_SSID, ssid);
    }

    public void setDefaultValuesToBasicData() {
        this.appMetricsHelper.setCustomAttribute("voyageStart", "N/A");
        this.appMetricsHelper.setCustomAttribute("voyageEnd", "N/A");
        this.appMetricsHelper.setCustomAttribute("voyageNumber", "N/A");
        this.appMetricsHelper.setCustomAttribute("shipName", "N/A");
        this.appMetricsHelper.setCustomAttribute("firstDay", "N/A");
        this.appMetricsHelper.setCustomAttribute("lastDay", "N/A");
        this.appMetricsHelper.setCustomAttribute("stateroom", "N/A");
        this.appMetricsHelper.setCustomAttribute(AnalyticsConstants.CASTAWAY_ID, "N/A");
        this.appMetricsHelper.setCustomAttribute("contentETag", "N/A");
    }

    public AppMetricsBuilder newAnalytics() {
        return this.appMetricsHelper.newAnalytics();
    }

    public void recordCustomEvent(String eventType, String eventName, Map<String, Object> attrs) {
        this.appMetricsHelper.recordCustomEvent(eventType, eventName, attrs);
    }

    public void recordHandledException(Exception e) {
        this.appMetricsHelper.recordHandledException(e);
    }

    public void recordHandledException(Exception e, Map<String, Object> attrs) {
        this.appMetricsHelper.recordHandledException(e, attrs);
    }

    public String isFisrtDayOfVoyage(Voyage voyage) {
        return String.valueOf(voyage.getStartDate().equals(OnBoardDateUtils.formatCurrentLocalDate()));
    }

    public String isLastDayOfVoyage(Voyage voyage) {
        return String.valueOf(voyage.getEndDate().equals(OnBoardDateUtils.formatCurrentLocalDate()));
    }

    public void setContentETagDataAttrs(String contentETag) {
        AppMetricsHelper appMetricsHelper = this.appMetricsHelper;
        if (contentETag.isEmpty()) {
            contentETag = "N/A";
        }
        appMetricsHelper.setCustomAttribute("contentETag", contentETag);
    }
}
