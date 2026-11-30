package com.disney.wdpro.service.model.payment;

import com.disney.wdpro.service.business.PaymentApiClientImpl;
import com.disney.wdpro.service.model.Card;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Deprecated(message = "This class should no longer be used, since payment method functionality has moved to Wallet UI.")
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0013B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0010\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0002\u0010\u0006J\u000e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0007R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\b\u0018\u00010\fR\u00020\u0000X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\u00020\u000e8\u0006X\u0087D¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000f¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/service/model/payment/PaymentAccount;", "Ljava/io/Serializable;", "<init>", "()V", "accountDetails", "Lcom/disney/wdpro/service/model/payment/ChargeAccountDetails;", "(Lcom/disney/wdpro/service/model/payment/ChargeAccountDetails;)V", PaymentApiClientImpl.PARAMETER_CHARGE_ACCOUNT_ID, "", "getChargeAccountId", "()Ljava/lang/String;", "chargeMethods", "Lcom/disney/wdpro/service/model/payment/PaymentAccount$ChargeMethod;", "isPinSet", "", "()Z", "getChargeMethods", "", "Lcom/disney/wdpro/service/model/payment/CardPaymentMethod;", "ChargeMethod", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PaymentAccount implements Serializable {

    @Nullable
    private final String chargeAccountId;

    @Nullable
    private ChargeMethod chargeMethods;

    @SerializedName("pinNumber")
    private final boolean isPinSet;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/service/model/payment/PaymentAccount$ChargeMethod;", "Ljava/io/Serializable;", "<init>", "(Lcom/disney/wdpro/service/model/payment/PaymentAccount;)V", "cards", "", "Lcom/disney/wdpro/service/model/payment/CardPaymentMethod;", "getCards", "()Ljava/util/List;", "setCards", "(Ljava/util/List;)V", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private final class ChargeMethod implements Serializable {

        @Nullable
        private List<CardPaymentMethod> cards;

        public ChargeMethod() {
        }

        @Nullable
        public final List<CardPaymentMethod> getCards() {
            return this.cards;
        }

        public final void setCards(@Nullable List<CardPaymentMethod> list) {
            this.cards = list;
        }
    }

    public PaymentAccount() {
    }

    @Nullable
    public final String getChargeAccountId() {
        return this.chargeAccountId;
    }

    @Deprecated(message = "This function should no longer be used, since payment method functionality has moved to Wallet UI.")
    @NotNull
    public final List<CardPaymentMethod> getChargeMethods() {
        List<CardPaymentMethod> cards;
        ChargeMethod chargeMethod = this.chargeMethods;
        return (chargeMethod == null || (cards = chargeMethod.getCards()) == null) ? CollectionsKt.emptyList() : cards;
    }

    /* JADX INFO: renamed from: isPinSet, reason: from getter */
    public final boolean getIsPinSet() {
        return this.isPinSet;
    }

    public PaymentAccount(@NotNull ChargeAccountDetails chargeAccountDetails) {
        Intrinsics.checkNotNullParameter(chargeAccountDetails, "accountDetails");
        List<ChargeAccountDetails.PaymentMethodInfo> paymentmethodInfo = chargeAccountDetails.getPaymentmethodInfo();
        List<ChargeAccountDetails.PaymentMethodInfo> list = paymentmethodInfo;
        if (list == null || list.isEmpty()) {
            return;
        }
        ChargeAccountDetails.PaymentMethodInfo paymentMethodInfo = paymentmethodInfo.get(0);
        ChargeAccountDetails.PaymentMethodInfo.CardTo cardTo = paymentMethodInfo.cardTO;
        Intrinsics.checkNotNull(cardTo);
        String str = cardTo.name;
        String str2 = cardTo.creditCardNumber;
        ChargeAccountDetails.PaymentMethodInfo.CardTo.CardAuthorizationInfo cardAuthorizationInfo = cardTo.cardAuthorizationInfo;
        Intrinsics.checkNotNull(cardAuthorizationInfo);
        String strValueOf = String.valueOf(cardAuthorizationInfo.expirationMonth);
        ChargeAccountDetails.PaymentMethodInfo.CardTo.CardAuthorizationInfo cardAuthorizationInfo2 = cardTo.cardAuthorizationInfo;
        Intrinsics.checkNotNull(cardAuthorizationInfo2);
        Card card = new Card(str, null, null, str2, strValueOf, String.valueOf(cardAuthorizationInfo2.expirationYear), paymentMethodInfo.paymentMethodtypeName, paymentMethodInfo.paymentMethodName);
        String strValueOf2 = String.valueOf(paymentMethodInfo.paymentMethodId);
        ChargeAccountDetails.PaymentMethodInfo.CardTo.CardAuthorizationInfo cardAuthorizationInfo3 = cardTo.cardAuthorizationInfo;
        Intrinsics.checkNotNull(cardAuthorizationInfo3);
        String str3 = cardAuthorizationInfo3.retrievalReferenceNumberKey;
        Intrinsics.checkNotNull(str3);
        ChargeAccountDetails.PaymentMethodInfo.CardTo.CardAuthorizationInfo cardAuthorizationInfo4 = cardTo.cardAuthorizationInfo;
        Intrinsics.checkNotNull(cardAuthorizationInfo4);
        String str4 = cardAuthorizationInfo4.retrievalReferenceNumber;
        Intrinsics.checkNotNull(str4);
        CardPaymentMethod cardPaymentMethod = new CardPaymentMethod(card, strValueOf2, str3, str4);
        ChargeMethod chargeMethod = new ChargeMethod();
        chargeMethod.setCards(CollectionsKt.listOf(cardPaymentMethod));
        this.chargeMethods = chargeMethod;
    }
}
