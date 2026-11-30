package com.disney.wdpro.ma.orion.ui.confirmation.mapper;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.domain.repositories.common.OrionDestination;
import com.disney.wdpro.ma.orion.payments.ui.navigation.Booking;
import com.disney.wdpro.ma.orion.payments.ui.navigation.PaymentSheetOutput;
import com.disney.wdpro.ma.orion.ui.confirmation.config.OrionPaymentConfirmedNavData;
import com.disney.wdpro.ma.orion.ui.payments_modal.OrionUiPaymentsBottomSheetActivity;
import com.disney.wdpro.ma.support.core.extensions.TimeExtensionsKt;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/confirmation/mapper/OrionPaymentConfirmedBindingHelper;", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/common/OrionDestination;", "orionDestination", "Lcom/disney/wdpro/commons/x;", "time", "<init>", "(Lcom/disney/wdpro/ma/orion/domain/repositories/common/OrionDestination;Lcom/disney/wdpro/commons/x;)V", "Lcom/disney/wdpro/ma/orion/payments/ui/navigation/PaymentSheetOutput;", "paymentData", "Lcom/disney/wdpro/ma/orion/ui/payments_modal/OrionUiPaymentsBottomSheetActivity$ReviewSelectionPassThroughData;", "passThroughData", "Lcom/disney/wdpro/ma/orion/ui/confirmation/config/OrionPaymentConfirmedNavData;", "getPaymentConfirmedNavData", "(Lcom/disney/wdpro/ma/orion/payments/ui/navigation/PaymentSheetOutput;Lcom/disney/wdpro/ma/orion/ui/payments_modal/OrionUiPaymentsBottomSheetActivity$ReviewSelectionPassThroughData;)Lcom/disney/wdpro/ma/orion/ui/confirmation/config/OrionPaymentConfirmedNavData;", "Lcom/disney/wdpro/ma/orion/domain/repositories/common/OrionDestination;", "Lcom/disney/wdpro/commons/x;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionPaymentConfirmedBindingHelper {
    public static final int $stable = 8;

    @NotNull
    private final OrionDestination orionDestination;

    @NotNull
    private final x time;

    @Inject
    public OrionPaymentConfirmedBindingHelper(@NotNull OrionDestination orionDestination, @NotNull x xVar) {
        Intrinsics.checkNotNullParameter(orionDestination, "orionDestination");
        Intrinsics.checkNotNullParameter(xVar, "time");
        this.orionDestination = orionDestination;
        this.time = xVar;
    }

    @NotNull
    public final OrionPaymentConfirmedNavData getPaymentConfirmedNavData(@NotNull PaymentSheetOutput paymentData, @NotNull OrionUiPaymentsBottomSheetActivity.ReviewSelectionPassThroughData passThroughData) {
        Intrinsics.checkNotNullParameter(paymentData, "paymentData");
        Intrinsics.checkNotNullParameter(passThroughData, "passThroughData");
        return new OrionPaymentConfirmedNavData(new OrionPaymentConfirmedNavData.OrderDetails(paymentData.getGuestInformation().getEmail(), paymentData.getOrderInformation().getId(), TimeExtensionsKt.toLocalDateTime(this.time)), passThroughData.getProductDetails(), passThroughData.getParty(), new OrionPaymentConfirmedNavData.ContactDetails(paymentData.getGuestInformation().getEmail(), paymentData.getGuestInformation().getPhoneNumber()), this.orionDestination == OrionDestination.WDW ? new OrionPaymentConfirmedNavData.PriceDetails.WDWPriceDetails(paymentData.getOrderInformation().getTotal().getDisplayValue(), paymentData.getOrderInformation().getSubtotal().getDisplayValue(), paymentData.getOrderInformation().getTaxesDue().getDisplayValue()) : new OrionPaymentConfirmedNavData.PriceDetails.DLRPriceDetails(paymentData.getOrderInformation().getTotal().getDisplayValue()), new OrionPaymentConfirmedNavData.PaymentDetails(paymentData.getOrderInformation().getTotal().getDisplayValue(), new OrionPaymentConfirmedNavData.CardDetails(paymentData.getCardInformation().getCardAsset(), paymentData.getCardInformation().getCardInformation(), paymentData.getCardInformation().getCardIssuer()), paymentData.getAuthorizationCode(), paymentData.getConfirmationCode()), paymentData.getBookingInformation() instanceof Booking.GenieBooking ? OrionPaymentConfirmedNavData.PurchaseType.GENIE_PLUS : OrionPaymentConfirmedNavData.PurchaseType.LIGHTNING_LANE, passThroughData.getCompletionDeeplink());
    }
}
