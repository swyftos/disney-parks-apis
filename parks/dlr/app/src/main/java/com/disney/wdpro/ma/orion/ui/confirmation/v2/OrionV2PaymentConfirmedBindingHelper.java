package com.disney.wdpro.ma.orion.ui.confirmation.v2;

import com.disney.wdpro.ma.orion.domain.repositories.common.OrionDestination;
import com.disney.wdpro.ma.orion.payments.ui.navigation.Booking;
import com.disney.wdpro.ma.orion.payments.ui.navigation.PaymentSheetOutput;
import com.disney.wdpro.ma.orion.ui.confirmation.v2.config.OrionGeniePlusPaymentConfirmedV2NavData;
import com.disney.wdpro.ma.orion.ui.payments_modal.v2.OrionV2UiPaymentsBottomSheetActivity;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/OrionV2PaymentConfirmedBindingHelper;", "", "orionDestination", "Lcom/disney/wdpro/ma/orion/domain/repositories/common/OrionDestination;", "<init>", "(Lcom/disney/wdpro/ma/orion/domain/repositories/common/OrionDestination;)V", "getPaymentConfirmedNavData", "Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/config/OrionGeniePlusPaymentConfirmedV2NavData;", "paymentData", "Lcom/disney/wdpro/ma/orion/payments/ui/navigation/PaymentSheetOutput;", "passThroughData", "Lcom/disney/wdpro/ma/orion/ui/payments_modal/v2/OrionV2UiPaymentsBottomSheetActivity$ReviewSelectionPassThroughDataV2;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionV2PaymentConfirmedBindingHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionV2PaymentConfirmedBindingHelper.kt\ncom/disney/wdpro/ma/orion/ui/confirmation/v2/OrionV2PaymentConfirmedBindingHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,90:1\n1563#2:91\n1634#2,3:92\n*S KotlinDebug\n*F\n+ 1 OrionV2PaymentConfirmedBindingHelper.kt\ncom/disney/wdpro/ma/orion/ui/confirmation/v2/OrionV2PaymentConfirmedBindingHelper\n*L\n31#1:91\n31#1:92,3\n*E\n"})
public final class OrionV2PaymentConfirmedBindingHelper {
    public static final int $stable = 0;

    @NotNull
    private final OrionDestination orionDestination;

    @Inject
    public OrionV2PaymentConfirmedBindingHelper(@NotNull OrionDestination orionDestination) {
        Intrinsics.checkNotNullParameter(orionDestination, "orionDestination");
        this.orionDestination = orionDestination;
    }

    @NotNull
    public final OrionGeniePlusPaymentConfirmedV2NavData getPaymentConfirmedNavData(@NotNull PaymentSheetOutput paymentData, @NotNull OrionV2UiPaymentsBottomSheetActivity.ReviewSelectionPassThroughDataV2 passThroughData) {
        List<OrionGeniePlusPaymentConfirmedV2NavData.PurchasedProductDetails> productDetails;
        boolean z;
        Intrinsics.checkNotNullParameter(paymentData, "paymentData");
        Intrinsics.checkNotNullParameter(passThroughData, "passThroughData");
        Booking.GenieBooking bookingInformation = paymentData.getBookingInformation();
        if (bookingInformation instanceof Booking.GenieBooking) {
            List<OrionGeniePlusPaymentConfirmedV2NavData.PurchasedProductDetails> productDetails2 = passThroughData.getProductDetails();
            productDetails = new ArrayList<>(CollectionsKt.collectionSizeOrDefault(productDetails2, 10));
            for (OrionGeniePlusPaymentConfirmedV2NavData.PurchasedProductDetails purchasedProductDetails : productDetails2) {
                Intrinsics.checkNotNull(purchasedProductDetails, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.ui.confirmation.v2.config.OrionGeniePlusPaymentConfirmedV2NavData.PurchasedProductDetails.GeniePlusProduct");
                productDetails.add(OrionGeniePlusPaymentConfirmedV2NavData.PurchasedProductDetails.GeniePlusProduct.copy$default((OrionGeniePlusPaymentConfirmedV2NavData.PurchasedProductDetails.GeniePlusProduct) purchasedProductDetails, null, null, null, bookingInformation.getParkId(), null, 23, null));
            }
            z = true;
        } else {
            productDetails = passThroughData.getProductDetails();
            z = false;
        }
        List<OrionGeniePlusPaymentConfirmedV2NavData.PurchasedProductDetails> list = productDetails;
        return new OrionGeniePlusPaymentConfirmedV2NavData(new OrionGeniePlusPaymentConfirmedV2NavData.OrderDetails(paymentData.getGuestInformation().getEmail(), paymentData.getOrderInformation().getId(), paymentData.getOrderInformation().getOrderDateTime()), list, passThroughData.getGeniePlusOrderDetails(), new OrionGeniePlusPaymentConfirmedV2NavData.ContactDetails(paymentData.getGuestInformation().getEmail(), paymentData.getGuestInformation().getPhoneNumber()), this.orionDestination == OrionDestination.WDW ? new OrionGeniePlusPaymentConfirmedV2NavData.PriceDetails.WDWPriceDetails(paymentData.getOrderInformation().getTotal().getDisplayValue(), paymentData.getOrderInformation().getSubtotal().getDisplayValue(), paymentData.getOrderInformation().getTaxesDue().getDisplayValue()) : new OrionGeniePlusPaymentConfirmedV2NavData.PriceDetails.DLRPriceDetails(paymentData.getOrderInformation().getTotal().getDisplayValue(), paymentData.getOrderInformation().getSubtotal().getDisplayValue()), new OrionGeniePlusPaymentConfirmedV2NavData.PaymentDetails(paymentData.getOrderInformation().getTotal().getDisplayValue(), new OrionGeniePlusPaymentConfirmedV2NavData.CardDetails(paymentData.getCardInformation().getCardAsset(), paymentData.getCardInformation().getCardInformation(), paymentData.getCardInformation().getCardIssuer()), paymentData.getAuthorizationCode(), paymentData.getConfirmationCode()), z ? OrionGeniePlusPaymentConfirmedV2NavData.PurchaseType.GENIE_PLUS : OrionGeniePlusPaymentConfirmedV2NavData.PurchaseType.LIGHTNING_LANE, passThroughData.getCompletionDeeplink());
    }
}
