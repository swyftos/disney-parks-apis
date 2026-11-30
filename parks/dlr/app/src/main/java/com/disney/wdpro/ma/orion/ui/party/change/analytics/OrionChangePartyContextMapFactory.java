package com.disney.wdpro.ma.orion.ui.party.change.analytics;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrors;
import com.disney.wdpro.ma.orion.ui.party.change.analytics.exception.OrionChangePartyAnalyticsExceptions;
import com.disney.wdpro.ma.orion.ui.party.change.analytics.maps.OrionFlexChangePartyContinueContextMap;
import com.disney.wdpro.ma.orion.ui.party.change.analytics.maps.OrionFlexChangePartySelectAllContextMap;
import com.disney.wdpro.ma.orion.ui.party.change.analytics.maps.OrionFlexChangePartySelectionOrUnSelectionContextMap;
import com.disney.wdpro.ma.orion.ui.party.change.analytics.maps.OrionGenieFlexChangePartyScreenLoadContextMap;
import com.disney.wdpro.ma.orion.ui.party.change.analytics.maps.OrionGeniePurchaseChangePartyContinueContextMap;
import com.disney.wdpro.ma.orion.ui.party.change.analytics.maps.OrionGeniePurchaseChangePartyScreenLoadContextMap;
import com.disney.wdpro.ma.orion.ui.party.change.analytics.maps.OrionGeniePurchaseChangePartySelectAllContextMap;
import com.disney.wdpro.ma.orion.ui.party.change.analytics.maps.OrionGeniePurchaseChangePartySelectionOrUnSelectionContextMap;
import com.disney.wdpro.ma.orion.ui.party.change.analytics.maps.OrionIndividualChangePartyContinueContextMap;
import com.disney.wdpro.ma.orion.ui.party.change.analytics.maps.OrionIndividualChangePartyScreenLoadContextMap;
import com.disney.wdpro.ma.orion.ui.party.change.analytics.maps.OrionIndividualChangePartySelectAllContextMap;
import com.disney.wdpro.ma.orion.ui.party.change.analytics.maps.OrionIndividualChangeParySelectionOrUnSelectionContextMap;
import com.disney.wdpro.ma.orion.ui.party.common.analytics.OrionPartyAnalyticsProductStringFactory;
import com.disney.wdpro.ma.orion.ui.party.common.analytics.OrionPartyEVarBuilder;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.analytics.helpers.OrionChoosePartyAlertsAnalyticsHelper;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsEventString;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsSearchData;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsSearchDataFactory;
import com.disney.wdpro.ma.support.analytics.MACallingClass;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0007\u0018\u00002\u00020\u0001B3\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJS\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00192\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ[\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ#\u0010$\u001a\u00020#2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b$\u0010%J[\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00192\b\u0010'\u001a\u0004\u0018\u00010&2\u0006\u0010(\u001a\u00020\u00022\u0006\u0010)\u001a\u00020\u00132\u0006\u0010*\u001a\u00020\u00132\u0006\u0010+\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010,\u001a\u00020\u0002¢\u0006\u0004\b-\u0010.J+\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00192\b\u0010'\u001a\u0004\u0018\u00010&2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b/\u00100J#\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00192\b\u0010'\u001a\u0004\u0018\u00010&¢\u0006\u0004\b1\u00102J3\u00103\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00192\b\u0010'\u001a\u0004\u0018\u00010&2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b3\u00104J;\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00192\b\u0010'\u001a\u0004\u0018\u00010&2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u001d\u00105J;\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00192\b\u0010'\u001a\u0004\u0018\u00010&2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u001a\u00105R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00106R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00107R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00108R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00109R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010:¨\u0006;"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/change/analytics/OrionChangePartyContextMapFactory;", "Lcom/disney/wdpro/ma/orion/ui/party/change/analytics/exception/OrionChangePartyAnalyticsExceptions;", "", "callingClass", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchDataFactory;", "analyticsSearchDataFactory", "Lcom/disney/wdpro/ma/orion/ui/party/common/analytics/OrionPartyAnalyticsProductStringFactory;", "productStringFactory", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/analytics/helpers/OrionChoosePartyAlertsAnalyticsHelper;", "alertsAnalyticsHelper", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchDataFactory;Lcom/disney/wdpro/ma/orion/ui/party/common/analytics/OrionPartyAnalyticsProductStringFactory;Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/analytics/helpers/OrionChoosePartyAlertsAnalyticsHelper;Lcom/disney/wdpro/analytics/o;)V", "linkCategory", "oneSourceId", "productCategory", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;", "error", "", "numOfSelectedGuests", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsEventString;", "eventString", "Lcom/disney/wdpro/ma/orion/ui/party/common/analytics/OrionPartyEVarBuilder$OrionFlowEVar36Data;", "eVar36Data", "", "createUserAlertContextMap", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;ILcom/disney/wdpro/ma/support/analytics/MAAnalyticsEventString;Lcom/disney/wdpro/ma/orion/ui/party/common/analytics/OrionPartyEVarBuilder$OrionFlowEVar36Data;)Ljava/util/Map;", "flowName", "createMaxPartySizeExceededContextMap", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;ILcom/disney/wdpro/ma/support/analytics/MAAnalyticsEventString;Lcom/disney/wdpro/ma/orion/ui/party/common/analytics/OrionPartyEVarBuilder$OrionFlowEVar36Data;)Ljava/util/Map;", "Ljava/time/LocalTime;", ServicesConstants.URL_PARAM_MENU_START_TIME, "Ljava/time/LocalDate;", "searchDate", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchData;", "createAnalyticsSearchData", "(Ljava/time/LocalTime;Ljava/time/LocalDate;)Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchData;", "Lcom/disney/wdpro/ma/orion/ui/party/change/analytics/OrionDataForChangePartyAnalytics;", "dataForAnalytics", "onBoardedStatus", "eligibilityNum", "ineligibilityNum", "totalPartySize", "ineligibleReason", "createScreenLoadContextMap", "(Lcom/disney/wdpro/ma/orion/ui/party/change/analytics/OrionDataForChangePartyAnalytics;Ljava/lang/String;IIIILcom/disney/wdpro/ma/support/analytics/MAAnalyticsEventString;Ljava/lang/String;)Ljava/util/Map;", "createSelectAllContextMap", "(Lcom/disney/wdpro/ma/orion/ui/party/change/analytics/OrionDataForChangePartyAnalytics;I)Ljava/util/Map;", "createGuestSelectionContextMap", "(Lcom/disney/wdpro/ma/orion/ui/party/change/analytics/OrionDataForChangePartyAnalytics;)Ljava/util/Map;", "createContinueContextMap", "(Lcom/disney/wdpro/ma/orion/ui/party/change/analytics/OrionDataForChangePartyAnalytics;ILcom/disney/wdpro/ma/support/analytics/MAAnalyticsEventString;)Ljava/util/Map;", "(Lcom/disney/wdpro/ma/orion/ui/party/change/analytics/OrionDataForChangePartyAnalytics;Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;ILcom/disney/wdpro/ma/support/analytics/MAAnalyticsEventString;)Ljava/util/Map;", "Ljava/lang/String;", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchDataFactory;", "Lcom/disney/wdpro/ma/orion/ui/party/common/analytics/OrionPartyAnalyticsProductStringFactory;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/analytics/helpers/OrionChoosePartyAlertsAnalyticsHelper;", "Lcom/disney/wdpro/analytics/o;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionChangePartyContextMapFactory implements OrionChangePartyAnalyticsExceptions {
    public static final int $stable = 8;

    @NotNull
    private final OrionChoosePartyAlertsAnalyticsHelper alertsAnalyticsHelper;

    @NotNull
    private final MAAnalyticsSearchDataFactory analyticsSearchDataFactory;

    @NotNull
    private final String callingClass;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final OrionPartyAnalyticsProductStringFactory productStringFactory;

    @Inject
    public OrionChangePartyContextMapFactory(@MACallingClass @NotNull String str, @NotNull MAAnalyticsSearchDataFactory mAAnalyticsSearchDataFactory, @NotNull OrionPartyAnalyticsProductStringFactory orionPartyAnalyticsProductStringFactory, @NotNull OrionChoosePartyAlertsAnalyticsHelper orionChoosePartyAlertsAnalyticsHelper, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(str, "callingClass");
        Intrinsics.checkNotNullParameter(mAAnalyticsSearchDataFactory, "analyticsSearchDataFactory");
        Intrinsics.checkNotNullParameter(orionPartyAnalyticsProductStringFactory, "productStringFactory");
        Intrinsics.checkNotNullParameter(orionChoosePartyAlertsAnalyticsHelper, "alertsAnalyticsHelper");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.callingClass = str;
        this.analyticsSearchDataFactory = mAAnalyticsSearchDataFactory;
        this.productStringFactory = orionPartyAnalyticsProductStringFactory;
        this.alertsAnalyticsHelper = orionChoosePartyAlertsAnalyticsHelper;
        this.crashHelper = oVar;
    }

    private final MAAnalyticsSearchData createAnalyticsSearchData(LocalTime startTime, LocalDate searchDate) {
        return this.analyticsSearchDataFactory.create(startTime, (LocalTime) null, searchDate);
    }

    @NotNull
    public final Map<String, String> createContinueContextMap(@Nullable OrionDataForChangePartyAnalytics dataForAnalytics, int numOfSelectedGuests, @NotNull MAAnalyticsEventString eventString) {
        Intrinsics.checkNotNullParameter(eventString, "eventString");
        if (dataForAnalytics instanceof OrionDataForChangePartyAnalytics.OrionFlexDataForChangePartyAnalytics) {
            OrionDataForChangePartyAnalytics.OrionFlexDataForChangePartyAnalytics orionFlexDataForChangePartyAnalytics = (OrionDataForChangePartyAnalytics.OrionFlexDataForChangePartyAnalytics) dataForAnalytics;
            return new OrionFlexChangePartyContinueContextMap(String.valueOf(numOfSelectedGuests), createAnalyticsSearchData(orionFlexDataForChangePartyAnalytics.getStartTime(), orionFlexDataForChangePartyAnalytics.getSearchDate()), orionFlexDataForChangePartyAnalytics.getParkName(), this.productStringFactory.create(numOfSelectedGuests, orionFlexDataForChangePartyAnalytics.getFacilityInfo().getId(), eventString, orionFlexDataForChangePartyAnalytics.getProductCategory(), new OrionPartyEVarBuilder.OrionFlowEVar36Data.FlexEVar36Data(orionFlexDataForChangePartyAnalytics.getFacilityInfo())), eventString.toString()).build();
        }
        if (dataForAnalytics instanceof OrionDataForChangePartyAnalytics.OrionGeniePurchaseDataForChangePartyAnalytics) {
            OrionDataForChangePartyAnalytics.OrionGeniePurchaseDataForChangePartyAnalytics orionGeniePurchaseDataForChangePartyAnalytics = (OrionDataForChangePartyAnalytics.OrionGeniePurchaseDataForChangePartyAnalytics) dataForAnalytics;
            return new OrionGeniePurchaseChangePartyContinueContextMap(String.valueOf(numOfSelectedGuests), createAnalyticsSearchData(null, orionGeniePurchaseDataForChangePartyAnalytics.getSearchDate()), this.productStringFactory.create(numOfSelectedGuests, OrionCommonAnalyticsConstants.VALUE_ENTITLEMENT_PURCHASE_PRODUCT_CODE, eventString, orionGeniePurchaseDataForChangePartyAnalytics.getProductCategory(), OrionPartyEVarBuilder.OrionFlowEVar36Data.GeniePurchaseEVar36Data.INSTANCE), eventString.toString()).build();
        }
        if (dataForAnalytics instanceof OrionDataForChangePartyAnalytics.OrionIndividualDataForChangePartyAnalytics) {
            OrionDataForChangePartyAnalytics.OrionIndividualDataForChangePartyAnalytics orionIndividualDataForChangePartyAnalytics = (OrionDataForChangePartyAnalytics.OrionIndividualDataForChangePartyAnalytics) dataForAnalytics;
            return new OrionIndividualChangePartyContinueContextMap(String.valueOf(numOfSelectedGuests), createAnalyticsSearchData(orionIndividualDataForChangePartyAnalytics.getStartTime(), orionIndividualDataForChangePartyAnalytics.getSearchDate()), orionIndividualDataForChangePartyAnalytics.getFacilityInfo().getId(), this.productStringFactory.create(numOfSelectedGuests, orionIndividualDataForChangePartyAnalytics.getFacilityInfo().getId(), eventString, orionIndividualDataForChangePartyAnalytics.getProductCategory(), new OrionPartyEVarBuilder.OrionFlowEVar36Data.IndividualEVar36Data(orionIndividualDataForChangePartyAnalytics.getFacilityInfo())), eventString.toString()).build();
        }
        if (dataForAnalytics != null) {
            throw new NoWhenBranchMatchedException();
        }
        recordNullOrionDataForChangePartyAnalytics(this.crashHelper, this.callingClass);
        return new LinkedHashMap();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final Map<String, String> createGuestSelectionContextMap(@Nullable OrionDataForChangePartyAnalytics dataForAnalytics) throws NoWhenBranchMatchedException {
        if (dataForAnalytics instanceof OrionDataForChangePartyAnalytics.OrionFlexDataForChangePartyAnalytics) {
            return OrionFlexChangePartySelectionOrUnSelectionContextMap.INSTANCE.build();
        }
        if (dataForAnalytics instanceof OrionDataForChangePartyAnalytics.OrionGeniePurchaseDataForChangePartyAnalytics) {
            return OrionGeniePurchaseChangePartySelectionOrUnSelectionContextMap.INSTANCE.build();
        }
        if (dataForAnalytics instanceof OrionDataForChangePartyAnalytics.OrionIndividualDataForChangePartyAnalytics) {
            return OrionIndividualChangeParySelectionOrUnSelectionContextMap.INSTANCE.build();
        }
        if (dataForAnalytics != null) {
            throw new NoWhenBranchMatchedException();
        }
        recordNullOrionDataForChangePartyAnalytics(this.crashHelper, this.callingClass);
        return new LinkedHashMap();
    }

    @NotNull
    public final Map<String, String> createMaxPartySizeExceededContextMap(@Nullable OrionDataForChangePartyAnalytics dataForAnalytics, @NotNull OrionErrors error, int numOfSelectedGuests, @NotNull MAAnalyticsEventString eventString) {
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(eventString, "eventString");
        if (dataForAnalytics instanceof OrionDataForChangePartyAnalytics.OrionFlexDataForChangePartyAnalytics) {
            OrionDataForChangePartyAnalytics.OrionFlexDataForChangePartyAnalytics orionFlexDataForChangePartyAnalytics = (OrionDataForChangePartyAnalytics.OrionFlexDataForChangePartyAnalytics) dataForAnalytics;
            return createMaxPartySizeExceededContextMap("Genie_Plus_Reservation", "GeniePlusReserve", orionFlexDataForChangePartyAnalytics.getFacilityInfo().getId(), orionFlexDataForChangePartyAnalytics.getProductCategory(), error, numOfSelectedGuests, eventString, new OrionPartyEVarBuilder.OrionFlowEVar36Data.FlexEVar36Data(orionFlexDataForChangePartyAnalytics.getFacilityInfo()));
        }
        if (dataForAnalytics instanceof OrionDataForChangePartyAnalytics.OrionGeniePurchaseDataForChangePartyAnalytics) {
            return createMaxPartySizeExceededContextMap("Genie_Plus_Purchase", "GeniePlusPurchase", OrionCommonAnalyticsConstants.VALUE_ENTITLEMENT_PURCHASE_PRODUCT_CODE, ((OrionDataForChangePartyAnalytics.OrionGeniePurchaseDataForChangePartyAnalytics) dataForAnalytics).getProductCategory(), error, numOfSelectedGuests, eventString, OrionPartyEVarBuilder.OrionFlowEVar36Data.GeniePurchaseEVar36Data.INSTANCE);
        }
        if (dataForAnalytics instanceof OrionDataForChangePartyAnalytics.OrionIndividualDataForChangePartyAnalytics) {
            OrionDataForChangePartyAnalytics.OrionIndividualDataForChangePartyAnalytics orionIndividualDataForChangePartyAnalytics = (OrionDataForChangePartyAnalytics.OrionIndividualDataForChangePartyAnalytics) dataForAnalytics;
            return createMaxPartySizeExceededContextMap("Genie_Expedited_Access", OrionCommonAnalyticsConstants.VALUE_ORION_LINK_CATEGORY, orionIndividualDataForChangePartyAnalytics.getFacilityInfo().getId(), orionIndividualDataForChangePartyAnalytics.getProductCategory(), error, numOfSelectedGuests, eventString, new OrionPartyEVarBuilder.OrionFlowEVar36Data.IndividualEVar36Data(orionIndividualDataForChangePartyAnalytics.getFacilityInfo()));
        }
        if (dataForAnalytics != null) {
            throw new NoWhenBranchMatchedException();
        }
        recordNullOrionDataForChangePartyAnalytics(this.crashHelper, this.callingClass);
        return new LinkedHashMap();
    }

    @NotNull
    public final Map<String, String> createScreenLoadContextMap(@Nullable OrionDataForChangePartyAnalytics dataForAnalytics, @NotNull String onBoardedStatus, int eligibilityNum, int ineligibilityNum, int totalPartySize, int numOfSelectedGuests, @NotNull MAAnalyticsEventString eventString, @NotNull String ineligibleReason) {
        Intrinsics.checkNotNullParameter(onBoardedStatus, "onBoardedStatus");
        Intrinsics.checkNotNullParameter(eventString, "eventString");
        Intrinsics.checkNotNullParameter(ineligibleReason, "ineligibleReason");
        if (dataForAnalytics instanceof OrionDataForChangePartyAnalytics.OrionFlexDataForChangePartyAnalytics) {
            OrionDataForChangePartyAnalytics.OrionFlexDataForChangePartyAnalytics orionFlexDataForChangePartyAnalytics = (OrionDataForChangePartyAnalytics.OrionFlexDataForChangePartyAnalytics) dataForAnalytics;
            return new OrionGenieFlexChangePartyScreenLoadContextMap(onBoardedStatus, String.valueOf(totalPartySize), String.valueOf(numOfSelectedGuests), orionFlexDataForChangePartyAnalytics.getAttractionName(), orionFlexDataForChangePartyAnalytics.getFacilityInfo().getId(), eligibilityNum, ineligibilityNum, createAnalyticsSearchData(orionFlexDataForChangePartyAnalytics.getStartTime(), orionFlexDataForChangePartyAnalytics.getSearchDate()), orionFlexDataForChangePartyAnalytics.getParkName(), this.productStringFactory.create(numOfSelectedGuests, orionFlexDataForChangePartyAnalytics.getFacilityInfo().getId(), eventString, orionFlexDataForChangePartyAnalytics.getProductCategory(), new OrionPartyEVarBuilder.OrionFlowEVar36Data.FlexEVar36Data(orionFlexDataForChangePartyAnalytics.getFacilityInfo())), eventString.toString()).build();
        }
        if (dataForAnalytics instanceof OrionDataForChangePartyAnalytics.OrionGeniePurchaseDataForChangePartyAnalytics) {
            OrionDataForChangePartyAnalytics.OrionGeniePurchaseDataForChangePartyAnalytics orionGeniePurchaseDataForChangePartyAnalytics = (OrionDataForChangePartyAnalytics.OrionGeniePurchaseDataForChangePartyAnalytics) dataForAnalytics;
            return new OrionGeniePurchaseChangePartyScreenLoadContextMap(onBoardedStatus, eligibilityNum, ineligibilityNum, String.valueOf(numOfSelectedGuests), createAnalyticsSearchData(null, orionGeniePurchaseDataForChangePartyAnalytics.getSearchDate()), this.productStringFactory.create(numOfSelectedGuests, OrionCommonAnalyticsConstants.VALUE_ENTITLEMENT_PURCHASE_PRODUCT_CODE, eventString, orionGeniePurchaseDataForChangePartyAnalytics.getProductCategory(), OrionPartyEVarBuilder.OrionFlowEVar36Data.GeniePurchaseEVar36Data.INSTANCE), eventString.toString(), ineligibleReason).build();
        }
        if (dataForAnalytics instanceof OrionDataForChangePartyAnalytics.OrionIndividualDataForChangePartyAnalytics) {
            OrionDataForChangePartyAnalytics.OrionIndividualDataForChangePartyAnalytics orionIndividualDataForChangePartyAnalytics = (OrionDataForChangePartyAnalytics.OrionIndividualDataForChangePartyAnalytics) dataForAnalytics;
            return new OrionIndividualChangePartyScreenLoadContextMap(String.valueOf(totalPartySize), onBoardedStatus, orionIndividualDataForChangePartyAnalytics.getFacilityInfo().getId(), eligibilityNum, ineligibilityNum, ineligibleReason, createAnalyticsSearchData(orionIndividualDataForChangePartyAnalytics.getStartTime(), orionIndividualDataForChangePartyAnalytics.getSearchDate()), orionIndividualDataForChangePartyAnalytics.getParkName(), this.productStringFactory.create(numOfSelectedGuests, orionIndividualDataForChangePartyAnalytics.getFacilityInfo().getId(), eventString, orionIndividualDataForChangePartyAnalytics.getProductCategory(), new OrionPartyEVarBuilder.OrionFlowEVar36Data.IndividualEVar36Data(orionIndividualDataForChangePartyAnalytics.getFacilityInfo())), eventString.toString()).build();
        }
        if (dataForAnalytics != null) {
            throw new NoWhenBranchMatchedException();
        }
        recordNullOrionDataForChangePartyAnalytics(this.crashHelper, this.callingClass);
        return new LinkedHashMap();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final Map<String, String> createSelectAllContextMap(@Nullable OrionDataForChangePartyAnalytics dataForAnalytics, int numOfSelectedGuests) throws NoWhenBranchMatchedException {
        if (dataForAnalytics instanceof OrionDataForChangePartyAnalytics.OrionFlexDataForChangePartyAnalytics) {
            return OrionFlexChangePartySelectAllContextMap.INSTANCE.build();
        }
        if (dataForAnalytics instanceof OrionDataForChangePartyAnalytics.OrionGeniePurchaseDataForChangePartyAnalytics) {
            return new OrionGeniePurchaseChangePartySelectAllContextMap(String.valueOf(numOfSelectedGuests), createAnalyticsSearchData(null, ((OrionDataForChangePartyAnalytics.OrionGeniePurchaseDataForChangePartyAnalytics) dataForAnalytics).getSearchDate())).build();
        }
        if (dataForAnalytics instanceof OrionDataForChangePartyAnalytics.OrionIndividualDataForChangePartyAnalytics) {
            return OrionIndividualChangePartySelectAllContextMap.INSTANCE.build();
        }
        if (dataForAnalytics != null) {
            throw new NoWhenBranchMatchedException();
        }
        recordNullOrionDataForChangePartyAnalytics(this.crashHelper, this.callingClass);
        return new LinkedHashMap();
    }

    @NotNull
    public final Map<String, String> createUserAlertContextMap(@Nullable OrionDataForChangePartyAnalytics dataForAnalytics, @NotNull OrionErrors error, int numOfSelectedGuests, @NotNull MAAnalyticsEventString eventString) {
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(eventString, "eventString");
        if (dataForAnalytics instanceof OrionDataForChangePartyAnalytics.OrionFlexDataForChangePartyAnalytics) {
            OrionDataForChangePartyAnalytics.OrionFlexDataForChangePartyAnalytics orionFlexDataForChangePartyAnalytics = (OrionDataForChangePartyAnalytics.OrionFlexDataForChangePartyAnalytics) dataForAnalytics;
            return createUserAlertContextMap("GeniePlusReserve", orionFlexDataForChangePartyAnalytics.getFacilityInfo().getId(), orionFlexDataForChangePartyAnalytics.getProductCategory(), error, numOfSelectedGuests, eventString, new OrionPartyEVarBuilder.OrionFlowEVar36Data.FlexEVar36Data(orionFlexDataForChangePartyAnalytics.getFacilityInfo()));
        }
        if (dataForAnalytics instanceof OrionDataForChangePartyAnalytics.OrionGeniePurchaseDataForChangePartyAnalytics) {
            return createUserAlertContextMap("GeniePlusPurchase", OrionCommonAnalyticsConstants.VALUE_ENTITLEMENT_PURCHASE_PRODUCT_CODE, ((OrionDataForChangePartyAnalytics.OrionGeniePurchaseDataForChangePartyAnalytics) dataForAnalytics).getProductCategory(), error, numOfSelectedGuests, eventString, OrionPartyEVarBuilder.OrionFlowEVar36Data.GeniePurchaseEVar36Data.INSTANCE);
        }
        if (dataForAnalytics instanceof OrionDataForChangePartyAnalytics.OrionIndividualDataForChangePartyAnalytics) {
            OrionDataForChangePartyAnalytics.OrionIndividualDataForChangePartyAnalytics orionIndividualDataForChangePartyAnalytics = (OrionDataForChangePartyAnalytics.OrionIndividualDataForChangePartyAnalytics) dataForAnalytics;
            return createUserAlertContextMap(OrionCommonAnalyticsConstants.VALUE_ORION_LINK_CATEGORY, orionIndividualDataForChangePartyAnalytics.getFacilityInfo().getId(), orionIndividualDataForChangePartyAnalytics.getProductCategory(), error, numOfSelectedGuests, eventString, new OrionPartyEVarBuilder.OrionFlowEVar36Data.IndividualEVar36Data(orionIndividualDataForChangePartyAnalytics.getFacilityInfo()));
        }
        if (dataForAnalytics != null) {
            throw new NoWhenBranchMatchedException();
        }
        recordNullOrionDataForChangePartyAnalytics(this.crashHelper, this.callingClass);
        return new LinkedHashMap();
    }

    @Override // com.disney.wdpro.ma.orion.ui.party.change.analytics.exception.OrionChangePartyAnalyticsExceptions
    public /* bridge */ void recordNullOrionDataForChangePartyAnalytics(@NotNull o oVar, @NotNull String str) {
        super.recordNullOrionDataForChangePartyAnalytics(oVar, str);
    }

    private final Map<String, String> createMaxPartySizeExceededContextMap(String flowName, String linkCategory, String oneSourceId, String productCategory, OrionErrors error, int numOfSelectedGuests, MAAnalyticsEventString eventString, OrionPartyEVarBuilder.OrionFlowEVar36Data eVar36Data) {
        OrionChoosePartyAlertsAnalyticsHelper orionChoosePartyAlertsAnalyticsHelper = this.alertsAnalyticsHelper;
        OrionCommonAnalyticsConstants orionCommonAnalyticsConstants = OrionCommonAnalyticsConstants.INSTANCE;
        return orionChoosePartyAlertsAnalyticsHelper.getOrionMaxPartySizeExceededContextMap(linkCategory, error, orionCommonAnalyticsConstants.getMaxPartySizeAlertTitle(numOfSelectedGuests), orionCommonAnalyticsConstants.getMaxPartySizeAlertMessage(numOfSelectedGuests), this.productStringFactory.create(numOfSelectedGuests, oneSourceId, eventString, productCategory, eVar36Data), oneSourceId, flowName);
    }

    private final Map<String, String> createUserAlertContextMap(String linkCategory, String oneSourceId, String productCategory, OrionErrors error, int numOfSelectedGuests, MAAnalyticsEventString eventString, OrionPartyEVarBuilder.OrionFlowEVar36Data eVar36Data) {
        return this.alertsAnalyticsHelper.getOrionUserAlertContextMap(linkCategory, error, this.productStringFactory.create(numOfSelectedGuests, oneSourceId, eventString, productCategory, eVar36Data), oneSourceId);
    }
}
