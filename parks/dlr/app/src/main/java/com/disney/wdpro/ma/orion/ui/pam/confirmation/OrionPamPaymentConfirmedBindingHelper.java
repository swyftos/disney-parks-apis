package com.disney.wdpro.ma.orion.ui.pam.confirmation;

import com.disney.wdpro.ma.orion.domain.repositories.common.OrionDestination;
import com.disney.wdpro.ma.orion.domain.repositories.planning.model.PlanningOrderDomainModel;
import com.disney.wdpro.ma.orion.payments.ui.navigation.PaymentSheetOutput;
import com.disney.wdpro.ma.orion.ui.pam.confirmation.config.OrionPamPaymentConfirmedNavData;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/OrionPamPaymentConfirmedBindingHelper;", "", "orionDestination", "Lcom/disney/wdpro/ma/orion/domain/repositories/common/OrionDestination;", "<init>", "(Lcom/disney/wdpro/ma/orion/domain/repositories/common/OrionDestination;)V", "getPaymentConfirmedNavData", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/config/OrionPamPaymentConfirmedNavData;", "paymentData", "Lcom/disney/wdpro/ma/orion/payments/ui/navigation/PaymentSheetOutput;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionPamPaymentConfirmedBindingHelper {
    public static final int $stable = 0;

    @NotNull
    private final OrionDestination orionDestination;

    @Inject
    public OrionPamPaymentConfirmedBindingHelper(@NotNull OrionDestination orionDestination) {
        Intrinsics.checkNotNullParameter(orionDestination, "orionDestination");
        this.orionDestination = orionDestination;
    }

    @NotNull
    public final OrionPamPaymentConfirmedNavData getPaymentConfirmedNavData(@NotNull PaymentSheetOutput paymentData) {
        OrionPamPaymentConfirmedNavData.PriceDetails dLRPriceDetails;
        Intrinsics.checkNotNullParameter(paymentData, "paymentData");
        paymentData.getBookingInformation();
        OrionPamPaymentConfirmedNavData.OrderDetails orderDetails = new OrionPamPaymentConfirmedNavData.OrderDetails(paymentData.getGuestInformation().getEmail(), paymentData.getOrderInformation().getId(), paymentData.getOrderInformation().getOrderDateTime());
        OrionPamPaymentConfirmedNavData.ContactDetails contactDetails = new OrionPamPaymentConfirmedNavData.ContactDetails(paymentData.getGuestInformation().getEmail(), paymentData.getGuestInformation().getPhoneNumber());
        if (this.orionDestination == OrionDestination.WDW) {
            dLRPriceDetails = new OrionPamPaymentConfirmedNavData.PriceDetails.WDWPriceDetails(paymentData.getOrderInformation().getTotal().getDisplayValue(), paymentData.getOrderInformation().getSubtotal().getDisplayValue(), paymentData.getOrderInformation().getTaxesDue().getDisplayValue());
        } else {
            dLRPriceDetails = new OrionPamPaymentConfirmedNavData.PriceDetails.DLRPriceDetails(paymentData.getOrderInformation().getTotal().getDisplayValue(), paymentData.getOrderInformation().getSubtotal().getDisplayValue());
        }
        OrionPamPaymentConfirmedNavData.PaymentDetails paymentDetails = new OrionPamPaymentConfirmedNavData.PaymentDetails(paymentData.getOrderInformation().getTotal().getDisplayValue(), new OrionPamPaymentConfirmedNavData.CardDetails(paymentData.getCardInformation().getCardAsset(), paymentData.getCardInformation().getCardInformation(), paymentData.getCardInformation().getCardIssuer()), paymentData.getAuthorizationCode(), paymentData.getConfirmationCode());
        return new OrionPamPaymentConfirmedNavData(orderDetails, new PlanningOrderDomainModel(paymentData.getOrderInformation().getId(), CollectionsKt.emptyList(), paymentData.getOrderInformation().getSubtotal().getRawValue(), paymentData.getOrderInformation().getTaxesDue().getRawValue(), paymentData.getOrderInformation().getTotal().getRawValue()), contactDetails, dLRPriceDetails, CollectionsKt.listOf(paymentDetails), OrionPamPaymentConfirmedNavData.PurchaseType.PAM, "", false, null, null, 768, null);
    }
}
