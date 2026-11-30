package com.disney.wdpro.ma.orion.ui.confirmation.v2.analytics;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalytics;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsKt;
import com.disney.wdpro.ma.orion.ui.confirmation.v2.analytics.maps.OrionGeniePlusV2PaymentConfirmedScreenLoadContextMap;
import com.disney.wdpro.ma.orion.ui.confirmation.v2.analytics.maps.OrionGeniePlusV2PaymentConfirmedSeeImportantDetailsContextMap;
import com.disney.wdpro.ma.orion.ui.confirmation.v2.config.OrionGeniePlusPaymentConfirmedV2NavData;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsSearchDataFactory;
import com.disney.wdpro.ma.support.analytics.MACallingClass;
import com.disney.wdpro.ma.support.core.extensions.TimeExtensionsKt;
import com.disney.wdpro.ma.support.time.DateTimeFormatterPatterns;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u0000 *2\u00020\u0001:\u0001*B+\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJY\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0015¢\u0006\u0004\b\u001b\u0010\u001cJG\u0010!\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010 \u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b!\u0010\"J\u0015\u0010%\u001a\u00020\u001a2\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010'R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010(R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010)¨\u0006+"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/analytics/GenieOrionV2PaymentConfirmedAnalyticsHelper;", "Lcom/disney/wdpro/ma/orion/ui/common/analytics/OrionCommonAnalytics;", "", "callingClass", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchDataFactory;", "dataFactory", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/commons/x;", "time", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchDataFactory;Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/commons/x;)V", "totalPrice", "confirmationNumber", "paymentMethod", "Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/config/OrionGeniePlusPaymentConfirmedV2NavData$PurchaseType;", "purchaseType", "Ljava/time/LocalDate;", "searchDate", "", "hasCreditCard", "", "Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/config/OrionGeniePlusPaymentConfirmedV2NavData$PurchasedProductDetails;", "purchasedProductDetails", "Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/config/OrionGeniePlusPaymentConfirmedV2NavData$OrionGeniePlusOrderDetails$OrionGeniePlusOrderItemDetails;", "purchasedItemsDetails", "", "trackStateConfirmationScreenLoad", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/config/OrionGeniePlusPaymentConfirmedV2NavData$PurchaseType;Ljava/time/LocalDate;ZLjava/util/List;Ljava/util/List;)V", "perGuestPrice", "", "partySize", "productId", "trackImportantDetailsClickAction", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/config/OrionGeniePlusPaymentConfirmedV2NavData$PurchaseType;Ljava/lang/String;Ljava/time/LocalDate;)V", "Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/analytics/GenieOrionV2PaymentConfirmedAnalyticsConstants$FlowType;", "flowType", "trackChooseExperiencesClickAction", "(Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/analytics/GenieOrionV2PaymentConfirmedAnalyticsConstants$FlowType;)V", "Ljava/lang/String;", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchDataFactory;", "Lcom/disney/wdpro/commons/x;", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GenieOrionV2PaymentConfirmedAnalyticsHelper extends OrionCommonAnalytics {

    @NotNull
    private static final String ACTION_CHOOSE_EXPERIENCES_CLICK = "Confirmation_ChooseExperiences";

    @NotNull
    private static final String ACTION_IMPORTANT_DETAILS_CLICK = "Confirmation_ImportantDetails";

    @NotNull
    private final String callingClass;

    @NotNull
    private final MAAnalyticsSearchDataFactory dataFactory;

    @NotNull
    private final x time;
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public GenieOrionV2PaymentConfirmedAnalyticsHelper(@MACallingClass @NotNull String str, @NotNull MAAnalyticsSearchDataFactory mAAnalyticsSearchDataFactory, @NotNull k kVar, @NotNull x xVar) {
        super(kVar);
        Intrinsics.checkNotNullParameter(str, "callingClass");
        Intrinsics.checkNotNullParameter(mAAnalyticsSearchDataFactory, "dataFactory");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(xVar, "time");
        this.callingClass = str;
        this.dataFactory = mAAnalyticsSearchDataFactory;
        this.time = xVar;
    }

    public final void trackChooseExperiencesClickAction(@NotNull GenieOrionV2PaymentConfirmedAnalyticsConstants.FlowType flowType) {
        Intrinsics.checkNotNullParameter(flowType, "flowType");
        getAnalyticsHelper().b(ACTION_CHOOSE_EXPERIENCES_CLICK, MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("link.category", flowType.getLinkCategory()), TuplesKt.to("flow.name", flowType.getFlowName())}));
    }

    public final void trackImportantDetailsClickAction(@NotNull String perGuestPrice, @NotNull String totalPrice, int partySize, @NotNull String confirmationNumber, @NotNull OrionGeniePlusPaymentConfirmedV2NavData.PurchaseType purchaseType, @Nullable String productId, @NotNull LocalDate searchDate) {
        Intrinsics.checkNotNullParameter(perGuestPrice, "perGuestPrice");
        Intrinsics.checkNotNullParameter(totalPrice, "totalPrice");
        Intrinsics.checkNotNullParameter(confirmationNumber, "confirmationNumber");
        Intrinsics.checkNotNullParameter(purchaseType, "purchaseType");
        Intrinsics.checkNotNullParameter(searchDate, "searchDate");
        GenieOrionV2PaymentConfirmedAnalyticsConstants.FlowType flowType = purchaseType == OrionGeniePlusPaymentConfirmedV2NavData.PurchaseType.GENIE_PLUS ? GenieOrionV2PaymentConfirmedAnalyticsConstants.FlowType.GENIE : GenieOrionV2PaymentConfirmedAnalyticsConstants.FlowType.INDIVIDUAL;
        Map<String, String> mapBuild = new OrionGeniePlusV2PaymentConfirmedSeeImportantDetailsContextMap(TimeExtensionsKt.toLocalDate(this.time), searchDate, partySize, OrionCommonAnalyticsKt.toAnalyticsPriceFormat(perGuestPrice), productId, totalPrice, this.dataFactory.create((LocalTime) null, (LocalTime) null, searchDate), confirmationNumber).build();
        getAnalyticsHelper().b(ACTION_IMPORTANT_DETAILS_CLICK, MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("link.category", flowType.getLinkCategory()), TuplesKt.to("flow.name", flowType.getFlowName()), TuplesKt.to("&&products", mapBuild.get("&&products")), TuplesKt.to("&&events", mapBuild.get("&&events"))}));
    }

    public final void trackStateConfirmationScreenLoad(@NotNull String totalPrice, @NotNull String confirmationNumber, @NotNull String paymentMethod, @NotNull OrionGeniePlusPaymentConfirmedV2NavData.PurchaseType purchaseType, @NotNull LocalDate searchDate, boolean hasCreditCard, @NotNull List<? extends OrionGeniePlusPaymentConfirmedV2NavData.PurchasedProductDetails> purchasedProductDetails, @NotNull List<OrionGeniePlusPaymentConfirmedV2NavData.OrionGeniePlusOrderDetails.OrionGeniePlusOrderItemDetails> purchasedItemsDetails) {
        Intrinsics.checkNotNullParameter(totalPrice, "totalPrice");
        Intrinsics.checkNotNullParameter(confirmationNumber, "confirmationNumber");
        Intrinsics.checkNotNullParameter(paymentMethod, "paymentMethod");
        Intrinsics.checkNotNullParameter(purchaseType, "purchaseType");
        Intrinsics.checkNotNullParameter(searchDate, "searchDate");
        Intrinsics.checkNotNullParameter(purchasedProductDetails, "purchasedProductDetails");
        Intrinsics.checkNotNullParameter(purchasedItemsDetails, "purchasedItemsDetails");
        GenieOrionV2PaymentConfirmedAnalyticsConstants.FlowType flowType = purchaseType == OrionGeniePlusPaymentConfirmedV2NavData.PurchaseType.GENIE_PLUS ? GenieOrionV2PaymentConfirmedAnalyticsConstants.FlowType.GENIE : GenieOrionV2PaymentConfirmedAnalyticsConstants.FlowType.INDIVIDUAL;
        String analyticsPriceFormat = OrionCommonAnalyticsKt.toAnalyticsPriceFormat(totalPrice);
        String str = searchDate.format(DateTimeFormatterPatterns.INSTANCE.getMonthDayYearWithSlashesPattern());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        getAnalyticsHelper().d(GenieOrionV2PaymentConfirmedAnalyticsConstants.INSTANCE.getConfirmationLoadStateForFlowType(flowType), this.callingClass, new OrionGeniePlusV2PaymentConfirmedScreenLoadContextMap(analyticsPriceFormat, confirmationNumber, paymentMethod, flowType, String.valueOf(Duration.between(TimeExtensionsKt.toLocalDate(this.time).atStartOfDay(), searchDate.atStartOfDay()).toDays()), str, hasCreditCard, purchasedProductDetails, purchasedItemsDetails).build());
    }
}
