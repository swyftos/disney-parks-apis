package com.disney.wdpro.ma.orion.ui.party.confirm.v1.analytics;

import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrors;
import com.disney.wdpro.ma.orion.ui.party.common.analytics.OrionPartyAnalyticsProductStringFactory;
import com.disney.wdpro.ma.orion.ui.party.common.analytics.OrionPartyEVarBuilder;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.analytics.OrionPartySelectionAnalyticsManagerImpl;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.analytics.constants.OrionChoosePartyAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.analytics.helpers.OrionChoosePartyAlertsAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.analytics.helpers.OrionChoosePartyEligibilityAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.analytics.helpers.OrionChoosePartyGeneralAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.common.OrionPartyProductFlowFactory;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsEventString;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsSearchData;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsSearchDataFactory;
import com.disney.wdpro.ma.support.analytics.MACallingClass;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0007\u0018\u0000 @2\u00020\u0001:\u0001@B;\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ6\u0010\u0019\u001a\u00020\u001a2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J \u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001fH\u0016J\u0018\u0010!\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0016J(\u0010\"\u001a\u00020\u001a2\u0006\u0010#\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\u00032\u0006\u0010%\u001a\u00020\u00032\u0006\u0010&\u001a\u00020\u0003H\u0016J`\u0010'\u001a\u00020\u001a2\u0006\u0010(\u001a\u00020\u001f2\u0006\u0010)\u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010*\u001a\u00020\u001f2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020\u00032\u0006\u0010/\u001a\u0002002\u0006\u0010%\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u00101\u001a\u00020\u0003H\u0016J\u0010\u00102\u001a\u00020\u001a2\u0006\u00103\u001a\u00020,H\u0016J\u0010\u00104\u001a\u00020\u001a2\u0006\u00103\u001a\u00020,H\u0016J8\u00105\u001a\u00020\u001a2\u0006\u0010*\u001a\u00020\u001f2\u0006\u00106\u001a\u00020\u001f2\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020\u00032\u0006\u0010/\u001a\u0002002\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J8\u00107\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u00108\u001a\u00020\u00032\u0006\u00109\u001a\u00020\u00032\u0006\u0010:\u001a\u00020\u00032\u0006\u0010;\u001a\u00020\u00032\u0006\u0010<\u001a\u00020\u0003H\u0016J\u0010\u0010=\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0010\u0010>\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0010\u0010?\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0011H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006A"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/analytics/OrionPartySelectionAnalyticsManagerImpl;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/analytics/OrionPartyAnalyticsManager;", "callingClassName", "", "alertsAnalyticsHelper", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/analytics/helpers/OrionChoosePartyAlertsAnalyticsHelper;", "generalAnalyticsHelper", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/analytics/helpers/OrionChoosePartyGeneralAnalyticsHelper;", "eligibilityAnalyticsHelper", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/analytics/helpers/OrionChoosePartyEligibilityAnalyticsHelper;", "analyticsSearchDataFactory", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchDataFactory;", "productStringFactory", "Lcom/disney/wdpro/ma/orion/ui/party/common/analytics/OrionPartyAnalyticsProductStringFactory;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/analytics/helpers/OrionChoosePartyAlertsAnalyticsHelper;Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/analytics/helpers/OrionChoosePartyGeneralAnalyticsHelper;Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/analytics/helpers/OrionChoosePartyEligibilityAnalyticsHelper;Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchDataFactory;Lcom/disney/wdpro/ma/orion/ui/party/common/analytics/OrionPartyAnalyticsProductStringFactory;)V", "productFlow", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/common/OrionPartyProductFlowFactory$OrionPartyProductFlow;", "facilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "productCode", ServicesConstants.URL_PARAM_MENU_START_TIME, "Ljava/time/LocalTime;", "searchDate", "Ljava/time/LocalDate;", "init", "", "trackActionMaxPartySizeExceeded", "error", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;", "numOfSelectedGuests", "", "limit", "trackActionUserAlert", "trackStateIneligibleGuestScreenLoad", "alertTitle", "conflictMessage", "parkName", "attractionName", "trackStateChoosePartyScreenLoad", "eligibilityNum", "ineligibilityNum", "totalPartySize", "isOnboarded", "", "hasAccountHolder", "productPrice", "currentDateTime", "Ljava/time/LocalDateTime;", "ineligibleReason", "trackActionSelectAll", "isSelected", "trackActionAddGuest", "trackActionContinueCTA", "selectedPartySize", "trackActionGeniePlusPurchase", "partyEligibility", "searchPartySize", "location", "pageDetailName", "oneSourceId", "getLinkCategory", "getProductCategory", "getFlowName", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionPartySelectionAnalyticsManagerImpl implements OrionPartyAnalyticsManager {

    @NotNull
    private static final String NOT_SET = "";

    @NotNull
    private final OrionChoosePartyAlertsAnalyticsHelper alertsAnalyticsHelper;

    @NotNull
    private final MAAnalyticsSearchDataFactory analyticsSearchDataFactory;

    @NotNull
    private final String callingClassName;

    @NotNull
    private final OrionChoosePartyEligibilityAnalyticsHelper eligibilityAnalyticsHelper;

    @NotNull
    private OrionFacilityInfo facilityInfo;

    @NotNull
    private final OrionChoosePartyGeneralAnalyticsHelper generalAnalyticsHelper;

    @NotNull
    private String productCode;
    private OrionPartyProductFlowFactory.OrionPartyProductFlow productFlow;

    @NotNull
    private final OrionPartyAnalyticsProductStringFactory productStringFactory;

    @Nullable
    private LocalDate searchDate;

    @Nullable
    private LocalTime startTime;
    public static final int $stable = 8;

    @Inject
    public OrionPartySelectionAnalyticsManagerImpl(@MACallingClass @NotNull String str, @NotNull OrionChoosePartyAlertsAnalyticsHelper orionChoosePartyAlertsAnalyticsHelper, @NotNull OrionChoosePartyGeneralAnalyticsHelper orionChoosePartyGeneralAnalyticsHelper, @NotNull OrionChoosePartyEligibilityAnalyticsHelper orionChoosePartyEligibilityAnalyticsHelper, @NotNull MAAnalyticsSearchDataFactory mAAnalyticsSearchDataFactory, @NotNull OrionPartyAnalyticsProductStringFactory orionPartyAnalyticsProductStringFactory) {
        Intrinsics.checkNotNullParameter(str, "callingClassName");
        Intrinsics.checkNotNullParameter(orionChoosePartyAlertsAnalyticsHelper, "alertsAnalyticsHelper");
        Intrinsics.checkNotNullParameter(orionChoosePartyGeneralAnalyticsHelper, "generalAnalyticsHelper");
        Intrinsics.checkNotNullParameter(orionChoosePartyEligibilityAnalyticsHelper, "eligibilityAnalyticsHelper");
        Intrinsics.checkNotNullParameter(mAAnalyticsSearchDataFactory, "analyticsSearchDataFactory");
        Intrinsics.checkNotNullParameter(orionPartyAnalyticsProductStringFactory, "productStringFactory");
        this.callingClassName = str;
        this.alertsAnalyticsHelper = orionChoosePartyAlertsAnalyticsHelper;
        this.generalAnalyticsHelper = orionChoosePartyGeneralAnalyticsHelper;
        this.eligibilityAnalyticsHelper = orionChoosePartyEligibilityAnalyticsHelper;
        this.analyticsSearchDataFactory = mAAnalyticsSearchDataFactory;
        this.productStringFactory = orionPartyAnalyticsProductStringFactory;
        this.facilityInfo = new OrionFacilityInfo("", "", null, 4, null);
        this.productCode = "";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final String getFlowName(OrionPartyProductFlowFactory.OrionPartyProductFlow productFlow) throws NoWhenBranchMatchedException {
        if (productFlow instanceof OrionPartyProductFlowFactory.OrionPartyProductFlow.OrionFlex) {
            return "Genie_Plus_Reservation";
        }
        if (productFlow instanceof OrionPartyProductFlowFactory.OrionPartyProductFlow.OrionGenie) {
            return "Genie_Plus_Purchase";
        }
        if (productFlow instanceof OrionPartyProductFlowFactory.OrionPartyProductFlow.OrionIndividual) {
            return "Genie_Expedited_Access";
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final String getLinkCategory(OrionPartyProductFlowFactory.OrionPartyProductFlow productFlow) throws NoWhenBranchMatchedException {
        if (productFlow instanceof OrionPartyProductFlowFactory.OrionPartyProductFlow.OrionIndividual) {
            return OrionCommonAnalyticsConstants.VALUE_ORION_LINK_CATEGORY;
        }
        if (productFlow instanceof OrionPartyProductFlowFactory.OrionPartyProductFlow.OrionFlex) {
            return "GeniePlusReserve";
        }
        if (productFlow instanceof OrionPartyProductFlowFactory.OrionPartyProductFlow.OrionGenie) {
            return "GeniePlusPurchase";
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final String getProductCategory(OrionPartyProductFlowFactory.OrionPartyProductFlow productFlow) throws NoWhenBranchMatchedException {
        if (productFlow instanceof OrionPartyProductFlowFactory.OrionPartyProductFlow.OrionIndividual) {
            return "EA";
        }
        if ((productFlow instanceof OrionPartyProductFlowFactory.OrionPartyProductFlow.OrionFlex) || (productFlow instanceof OrionPartyProductFlowFactory.OrionPartyProductFlow.OrionGenie)) {
            return "gplus";
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit trackActionContinueCTA$lambda$0(boolean z, MAAnalyticsEventString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$create");
        if (z) {
            builder.addEvent(OrionCommonAnalyticsConstants.EVENT_140_ACCOUNT_HOLDER_INCLUDED, "1");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit trackStateChoosePartyScreenLoad$lambda$0(boolean z, MAAnalyticsEventString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$create");
        if (z) {
            builder.addEvent(OrionCommonAnalyticsConstants.EVENT_140_ACCOUNT_HOLDER_INCLUDED, "1");
        }
        return Unit.INSTANCE;
    }

    @Override // com.disney.wdpro.ma.orion.ui.party.confirm.v1.analytics.OrionPartyAnalyticsManager
    public void init(@Nullable OrionFacilityInfo facilityInfo, @NotNull String productCode, @Nullable LocalTime startTime, @Nullable LocalDate searchDate, @NotNull OrionPartyProductFlowFactory.OrionPartyProductFlow productFlow) {
        Intrinsics.checkNotNullParameter(productCode, "productCode");
        Intrinsics.checkNotNullParameter(productFlow, "productFlow");
        if (facilityInfo != null) {
            this.facilityInfo = facilityInfo;
        }
        this.productCode = productCode;
        this.startTime = startTime;
        this.searchDate = searchDate;
        this.productFlow = productFlow;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.ma.orion.ui.party.confirm.v1.analytics.OrionPartyAnalyticsManager
    public void trackActionAddGuest(boolean isSelected) throws NoWhenBranchMatchedException {
        OrionChoosePartyGeneralAnalyticsHelper orionChoosePartyGeneralAnalyticsHelper = this.generalAnalyticsHelper;
        OrionPartyProductFlowFactory.OrionPartyProductFlow orionPartyProductFlow = this.productFlow;
        OrionPartyProductFlowFactory.OrionPartyProductFlow orionPartyProductFlow2 = null;
        if (orionPartyProductFlow == null) {
            Intrinsics.throwUninitializedPropertyAccessException("productFlow");
            orionPartyProductFlow = null;
        }
        String linkCategory = getLinkCategory(orionPartyProductFlow);
        OrionPartyProductFlowFactory.OrionPartyProductFlow orionPartyProductFlow3 = this.productFlow;
        if (orionPartyProductFlow3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("productFlow");
        } else {
            orionPartyProductFlow2 = orionPartyProductFlow3;
        }
        this.generalAnalyticsHelper.trackActionAddGuest(isSelected, orionChoosePartyGeneralAnalyticsHelper.getActionAddGuestContextMap(linkCategory, getFlowName(orionPartyProductFlow2)));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.ma.orion.ui.party.confirm.v1.analytics.OrionPartyAnalyticsManager
    public void trackActionContinueCTA(int totalPartySize, int selectedPartySize, final boolean hasAccountHolder, @NotNull String productPrice, @NotNull LocalDateTime currentDateTime, @NotNull OrionFacilityInfo facilityInfo) throws NoWhenBranchMatchedException {
        OrionPartyEVarBuilder.OrionFlowEVar36Data individualEVar36Data;
        Intrinsics.checkNotNullParameter(productPrice, "productPrice");
        Intrinsics.checkNotNullParameter(currentDateTime, "currentDateTime");
        Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
        MAAnalyticsEventString mAAnalyticsEventStringCreate = MAAnalyticsEventString.Companion.create(new Function1() { // from class: u10.a
            public final Object invoke(Object obj) {
                return OrionPartySelectionAnalyticsManagerImpl.trackActionContinueCTA$lambda$0(hasAccountHolder, (MAAnalyticsEventString.Builder) obj);
            }
        });
        OrionChoosePartyGeneralAnalyticsHelper orionChoosePartyGeneralAnalyticsHelper = this.generalAnalyticsHelper;
        OrionPartyProductFlowFactory.OrionPartyProductFlow orionPartyProductFlow = this.productFlow;
        OrionPartyProductFlowFactory.OrionPartyProductFlow orionPartyProductFlow2 = null;
        if (orionPartyProductFlow == null) {
            Intrinsics.throwUninitializedPropertyAccessException("productFlow");
            orionPartyProductFlow = null;
        }
        String linkCategory = getLinkCategory(orionPartyProductFlow);
        String strValueOf = String.valueOf(selectedPartySize);
        String id = facilityInfo.getId();
        OrionPartyAnalyticsProductStringFactory orionPartyAnalyticsProductStringFactory = this.productStringFactory;
        String str = this.productCode;
        OrionPartyProductFlowFactory.OrionPartyProductFlow orionPartyProductFlow3 = this.productFlow;
        if (orionPartyProductFlow3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("productFlow");
            orionPartyProductFlow3 = null;
        }
        String productCategory = getProductCategory(orionPartyProductFlow3);
        OrionPartyProductFlowFactory.OrionPartyProductFlow orionPartyProductFlow4 = this.productFlow;
        if (orionPartyProductFlow4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("productFlow");
            orionPartyProductFlow4 = null;
        }
        if (orionPartyProductFlow4 instanceof OrionPartyProductFlowFactory.OrionPartyProductFlow.OrionFlex) {
            individualEVar36Data = new OrionPartyEVarBuilder.OrionFlowEVar36Data.FlexEVar36Data(facilityInfo);
        } else if (orionPartyProductFlow4 instanceof OrionPartyProductFlowFactory.OrionPartyProductFlow.OrionGenie) {
            individualEVar36Data = OrionPartyEVarBuilder.OrionFlowEVar36Data.GeniePurchaseEVar36Data.INSTANCE;
        } else {
            if (!(orionPartyProductFlow4 instanceof OrionPartyProductFlowFactory.OrionPartyProductFlow.OrionIndividual)) {
                throw new NoWhenBranchMatchedException();
            }
            individualEVar36Data = new OrionPartyEVarBuilder.OrionFlowEVar36Data.IndividualEVar36Data(facilityInfo);
        }
        String strCreate = orionPartyAnalyticsProductStringFactory.create(selectedPartySize, str, mAAnalyticsEventStringCreate, productCategory, individualEVar36Data);
        MAAnalyticsSearchData mAAnalyticsSearchDataCreate = this.analyticsSearchDataFactory.create(this.startTime, (LocalTime) null, this.searchDate);
        OrionPartyProductFlowFactory.OrionPartyProductFlow orionPartyProductFlow5 = this.productFlow;
        if (orionPartyProductFlow5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("productFlow");
        } else {
            orionPartyProductFlow2 = orionPartyProductFlow5;
        }
        Map<String, String> actionContinueCTAContextMap = orionChoosePartyGeneralAnalyticsHelper.getActionContinueCTAContextMap(linkCategory, strValueOf, id, mAAnalyticsSearchDataCreate, strCreate, getFlowName(orionPartyProductFlow2));
        if (mAAnalyticsEventStringCreate.toString().length() > 0) {
            actionContinueCTAContextMap.put("&&events", mAAnalyticsEventStringCreate.toString());
        }
        this.generalAnalyticsHelper.trackActionContinueCTA(actionContinueCTAContextMap);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.ma.orion.ui.party.confirm.v1.analytics.OrionPartyAnalyticsManager
    public void trackActionGeniePlusPurchase(int numOfSelectedGuests, @NotNull String partyEligibility, @NotNull String searchPartySize, @NotNull String location, @NotNull String pageDetailName, @NotNull String oneSourceId) throws NoWhenBranchMatchedException {
        OrionPartyEVarBuilder.OrionFlowEVar36Data individualEVar36Data;
        Intrinsics.checkNotNullParameter(partyEligibility, "partyEligibility");
        Intrinsics.checkNotNullParameter(searchPartySize, "searchPartySize");
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(pageDetailName, "pageDetailName");
        Intrinsics.checkNotNullParameter(oneSourceId, "oneSourceId");
        OrionPartyAnalyticsProductStringFactory orionPartyAnalyticsProductStringFactory = this.productStringFactory;
        String str = this.productCode;
        OrionPartyProductFlowFactory.OrionPartyProductFlow orionPartyProductFlow = null;
        MAAnalyticsEventString mAAnalyticsEventStringCreate$default = MAAnalyticsEventString.Companion.create$default(MAAnalyticsEventString.Companion, (Function1) null, 1, (Object) null);
        OrionPartyProductFlowFactory.OrionPartyProductFlow orionPartyProductFlow2 = this.productFlow;
        if (orionPartyProductFlow2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("productFlow");
            orionPartyProductFlow2 = null;
        }
        String productCategory = getProductCategory(orionPartyProductFlow2);
        OrionPartyProductFlowFactory.OrionPartyProductFlow orionPartyProductFlow3 = this.productFlow;
        if (orionPartyProductFlow3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("productFlow");
        } else {
            orionPartyProductFlow = orionPartyProductFlow3;
        }
        if (orionPartyProductFlow instanceof OrionPartyProductFlowFactory.OrionPartyProductFlow.OrionFlex) {
            individualEVar36Data = new OrionPartyEVarBuilder.OrionFlowEVar36Data.FlexEVar36Data(this.facilityInfo);
        } else if (orionPartyProductFlow instanceof OrionPartyProductFlowFactory.OrionPartyProductFlow.OrionGenie) {
            individualEVar36Data = OrionPartyEVarBuilder.OrionFlowEVar36Data.GeniePurchaseEVar36Data.INSTANCE;
        } else {
            if (!(orionPartyProductFlow instanceof OrionPartyProductFlowFactory.OrionPartyProductFlow.OrionIndividual)) {
                throw new NoWhenBranchMatchedException();
            }
            individualEVar36Data = new OrionPartyEVarBuilder.OrionFlowEVar36Data.IndividualEVar36Data(this.facilityInfo);
        }
        this.generalAnalyticsHelper.trackActionPurchaseGeniePlus(this.generalAnalyticsHelper.getActionPurchaseGeniePlusContextMap("GeniePlusReserve", partyEligibility, searchPartySize, String.valueOf(numOfSelectedGuests), location, pageDetailName, oneSourceId, orionPartyAnalyticsProductStringFactory.create(numOfSelectedGuests, str, mAAnalyticsEventStringCreate$default, productCategory, individualEVar36Data), "Genie_Plus_Reservation"));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.ma.orion.ui.party.common.analytics.OrionPartyAlertsAnalytics
    public void trackActionMaxPartySizeExceeded(@NotNull OrionErrors error, int numOfSelectedGuests, int limit) throws NoWhenBranchMatchedException {
        OrionPartyEVarBuilder.OrionFlowEVar36Data individualEVar36Data;
        Intrinsics.checkNotNullParameter(error, "error");
        OrionChoosePartyAlertsAnalyticsHelper orionChoosePartyAlertsAnalyticsHelper = this.alertsAnalyticsHelper;
        OrionPartyProductFlowFactory.OrionPartyProductFlow orionPartyProductFlow = this.productFlow;
        OrionPartyProductFlowFactory.OrionPartyProductFlow orionPartyProductFlow2 = null;
        if (orionPartyProductFlow == null) {
            Intrinsics.throwUninitializedPropertyAccessException("productFlow");
            orionPartyProductFlow = null;
        }
        String linkCategory = getLinkCategory(orionPartyProductFlow);
        OrionCommonAnalyticsConstants orionCommonAnalyticsConstants = OrionCommonAnalyticsConstants.INSTANCE;
        String maxPartySizeAlertTitle = orionCommonAnalyticsConstants.getMaxPartySizeAlertTitle(limit);
        String maxPartySizeAlertMessage = orionCommonAnalyticsConstants.getMaxPartySizeAlertMessage(limit);
        OrionPartyAnalyticsProductStringFactory orionPartyAnalyticsProductStringFactory = this.productStringFactory;
        String str = this.productCode;
        MAAnalyticsEventString mAAnalyticsEventStringCreate$default = MAAnalyticsEventString.Companion.create$default(MAAnalyticsEventString.Companion, (Function1) null, 1, (Object) null);
        OrionPartyProductFlowFactory.OrionPartyProductFlow orionPartyProductFlow3 = this.productFlow;
        if (orionPartyProductFlow3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("productFlow");
            orionPartyProductFlow3 = null;
        }
        String productCategory = getProductCategory(orionPartyProductFlow3);
        OrionPartyProductFlowFactory.OrionPartyProductFlow orionPartyProductFlow4 = this.productFlow;
        if (orionPartyProductFlow4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("productFlow");
            orionPartyProductFlow4 = null;
        }
        if (orionPartyProductFlow4 instanceof OrionPartyProductFlowFactory.OrionPartyProductFlow.OrionFlex) {
            individualEVar36Data = new OrionPartyEVarBuilder.OrionFlowEVar36Data.FlexEVar36Data(this.facilityInfo);
        } else if (orionPartyProductFlow4 instanceof OrionPartyProductFlowFactory.OrionPartyProductFlow.OrionGenie) {
            individualEVar36Data = OrionPartyEVarBuilder.OrionFlowEVar36Data.GeniePurchaseEVar36Data.INSTANCE;
        } else {
            if (!(orionPartyProductFlow4 instanceof OrionPartyProductFlowFactory.OrionPartyProductFlow.OrionIndividual)) {
                throw new NoWhenBranchMatchedException();
            }
            individualEVar36Data = new OrionPartyEVarBuilder.OrionFlowEVar36Data.IndividualEVar36Data(this.facilityInfo);
        }
        String strCreate = orionPartyAnalyticsProductStringFactory.create(numOfSelectedGuests, str, mAAnalyticsEventStringCreate$default, productCategory, individualEVar36Data);
        String id = this.facilityInfo.getId();
        OrionPartyProductFlowFactory.OrionPartyProductFlow orionPartyProductFlow5 = this.productFlow;
        if (orionPartyProductFlow5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("productFlow");
        } else {
            orionPartyProductFlow2 = orionPartyProductFlow5;
        }
        this.alertsAnalyticsHelper.trackActionMaxPartySizeExceeded(orionChoosePartyAlertsAnalyticsHelper.getOrionMaxPartySizeExceededContextMap(linkCategory, error, maxPartySizeAlertTitle, maxPartySizeAlertMessage, strCreate, id, getFlowName(orionPartyProductFlow2)));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.ma.orion.ui.party.confirm.v1.analytics.OrionPartyAnalyticsManager
    public void trackActionSelectAll(boolean isSelected) throws NoWhenBranchMatchedException {
        OrionChoosePartyGeneralAnalyticsHelper orionChoosePartyGeneralAnalyticsHelper = this.generalAnalyticsHelper;
        OrionPartyProductFlowFactory.OrionPartyProductFlow orionPartyProductFlow = this.productFlow;
        OrionPartyProductFlowFactory.OrionPartyProductFlow orionPartyProductFlow2 = null;
        if (orionPartyProductFlow == null) {
            Intrinsics.throwUninitializedPropertyAccessException("productFlow");
            orionPartyProductFlow = null;
        }
        String linkCategory = getLinkCategory(orionPartyProductFlow);
        OrionPartyProductFlowFactory.OrionPartyProductFlow orionPartyProductFlow3 = this.productFlow;
        if (orionPartyProductFlow3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("productFlow");
        } else {
            orionPartyProductFlow2 = orionPartyProductFlow3;
        }
        this.generalAnalyticsHelper.trackActionSelectAll(isSelected, orionChoosePartyGeneralAnalyticsHelper.getActionSelectAllContextMap(linkCategory, getFlowName(orionPartyProductFlow2)));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.ma.orion.ui.party.common.analytics.OrionPartyAlertsAnalytics
    public void trackActionUserAlert(@NotNull OrionErrors error, int numOfSelectedGuests) throws NoWhenBranchMatchedException {
        OrionPartyEVarBuilder.OrionFlowEVar36Data individualEVar36Data;
        Intrinsics.checkNotNullParameter(error, "error");
        OrionChoosePartyAlertsAnalyticsHelper orionChoosePartyAlertsAnalyticsHelper = this.alertsAnalyticsHelper;
        OrionPartyProductFlowFactory.OrionPartyProductFlow orionPartyProductFlow = this.productFlow;
        OrionPartyProductFlowFactory.OrionPartyProductFlow orionPartyProductFlow2 = null;
        if (orionPartyProductFlow == null) {
            Intrinsics.throwUninitializedPropertyAccessException("productFlow");
            orionPartyProductFlow = null;
        }
        String linkCategory = getLinkCategory(orionPartyProductFlow);
        OrionPartyAnalyticsProductStringFactory orionPartyAnalyticsProductStringFactory = this.productStringFactory;
        String str = this.productCode;
        MAAnalyticsEventString mAAnalyticsEventStringCreate$default = MAAnalyticsEventString.Companion.create$default(MAAnalyticsEventString.Companion, (Function1) null, 1, (Object) null);
        OrionPartyProductFlowFactory.OrionPartyProductFlow orionPartyProductFlow3 = this.productFlow;
        if (orionPartyProductFlow3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("productFlow");
            orionPartyProductFlow3 = null;
        }
        String productCategory = getProductCategory(orionPartyProductFlow3);
        OrionPartyProductFlowFactory.OrionPartyProductFlow orionPartyProductFlow4 = this.productFlow;
        if (orionPartyProductFlow4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("productFlow");
        } else {
            orionPartyProductFlow2 = orionPartyProductFlow4;
        }
        if (orionPartyProductFlow2 instanceof OrionPartyProductFlowFactory.OrionPartyProductFlow.OrionFlex) {
            individualEVar36Data = new OrionPartyEVarBuilder.OrionFlowEVar36Data.FlexEVar36Data(this.facilityInfo);
        } else if (orionPartyProductFlow2 instanceof OrionPartyProductFlowFactory.OrionPartyProductFlow.OrionGenie) {
            individualEVar36Data = OrionPartyEVarBuilder.OrionFlowEVar36Data.GeniePurchaseEVar36Data.INSTANCE;
        } else {
            if (!(orionPartyProductFlow2 instanceof OrionPartyProductFlowFactory.OrionPartyProductFlow.OrionIndividual)) {
                throw new NoWhenBranchMatchedException();
            }
            individualEVar36Data = new OrionPartyEVarBuilder.OrionFlowEVar36Data.IndividualEVar36Data(this.facilityInfo);
        }
        this.alertsAnalyticsHelper.trackActionUserAlert(orionChoosePartyAlertsAnalyticsHelper.getOrionUserAlertContextMap(linkCategory, error, orionPartyAnalyticsProductStringFactory.create(numOfSelectedGuests, str, mAAnalyticsEventStringCreate$default, productCategory, individualEVar36Data), this.facilityInfo.getId()));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.ma.orion.ui.party.confirm.v1.analytics.OrionPartyAnalyticsManager
    public void trackStateChoosePartyScreenLoad(int eligibilityNum, int ineligibilityNum, int numOfSelectedGuests, int totalPartySize, boolean isOnboarded, final boolean hasAccountHolder, @NotNull String productPrice, @NotNull LocalDateTime currentDateTime, @NotNull String parkName, @NotNull OrionFacilityInfo facilityInfo, @NotNull String ineligibleReason) throws NoWhenBranchMatchedException {
        OrionPartyEVarBuilder.OrionFlowEVar36Data individualEVar36Data;
        Intrinsics.checkNotNullParameter(productPrice, "productPrice");
        Intrinsics.checkNotNullParameter(currentDateTime, "currentDateTime");
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
        Intrinsics.checkNotNullParameter(ineligibleReason, "ineligibleReason");
        MAAnalyticsEventString mAAnalyticsEventStringCreate = MAAnalyticsEventString.Companion.create(new Function1() { // from class: u10.b
            public final Object invoke(Object obj) {
                return OrionPartySelectionAnalyticsManagerImpl.trackStateChoosePartyScreenLoad$lambda$0(hasAccountHolder, (MAAnalyticsEventString.Builder) obj);
            }
        });
        OrionChoosePartyGeneralAnalyticsHelper orionChoosePartyGeneralAnalyticsHelper = this.generalAnalyticsHelper;
        String strValueOf = String.valueOf(numOfSelectedGuests);
        String strValueOf2 = String.valueOf(totalPartySize);
        String id = facilityInfo.getId();
        OrionPartyAnalyticsProductStringFactory orionPartyAnalyticsProductStringFactory = this.productStringFactory;
        String str = this.productCode;
        OrionPartyProductFlowFactory.OrionPartyProductFlow orionPartyProductFlow = this.productFlow;
        if (orionPartyProductFlow == null) {
            Intrinsics.throwUninitializedPropertyAccessException("productFlow");
            orionPartyProductFlow = null;
        }
        String productCategory = getProductCategory(orionPartyProductFlow);
        OrionPartyProductFlowFactory.OrionPartyProductFlow orionPartyProductFlow2 = this.productFlow;
        if (orionPartyProductFlow2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("productFlow");
            orionPartyProductFlow2 = null;
        }
        if (orionPartyProductFlow2 instanceof OrionPartyProductFlowFactory.OrionPartyProductFlow.OrionFlex) {
            individualEVar36Data = new OrionPartyEVarBuilder.OrionFlowEVar36Data.FlexEVar36Data(facilityInfo);
        } else if (orionPartyProductFlow2 instanceof OrionPartyProductFlowFactory.OrionPartyProductFlow.OrionGenie) {
            individualEVar36Data = OrionPartyEVarBuilder.OrionFlowEVar36Data.GeniePurchaseEVar36Data.INSTANCE;
        } else {
            if (!(orionPartyProductFlow2 instanceof OrionPartyProductFlowFactory.OrionPartyProductFlow.OrionIndividual)) {
                throw new NoWhenBranchMatchedException();
            }
            individualEVar36Data = new OrionPartyEVarBuilder.OrionFlowEVar36Data.IndividualEVar36Data(facilityInfo);
        }
        String strCreate = orionPartyAnalyticsProductStringFactory.create(numOfSelectedGuests, str, mAAnalyticsEventStringCreate, productCategory, individualEVar36Data);
        MAAnalyticsSearchData mAAnalyticsSearchDataCreate = this.analyticsSearchDataFactory.create(this.startTime, (LocalTime) null, this.searchDate);
        OrionPartyProductFlowFactory.OrionPartyProductFlow orionPartyProductFlow3 = this.productFlow;
        if (orionPartyProductFlow3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("productFlow");
            orionPartyProductFlow3 = null;
        }
        Map<String, String> stateChoosePartyScreenLoadContextMap = orionChoosePartyGeneralAnalyticsHelper.getStateChoosePartyScreenLoadContextMap(eligibilityNum, ineligibilityNum, strValueOf, strValueOf2, isOnboarded, id, mAAnalyticsSearchDataCreate, parkName, strCreate, getFlowName(orionPartyProductFlow3), ineligibleReason);
        if (mAAnalyticsEventStringCreate.toString().length() > 0) {
            stateChoosePartyScreenLoadContextMap.put("&&events", mAAnalyticsEventStringCreate.toString());
        }
        OrionChoosePartyGeneralAnalyticsHelper orionChoosePartyGeneralAnalyticsHelper2 = this.generalAnalyticsHelper;
        String str2 = this.callingClassName;
        OrionPartyProductFlowFactory.OrionPartyProductFlow orionPartyProductFlow4 = this.productFlow;
        if (orionPartyProductFlow4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("productFlow");
            orionPartyProductFlow4 = null;
        }
        orionChoosePartyGeneralAnalyticsHelper2.trackStateChoosePartyScreenLoad(str2, orionPartyProductFlow4, stateChoosePartyScreenLoadContextMap);
    }

    @Override // com.disney.wdpro.ma.orion.ui.party.confirm.v1.analytics.OrionPartyAnalyticsManager
    public void trackStateIneligibleGuestScreenLoad(@NotNull String alertTitle, @NotNull String conflictMessage, @NotNull String parkName, @NotNull String attractionName) {
        Intrinsics.checkNotNullParameter(alertTitle, "alertTitle");
        Intrinsics.checkNotNullParameter(conflictMessage, "conflictMessage");
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        Intrinsics.checkNotNullParameter(attractionName, "attractionName");
        this.eligibilityAnalyticsHelper.trackStateIneligibleGuestScreenLoad(this.callingClassName, this.eligibilityAnalyticsHelper.getStateIneligibleGuestScreenLoadContextMap(parkName, "0", attractionName, alertTitle, OrionChoosePartyAnalyticsConstants.VALUE_ALERT_MESSAGE, conflictMessage, this.productCode, this.facilityInfo));
    }
}
