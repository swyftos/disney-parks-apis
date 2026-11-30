package com.disney.wdpro.eservices_ui.olci.utils;

import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.Card;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.SettlementMethodsCardAddress;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.SettlementMethodsCardExpiration;
import com.disney.wdpro.payments.models.Address;
import com.disney.wdpro.paymentsui.model.BasicCardDetails;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/utils/CCUtils;", "", "<init>", "()V", "convertBasicCardDetails", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/Card;", "cardDetails", "Lcom/disney/wdpro/paymentsui/model/BasicCardDetails;", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CCUtils {
    public static final int $stable = 0;

    @NotNull
    public static final CCUtils INSTANCE = new CCUtils();

    private CCUtils() {
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0066  */
    @JvmStatic
    @Nullable
    public static final Card convertBasicCardDetails(@Nullable BasicCardDetails cardDetails) {
        Integer numValueOf;
        Integer numValueOf2 = null;
        if (cardDetails == null) {
            return null;
        }
        Card card = new Card(null, null, null, null, null, null, null, null, null, null, 0L, null, null, null, null, null, null, false, 262143, null);
        card.setPaymentMethodId(Long.valueOf(cardDetails.getMaskedCardNumber().hashCode()));
        card.setNumber(cardDetails.getMaskedCardNumber());
        card.setType(cardDetails.getCardType().name());
        String expirationDate = cardDetails.getExpirationDate();
        if (expirationDate != null) {
            String strSubstring = expirationDate.substring(0, 2);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            if (strSubstring != null) {
                numValueOf = Integer.valueOf(Integer.parseInt(strSubstring));
            } else {
                numValueOf = null;
            }
        } else {
            numValueOf = null;
        }
        String expirationDate2 = cardDetails.getExpirationDate();
        if (expirationDate2 != null) {
            String strSubstring2 = expirationDate2.substring(2);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            if (strSubstring2 != null) {
                numValueOf2 = Integer.valueOf(Integer.parseInt(strSubstring2));
            }
        }
        card.setExpiration(new SettlementMethodsCardExpiration(numValueOf, numValueOf2));
        card.setName(cardDetails.getCardHolderName());
        card.setBrandName(cardDetails.getCardProductName());
        card.setNameType(cardDetails.getCardProductName());
        card.setProcessed(true);
        Address billingAddress = cardDetails.getBillingAddress();
        if (billingAddress != null) {
            card.setAddress(new SettlementMethodsCardAddress(billingAddress.getAddressLine1(), billingAddress.getAddressLine2(), billingAddress.getCity(), billingAddress.getCountry(), billingAddress.getPostalCode(), billingAddress.getStateProvince()));
        }
        return card;
    }
}
