package com.disney.wdpro.ma.orion.ui.pam.confirmation.analytics;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.domain.repositories.planning.flowtype.PamFlowTypeRepository;
import com.disney.wdpro.ma.orion.domain.repositories.planning.flowtype.PamTransactionFlowType;
import com.disney.wdpro.ma.orion.domain.repositories.planning.model.PlanningOrderDomainModel;
import com.disney.wdpro.ma.orion.domain.repositories.planning.model.PlanningOrderProductDomainModel;
import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.analytics.OrionPamPaymentAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalytics;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsKt;
import com.disney.wdpro.ma.orion.ui.pam.confirmation.analytics.maps.OrionPamPaymentConfirmedScreenLoadContextMap;
import com.disney.wdpro.ma.orion.ui.pam.confirmation.analytics.maps.OrionPamPaymentConfirmedSeeImportantDetailsContextMap;
import com.disney.wdpro.ma.orion.ui.pam.confirmation.analytics.maps.OrionPamPaymentModificationConfirmedScreenLoadContextMap;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsSearchDataFactory;
import com.disney.wdpro.ma.support.analytics.MACallingClass;
import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;
import com.disney.wdpro.ma.support.core.data.MAParkAppDestination;
import com.disney.wdpro.ma.support.core.extensions.TimeExtensionsKt;
import com.disney.wdpro.opp.dine.data.services.util.OppServicesCrashHelper;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\b\u0001\u0018\u0000 =2\u00020\u0001:\u0001=B;\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJE\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00022\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0002H\u0002¢\u0006\u0004\b \u0010!Ji\u0010(\u001a\u00020\u001a2\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00022\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010%\u001a\u00020$2\u0014\u0010'\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010&¢\u0006\u0004\b(\u0010)JW\u00100\u001a\u00020\u001a2\u0006\u0010*\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010%\u001a\u00020$2\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010,\u001a\u00020+2\b\u0010-\u001a\u0004\u0018\u00010\u00022\u0006\u0010.\u001a\u00020\u00022\u0006\u0010/\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b0\u00101J\u0015\u00103\u001a\u00020\u001a2\u0006\u0010#\u001a\u000202¢\u0006\u0004\b3\u00104J\r\u00105\u001a\u00020\u001a¢\u0006\u0004\b5\u00106J\r\u00107\u001a\u00020\u001a¢\u0006\u0004\b7\u00106R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00108R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00109R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010:R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010;R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010<¨\u0006>"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/analytics/OrionPamPaymentConfirmedAnalyticsHelper;", "Lcom/disney/wdpro/ma/orion/ui/common/analytics/OrionCommonAnalytics;", "", "callingClass", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchDataFactory;", "dataFactory", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;", "parkEnvironment", "Lcom/disney/wdpro/ma/orion/domain/repositories/planning/flowtype/PamFlowTypeRepository;", "pamFlowTypeRepository", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchDataFactory;Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;Lcom/disney/wdpro/ma/orion/domain/repositories/planning/flowtype/PamFlowTypeRepository;)V", "totalPrice", "confirmationNumber", "", "paymentMethod", "Ljava/time/LocalDate;", "searchDate", "", "hasCreditCard", "Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningOrderDomainModel;", "purchasedProductDetails", "", "trackStateAnalytics", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/time/LocalDate;ZLcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningOrderDomainModel;)V", "action", "getTrackActionPath", "(Ljava/lang/String;)Ljava/lang/String;", "getLinkCategoryForFlowType", "()Ljava/lang/String;", "Lcom/disney/wdpro/ma/orion/domain/repositories/planning/flowtype/PamTransactionFlowType;", "flowType", "", "partySize", "", "analyticsData", "trackStateConfirmationScreenLoad", "(Lcom/disney/wdpro/ma/orion/domain/repositories/planning/flowtype/PamTransactionFlowType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/time/LocalDate;ZLcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningOrderDomainModel;ILjava/util/Map;)V", "perGuestPrice", "Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningOrderProductDomainModel$ProductType;", ServicesConstants.PRODUCT_TYPE, "productId", OppServicesCrashHelper.OPP_SERVICES_ERROR_PRODUCT_NAME, "facilityId", "trackImportantDetailsClickAction", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningOrderProductDomainModel$ProductType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalDate;)V", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/analytics/OrionPamPaymentAnalyticsConstants$FlowType;", "trackChooseExperiencesClickAction", "(Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/analytics/OrionPamPaymentAnalyticsConstants$FlowType;)V", "trackViewMyDayClickAction", "()V", "trackPlanAnotherDayClickAction", "Ljava/lang/String;", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchDataFactory;", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;", "Lcom/disney/wdpro/ma/orion/domain/repositories/planning/flowtype/PamFlowTypeRepository;", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionPamPaymentConfirmedAnalyticsHelper extends OrionCommonAnalytics {

    @NotNull
    private static final String ACTION_CHOOSE_EXPERIENCES_CLICK = "Confirmation_ChooseExperiences";

    @NotNull
    private static final String ACTION_IMPORTANT_DETAILS_CLICK = "seeimportantdetails_click";

    @NotNull
    private static final String ACTION_PLAN_ANOTHER_DAY_CLICK = "plananotherday_click";

    @NotNull
    private static final String ACTION_VIEW_MY_DAY_CLICK = "viewmyday_click";

    @NotNull
    private static final String MULTIPASS_MODIFY_FLOW = "lightninglane_multipassmodification_confirmation";

    @NotNull
    private static final String PAM_PURCHASE_FLOW = "lightninglane_purchase_confirmation";

    @NotNull
    private static final String PREMIERPASS_MODIFY_FLOW = "premierpass_modification_confirmation";

    @NotNull
    private static final String PREMIER_PURCHASE_FLOW = "premierpass_purchase_confirmation";

    @NotNull
    private static final String SINGLEPASS_MODIFY_FLOW = "lightninglane_singlepassmodification_confirmation";

    @NotNull
    private final String callingClass;

    @NotNull
    private final MAAnalyticsSearchDataFactory dataFactory;

    @NotNull
    private final PamFlowTypeRepository pamFlowTypeRepository;

    @NotNull
    private final MAParkAppConfiguration parkEnvironment;

    @NotNull
    private final x time;
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PamTransactionFlowType.Flow.values().length];
            try {
                iArr[PamTransactionFlowType.Flow.PREMIER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PamTransactionFlowType.Flow.SINGLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PamTransactionFlowType.Flow.MULTI.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public OrionPamPaymentConfirmedAnalyticsHelper(@MACallingClass @NotNull String str, @NotNull MAAnalyticsSearchDataFactory mAAnalyticsSearchDataFactory, @NotNull k kVar, @NotNull x xVar, @NotNull MAParkAppConfiguration mAParkAppConfiguration, @NotNull PamFlowTypeRepository pamFlowTypeRepository) {
        super(kVar);
        Intrinsics.checkNotNullParameter(str, "callingClass");
        Intrinsics.checkNotNullParameter(mAAnalyticsSearchDataFactory, "dataFactory");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(mAParkAppConfiguration, "parkEnvironment");
        Intrinsics.checkNotNullParameter(pamFlowTypeRepository, "pamFlowTypeRepository");
        this.callingClass = str;
        this.dataFactory = mAAnalyticsSearchDataFactory;
        this.time = xVar;
        this.parkEnvironment = mAParkAppConfiguration;
        this.pamFlowTypeRepository = pamFlowTypeRepository;
    }

    private final String getLinkCategoryForFlowType() {
        PamTransactionFlowType flowType = this.pamFlowTypeRepository.getFlowType();
        if (flowType.isModifyFlow()) {
            PamTransactionFlowType.Flow flow = flowType.getFlow();
            return (flow != null ? WhenMappings.$EnumSwitchMapping$0[flow.ordinal()] : -1) == 1 ? "LLPremierModification" : "LightningLaneModification";
        }
        PamTransactionFlowType.Flow flow2 = flowType.getFlow();
        return (flow2 != null ? WhenMappings.$EnumSwitchMapping$0[flow2.ordinal()] : -1) == 1 ? "LLPremierPurchase" : "LightningLanePurchase";
    }

    private final String getTrackActionPath(String action) {
        String str;
        MAParkAppDestination destinationCode = this.parkEnvironment.getDestinationCode();
        String lowerCase = String.valueOf(destinationCode != null ? destinationCode.name() : null).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        PamTransactionFlowType flowType = this.pamFlowTypeRepository.getFlowType();
        if (flowType.isModifyFlow()) {
            PamTransactionFlowType.Flow flow = flowType.getFlow();
            int i = flow != null ? WhenMappings.$EnumSwitchMapping$0[flow.ordinal()] : -1;
            if (i == 1) {
                str = PREMIERPASS_MODIFY_FLOW;
            } else if (i == 2) {
                str = SINGLEPASS_MODIFY_FLOW;
            } else {
                if (i != 3) {
                    throw new IllegalArgumentException("Flow is null");
                }
                str = MULTIPASS_MODIFY_FLOW;
            }
        } else {
            PamTransactionFlowType.Flow flow2 = flowType.getFlow();
            str = (flow2 != null ? WhenMappings.$EnumSwitchMapping$0[flow2.ordinal()] : -1) == 1 ? PREMIER_PURCHASE_FLOW : PAM_PURCHASE_FLOW;
        }
        return ArraysKt.joinToString$default(new String[]{lowerCase, str, action}, "_", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    private final void trackStateAnalytics(String totalPrice, String confirmationNumber, List<String> paymentMethod, LocalDate searchDate, boolean hasCreditCard, PlanningOrderDomainModel purchasedProductDetails) {
        getAnalyticsHelper().d("commerce/checkout/consumer/oneclick/confirmation", this.callingClass, new OrionPamPaymentConfirmedScreenLoadContextMap(OrionCommonAnalyticsKt.toAnalyticsPriceFormat(totalPrice), confirmationNumber, paymentMethod, String.valueOf(TimeExtensionsKt.toLocalDate(this.time).until(searchDate, ChronoUnit.DAYS)), searchDate, hasCreditCard, purchasedProductDetails).build());
    }

    public final void trackChooseExperiencesClickAction(@NotNull OrionPamPaymentAnalyticsConstants.FlowType flowType) {
        Intrinsics.checkNotNullParameter(flowType, "flowType");
        getAnalyticsHelper().b(ACTION_CHOOSE_EXPERIENCES_CLICK, MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("link.category", flowType.getLinkCategory()), TuplesKt.to("flow.name", flowType.getFlowName())}));
    }

    public final void trackImportantDetailsClickAction(@NotNull String perGuestPrice, @NotNull String totalPrice, int partySize, @NotNull String confirmationNumber, @NotNull PlanningOrderProductDomainModel.ProductType productType, @Nullable String productId, @NotNull String productName, @NotNull String facilityId, @NotNull LocalDate searchDate) {
        Intrinsics.checkNotNullParameter(perGuestPrice, "perGuestPrice");
        Intrinsics.checkNotNullParameter(totalPrice, "totalPrice");
        Intrinsics.checkNotNullParameter(confirmationNumber, "confirmationNumber");
        Intrinsics.checkNotNullParameter(productType, ServicesConstants.PRODUCT_TYPE);
        Intrinsics.checkNotNullParameter(productName, OppServicesCrashHelper.OPP_SERVICES_ERROR_PRODUCT_NAME);
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(searchDate, "searchDate");
        Map<String, String> mapBuild = new OrionPamPaymentConfirmedSeeImportantDetailsContextMap(TimeExtensionsKt.toLocalDate(this.time), searchDate, partySize, OrionCommonAnalyticsKt.toAnalyticsPriceFormat(perGuestPrice), productId, productType, totalPrice, confirmationNumber, String.valueOf(TimeExtensionsKt.toLocalDate(this.time).until(searchDate, ChronoUnit.DAYS)), this.pamFlowTypeRepository.getFlowType().isModifyFlow()).build();
        getAnalyticsHelper().b(getTrackActionPath(ACTION_IMPORTANT_DETAILS_CLICK), MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("link.category", getLinkCategoryForFlowType()), TuplesKt.to("&&products", mapBuild.get("&&products")), TuplesKt.to("&&events", mapBuild.get("&&events")), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_PAGE_DETAIL_NAME, productName), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_ONE_SOURCE_ID, facilityId)}));
    }

    public final void trackPlanAnotherDayClickAction() {
        getAnalyticsHelper().b(getTrackActionPath(ACTION_PLAN_ANOTHER_DAY_CLICK), MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("link.category", getLinkCategoryForFlowType())}));
    }

    public final void trackStateConfirmationScreenLoad(@NotNull PamTransactionFlowType flowType, @NotNull String totalPrice, @NotNull String confirmationNumber, @NotNull List<String> paymentMethod, @NotNull LocalDate searchDate, boolean hasCreditCard, @NotNull PlanningOrderDomainModel purchasedProductDetails, int partySize, @Nullable Map<String, String> analyticsData) {
        Intrinsics.checkNotNullParameter(flowType, "flowType");
        Intrinsics.checkNotNullParameter(totalPrice, "totalPrice");
        Intrinsics.checkNotNullParameter(confirmationNumber, "confirmationNumber");
        Intrinsics.checkNotNullParameter(paymentMethod, "paymentMethod");
        Intrinsics.checkNotNullParameter(searchDate, "searchDate");
        Intrinsics.checkNotNullParameter(purchasedProductDetails, "purchasedProductDetails");
        if (!flowType.isModifyFlow()) {
            trackStateAnalytics(totalPrice, confirmationNumber, paymentMethod, searchDate, hasCreditCard, purchasedProductDetails);
        } else {
            getAnalyticsHelper().d("modification/checkout/consumer/oneclick/confirmation", this.callingClass, new OrionPamPaymentModificationConfirmedScreenLoadContextMap(OrionCommonAnalyticsKt.toAnalyticsPriceFormat(totalPrice), confirmationNumber, paymentMethod, String.valueOf(TimeExtensionsKt.toLocalDate(this.time).until(searchDate, ChronoUnit.DAYS)), searchDate, hasCreditCard, purchasedProductDetails, partySize, analyticsData).build());
        }
    }

    public final void trackViewMyDayClickAction() {
        getAnalyticsHelper().b(getTrackActionPath(ACTION_VIEW_MY_DAY_CLICK), MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("link.category", getLinkCategoryForFlowType())}));
    }
}
