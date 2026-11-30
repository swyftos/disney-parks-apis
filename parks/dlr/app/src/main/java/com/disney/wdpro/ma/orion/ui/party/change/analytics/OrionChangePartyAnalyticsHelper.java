package com.disney.wdpro.ma.orion.ui.party.change.analytics;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.party.change.analytics.exception.OrionChangePartyAnalyticsExceptions;
import com.disney.wdpro.ma.orion.ui.party.common.analytics.OrionPartyAlertsAnalytics;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.common.OrionPartyProductFlowFactory;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u00012\u00020\u0002J<\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\nH&JH\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\nH&J \u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u001aH&J\u0010\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u0012H&J(\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00152\u0006\u0010 \u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u001aH&¨\u0006!À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/change/analytics/OrionChangePartyAnalyticsHelper;", "Lcom/disney/wdpro/ma/orion/ui/party/change/analytics/exception/OrionChangePartyAnalyticsExceptions;", "Lcom/disney/wdpro/ma/orion/ui/party/common/analytics/OrionPartyAlertsAnalytics;", "init", "", "productFlow", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/common/OrionPartyProductFlowFactory$OrionPartyProductFlow;", "facilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "attractionName", "", "searchDate", "Ljava/time/LocalDate;", ServicesConstants.URL_PARAM_MENU_START_TIME, "Ljava/time/LocalTime;", "parkName", "trackStateChangePartyScreenLoad", "hasAccountHolder", "", "isOnboarded", "eligibilityNum", "", "ineligibilityNum", "numOfSelectedGuests", "totalPartySize", "currentDateTime", "Ljava/time/LocalDateTime;", "ineligibleReason", "trackActionSelectAll", "isSelected", "trackActionGuestSelection", "trackActionContinue", "eligiblePartySize", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionChangePartyAnalyticsHelper extends OrionChangePartyAnalyticsExceptions, OrionPartyAlertsAnalytics {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static void recordNullOrionDataForChangePartyAnalytics(@NotNull OrionChangePartyAnalyticsHelper orionChangePartyAnalyticsHelper, @NotNull o oVar, @NotNull String str) {
            Intrinsics.checkNotNullParameter(oVar, "$receiver");
            Intrinsics.checkNotNullParameter(str, "callingClass");
            OrionChangePartyAnalyticsHelper.super.recordNullOrionDataForChangePartyAnalytics(oVar, str);
        }
    }

    void init(@NotNull OrionPartyProductFlowFactory.OrionPartyProductFlow productFlow, @NotNull OrionFacilityInfo facilityInfo, @NotNull String attractionName, @Nullable LocalDate searchDate, @Nullable LocalTime startTime, @NotNull String parkName);

    void trackActionContinue(boolean hasAccountHolder, int numOfSelectedGuests, int eligiblePartySize, @NotNull LocalDateTime currentDateTime);

    void trackActionGuestSelection(boolean isSelected);

    void trackActionSelectAll(boolean isSelected, int numOfSelectedGuests, @NotNull LocalDateTime currentDateTime);

    void trackStateChangePartyScreenLoad(boolean hasAccountHolder, boolean isOnboarded, int eligibilityNum, int ineligibilityNum, int numOfSelectedGuests, int totalPartySize, @NotNull LocalDateTime currentDateTime, @NotNull String ineligibleReason);
}
