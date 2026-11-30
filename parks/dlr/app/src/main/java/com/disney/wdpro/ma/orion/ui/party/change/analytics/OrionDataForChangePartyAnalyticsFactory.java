package com.disney.wdpro.ma.orion.ui.party.change.analytics;

import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.common.OrionPartyProductFlowFactory;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import java.time.LocalDate;
import java.time.LocalTime;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J:\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u000b¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/change/analytics/OrionDataForChangePartyAnalyticsFactory;", "", "<init>", "()V", "create", "Lcom/disney/wdpro/ma/orion/ui/party/change/analytics/OrionDataForChangePartyAnalytics;", "productFlow", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/common/OrionPartyProductFlowFactory$OrionPartyProductFlow;", "facilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "attractionName", "", "searchDate", "Ljava/time/LocalDate;", ServicesConstants.URL_PARAM_MENU_START_TIME, "Ljava/time/LocalTime;", "parkName", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionDataForChangePartyAnalyticsFactory {
    public static final int $stable = 0;

    @Inject
    public OrionDataForChangePartyAnalyticsFactory() {
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final OrionDataForChangePartyAnalytics create(@NotNull OrionPartyProductFlowFactory.OrionPartyProductFlow productFlow, @NotNull OrionFacilityInfo facilityInfo, @NotNull String attractionName, @Nullable LocalDate searchDate, @Nullable LocalTime startTime, @NotNull String parkName) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(productFlow, "productFlow");
        Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
        Intrinsics.checkNotNullParameter(attractionName, "attractionName");
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        if (productFlow instanceof OrionPartyProductFlowFactory.OrionPartyProductFlow.OrionFlex) {
            return new OrionDataForChangePartyAnalytics.OrionFlexDataForChangePartyAnalytics(facilityInfo, attractionName, searchDate, startTime, parkName);
        }
        if (productFlow instanceof OrionPartyProductFlowFactory.OrionPartyProductFlow.OrionGenie) {
            return new OrionDataForChangePartyAnalytics.OrionGeniePurchaseDataForChangePartyAnalytics(searchDate);
        }
        if (productFlow instanceof OrionPartyProductFlowFactory.OrionPartyProductFlow.OrionIndividual) {
            return new OrionDataForChangePartyAnalytics.OrionIndividualDataForChangePartyAnalytics(facilityInfo, searchDate, startTime, parkName);
        }
        throw new NoWhenBranchMatchedException();
    }
}
