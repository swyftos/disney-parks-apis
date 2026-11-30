package com.disney.wdpro.ma.orion.ui.party.confirm.v1.analytics;

import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.party.common.analytics.OrionPartyAlertsAnalytics;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.common.OrionPartyProductFlowFactory;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\bf\u0018\u00002\u00020\u0001J6\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\rH&J(\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0007H&J`\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u0007H&J\u0010\u0010 \u001a\u00020\u00032\u0006\u0010!\u001a\u00020\u001aH&J\u0010\u0010\"\u001a\u00020\u00032\u0006\u0010!\u001a\u00020\u001aH&J8\u0010#\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u00152\u0006\u0010$\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0004\u001a\u00020\u0005H&J8\u0010%\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00152\u0006\u0010&\u001a\u00020\u00072\u0006\u0010'\u001a\u00020\u00072\u0006\u0010(\u001a\u00020\u00072\u0006\u0010)\u001a\u00020\u00072\u0006\u0010*\u001a\u00020\u0007H&¨\u0006+À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/analytics/OrionPartyAnalyticsManager;", "Lcom/disney/wdpro/ma/orion/ui/party/common/analytics/OrionPartyAlertsAnalytics;", "init", "", "facilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "productCode", "", ServicesConstants.URL_PARAM_MENU_START_TIME, "Ljava/time/LocalTime;", "searchDate", "Ljava/time/LocalDate;", "productFlow", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/common/OrionPartyProductFlowFactory$OrionPartyProductFlow;", "trackStateIneligibleGuestScreenLoad", "alertTitle", "conflictMessage", "parkName", "attractionName", "trackStateChoosePartyScreenLoad", "eligibilityNum", "", "ineligibilityNum", "numOfSelectedGuests", "totalPartySize", "isOnboarded", "", "hasAccountHolder", "productPrice", "currentDateTime", "Ljava/time/LocalDateTime;", "ineligibleReason", "trackActionSelectAll", "isSelected", "trackActionAddGuest", "trackActionContinueCTA", "selectedPartySize", "trackActionGeniePlusPurchase", "partyEligibility", "searchPartySize", "location", "pageDetailName", "oneSourceId", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionPartyAnalyticsManager extends OrionPartyAlertsAnalytics {
    void init(@Nullable OrionFacilityInfo facilityInfo, @NotNull String productCode, @Nullable LocalTime startTime, @Nullable LocalDate searchDate, @NotNull OrionPartyProductFlowFactory.OrionPartyProductFlow productFlow);

    void trackActionAddGuest(boolean isSelected);

    void trackActionContinueCTA(int totalPartySize, int selectedPartySize, boolean hasAccountHolder, @NotNull String productPrice, @NotNull LocalDateTime currentDateTime, @NotNull OrionFacilityInfo facilityInfo);

    void trackActionGeniePlusPurchase(int numOfSelectedGuests, @NotNull String partyEligibility, @NotNull String searchPartySize, @NotNull String location, @NotNull String pageDetailName, @NotNull String oneSourceId);

    void trackActionSelectAll(boolean isSelected);

    void trackStateChoosePartyScreenLoad(int eligibilityNum, int ineligibilityNum, int numOfSelectedGuests, int totalPartySize, boolean isOnboarded, boolean hasAccountHolder, @NotNull String productPrice, @NotNull LocalDateTime currentDateTime, @NotNull String parkName, @NotNull OrionFacilityInfo facilityInfo, @NotNull String ineligibleReason);

    void trackStateIneligibleGuestScreenLoad(@NotNull String alertTitle, @NotNull String conflictMessage, @NotNull String parkName, @NotNull String attractionName);
}
