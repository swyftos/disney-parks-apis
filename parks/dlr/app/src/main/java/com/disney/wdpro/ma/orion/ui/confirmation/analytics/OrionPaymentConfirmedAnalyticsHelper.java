package com.disney.wdpro.ma.orion.ui.confirmation.analytics;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.payments.ui.one_click.analytics.OrionPaymentAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalytics;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsKt;
import com.disney.wdpro.ma.orion.ui.confirmation.analytics.maps.OrionPaymentConfirmationScreenLoadContextMap;
import com.disney.wdpro.ma.orion.ui.confirmation.analytics.maps.OrionPaymentConfirmationViewMyDayContextMap;
import com.disney.wdpro.ma.orion.ui.confirmation.config.OrionPaymentConfirmedNavData;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsSearchDataFactory;
import com.disney.wdpro.ma.support.analytics.MACallingClass;
import com.disney.wdpro.ma.support.core.extensions.TimeExtensionsKt;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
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
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u0000 +2\u00020\u0001:\u0001+B+\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ{\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001b¢\u0006\u0004\b\u001f\u0010 J/\u0010!\u001a\u00020\u001e2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b!\u0010\"J\u0015\u0010%\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010'R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010(R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010)R\u0016\u0010*\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010'¨\u0006,"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/confirmation/analytics/OrionPaymentConfirmedAnalyticsHelper;", "Lcom/disney/wdpro/ma/orion/ui/common/analytics/OrionCommonAnalytics;", "", "callingClass", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchDataFactory;", "dataFactory", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchDataFactory;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/analytics/k;)V", "perGuestPrice", "totalPrice", "", "partySize", "confirmationNumber", "facilityType", "paymentMethod", "Lcom/disney/wdpro/ma/orion/ui/confirmation/config/OrionPaymentConfirmedNavData$PurchaseType;", "purchaseType", "oneSourceId", "productId", "Ljava/time/LocalDate;", "searchDate", "Ljava/time/LocalTime;", "searchTime", "", "hasCreditCard", "isPrimaryIncluded", "", "trackStateConfirmationScreenLoad", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/confirmation/config/OrionPaymentConfirmedNavData$PurchaseType;Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalDate;Ljava/time/LocalTime;ZZ)V", "trackViewMyDayClickAction", "(Lcom/disney/wdpro/ma/orion/ui/confirmation/config/OrionPaymentConfirmedNavData$PurchaseType;Ljava/lang/String;Ljava/time/LocalDate;Ljava/time/LocalTime;)V", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/analytics/OrionPaymentAnalyticsConstants$FlowType;", "flowType", "trackImportantDetailsClickAction", "(Lcom/disney/wdpro/ma/orion/payments/ui/one_click/analytics/OrionPaymentAnalyticsConstants$FlowType;)V", "Ljava/lang/String;", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchDataFactory;", "Lcom/disney/wdpro/commons/x;", "screenLoadProductString", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionPaymentConfirmedAnalyticsHelper extends OrionCommonAnalytics {

    @NotNull
    private static final String ACTION_IMPORTANT_DETAILS_CLICK = "Confirmation_ImportantDetails";

    @NotNull
    private static final String ACTION_VIEW_MY_DAY_CLICK = "Confirmation_ViewMyDay";

    @NotNull
    private final String callingClass;

    @NotNull
    private final MAAnalyticsSearchDataFactory dataFactory;

    @NotNull
    private String screenLoadProductString;

    @NotNull
    private final x time;
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public OrionPaymentConfirmedAnalyticsHelper(@MACallingClass @NotNull String str, @NotNull MAAnalyticsSearchDataFactory mAAnalyticsSearchDataFactory, @NotNull x xVar, @NotNull k kVar) {
        super(kVar);
        Intrinsics.checkNotNullParameter(str, "callingClass");
        Intrinsics.checkNotNullParameter(mAAnalyticsSearchDataFactory, "dataFactory");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        this.callingClass = str;
        this.dataFactory = mAAnalyticsSearchDataFactory;
        this.time = xVar;
        this.screenLoadProductString = "";
    }

    public final void trackImportantDetailsClickAction(@NotNull OrionPaymentAnalyticsConstants.FlowType flowType) {
        Intrinsics.checkNotNullParameter(flowType, "flowType");
        getAnalyticsHelper().b(ACTION_IMPORTANT_DETAILS_CLICK, MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("link.category", flowType.getLinkCategory()), TuplesKt.to("flow.name", flowType.getFlowName())}));
    }

    public final void trackStateConfirmationScreenLoad(@NotNull String perGuestPrice, @NotNull String totalPrice, int partySize, @NotNull String confirmationNumber, @Nullable String facilityType, @NotNull String paymentMethod, @NotNull OrionPaymentConfirmedNavData.PurchaseType purchaseType, @NotNull String oneSourceId, @Nullable String productId, @NotNull LocalDate searchDate, @Nullable LocalTime searchTime, boolean hasCreditCard, boolean isPrimaryIncluded) {
        Intrinsics.checkNotNullParameter(perGuestPrice, "perGuestPrice");
        Intrinsics.checkNotNullParameter(totalPrice, "totalPrice");
        Intrinsics.checkNotNullParameter(confirmationNumber, "confirmationNumber");
        Intrinsics.checkNotNullParameter(paymentMethod, "paymentMethod");
        Intrinsics.checkNotNullParameter(purchaseType, "purchaseType");
        Intrinsics.checkNotNullParameter(oneSourceId, "oneSourceId");
        Intrinsics.checkNotNullParameter(searchDate, "searchDate");
        OrionPaymentAnalyticsConstants.FlowType flowType = purchaseType == OrionPaymentConfirmedNavData.PurchaseType.GENIE_PLUS ? OrionPaymentAnalyticsConstants.FlowType.GENIE : OrionPaymentAnalyticsConstants.FlowType.INDIVIDUAL;
        Map<String, String> mapBuild = new OrionPaymentConfirmationScreenLoadContextMap(OrionCommonAnalyticsKt.toAnalyticsPriceFormat(perGuestPrice), OrionCommonAnalyticsKt.toAnalyticsPriceFormat(totalPrice), partySize, confirmationNumber, facilityType, paymentMethod, flowType, oneSourceId, productId, this.dataFactory.create(searchTime, (LocalTime) null, searchDate), hasCreditCard, isPrimaryIncluded).build();
        String str = mapBuild.get("&&products");
        if (str == null) {
            str = "";
        }
        this.screenLoadProductString = str;
        getAnalyticsHelper().d(OrionPaymentAnalyticsConstants.INSTANCE.getConfirmationLoadStateForFlowType(flowType), this.callingClass, mapBuild);
    }

    public final void trackViewMyDayClickAction(@NotNull OrionPaymentConfirmedNavData.PurchaseType purchaseType, @NotNull String oneSourceId, @NotNull LocalDate searchDate, @Nullable LocalTime searchTime) {
        String strValueOf;
        Intrinsics.checkNotNullParameter(purchaseType, "purchaseType");
        Intrinsics.checkNotNullParameter(oneSourceId, "oneSourceId");
        Intrinsics.checkNotNullParameter(searchDate, "searchDate");
        OrionPaymentAnalyticsConstants.FlowType flowType = purchaseType == OrionPaymentConfirmedNavData.PurchaseType.GENIE_PLUS ? OrionPaymentAnalyticsConstants.FlowType.GENIE : OrionPaymentAnalyticsConstants.FlowType.INDIVIDUAL;
        if (searchTime == null || (strValueOf = String.valueOf(Duration.between(TimeExtensionsKt.toLocalDateTime(this.time), LocalDateTime.of(TimeExtensionsKt.toLocalDate(this.time), searchTime)).toMinutes())) == null) {
            strValueOf = "0";
        }
        getAnalyticsHelper().b("Confirmation_ViewMyDay", new OrionPaymentConfirmationViewMyDayContextMap(this.screenLoadProductString, flowType, oneSourceId, strValueOf, this.dataFactory.create(searchTime, (LocalTime) null, searchDate)).build());
    }
}
