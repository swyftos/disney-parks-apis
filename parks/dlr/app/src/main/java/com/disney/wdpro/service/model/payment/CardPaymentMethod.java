package com.disney.wdpro.service.model.payment;

import com.disney.wdpro.service.business.APIConstants;
import com.disney.wdpro.service.model.BillingAddress;
import com.disney.wdpro.service.model.Card;
import com.disney.wdpro.service.util.CreditCardUtils;
import com.disney.wdpro.service.utils.Constants;
import java.io.Serializable;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Deprecated(message = "This class should no longer be used, since payment method functionality has moved to Wallet UI.")
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001&B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\"\u001a\u00020#2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\"\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0015\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b$\u0010%¨\u0006'"}, d2 = {"Lcom/disney/wdpro/service/model/payment/CardPaymentMethod;", "Ljava/io/Serializable;", "card", "Lcom/disney/wdpro/service/model/Card;", "paymentMethodId", "", "retrievalReferenceKey", "retrievalReferenceNumber", "<init>", "(Lcom/disney/wdpro/service/model/Card;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "cardStatus", "getCardStatus", "()Ljava/lang/String;", "active", "getActive", "getPaymentMethodId", Constants.VALUE, "Lcom/disney/wdpro/service/util/CreditCardUtils$BrandName;", "brandName", "getBrandName", "()Lcom/disney/wdpro/service/util/CreditCardUtils$BrandName;", "paymentReference", "Lcom/disney/wdpro/service/model/payment/PaymentReference;", "getPaymentReference", "()Lcom/disney/wdpro/service/model/payment/PaymentReference;", "paymentMethodType", "paymentMethod", "expirationMonth", APIConstants.JsonKeys.NAME, "creditCardNumber", "expirationYear", "cvv2", APIConstants.JsonKeys.ADDRESS, "Lcom/disney/wdpro/service/model/payment/CardPaymentMethod$Address;", "fromCard", "", "getCard", "()Lcom/disney/wdpro/service/model/Card;", "Address", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CardPaymentMethod implements Serializable {

    @Nullable
    private final String active;

    @Nullable
    private Address address;

    @Nullable
    private CreditCardUtils.BrandName brandName;

    @Nullable
    private final String cardStatus;

    @Nullable
    private String creditCardNumber;

    @Nullable
    private String cvv2;

    @Nullable
    private String expirationMonth;

    @Nullable
    private String expirationYear;

    @Nullable
    private String name;

    @Nullable
    private String paymentMethod;

    @NotNull
    private final String paymentMethodId;

    @Nullable
    private String paymentMethodType;

    @Nullable
    private final String retrievalReferenceKey;

    @Nullable
    private final String retrievalReferenceNumber;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0019\u001a\u00020\u00002\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0007J\b\u0010\u001c\u001a\u00020\u001bH\u0007R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\t¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/service/model/payment/CardPaymentMethod$Address;", "Ljava/io/Serializable;", "<init>", "()V", "state", "", "getState", "()Ljava/lang/String;", "setState", "(Ljava/lang/String;)V", "postalCode", "getPostalCode", "setPostalCode", "addressLine1", "getAddressLine1", "setAddressLine1", "addressLine2", "getAddressLine2", "setAddressLine2", "country", "getCountry", "setCountry", APIConstants.UrlParams.CITY, "getCity", "setCity", "fromBillingAddress", APIConstants.JsonKeys.ADDRESS, "Lcom/disney/wdpro/service/model/BillingAddress;", "toBillingAddress", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Address implements Serializable {

        @Nullable
        private String addressLine1;

        @Nullable
        private String addressLine2;

        @Nullable
        private String city;

        @Nullable
        private String country;

        @Nullable
        private String postalCode;

        @Nullable
        private String state;

        @Deprecated(message = "This function should no longer be used, since payment method functionality has moved to Wallet UI.")
        @NotNull
        public final Address fromBillingAddress(@Nullable BillingAddress address) {
            if (address != null) {
                this.state = address.getStateOrProvince();
                this.postalCode = address.getPostalCode();
                this.addressLine1 = address.getLine1();
                this.addressLine2 = address.getAddressLine2();
                this.country = address.getCountry();
                this.city = address.getCity();
            }
            return this;
        }

        @Nullable
        public final String getAddressLine1() {
            return this.addressLine1;
        }

        @Nullable
        public final String getAddressLine2() {
            return this.addressLine2;
        }

        @Nullable
        public final String getCity() {
            return this.city;
        }

        @Nullable
        public final String getCountry() {
            return this.country;
        }

        @Nullable
        public final String getPostalCode() {
            return this.postalCode;
        }

        @Nullable
        public final String getState() {
            return this.state;
        }

        public final void setAddressLine1(@Nullable String str) {
            this.addressLine1 = str;
        }

        public final void setAddressLine2(@Nullable String str) {
            this.addressLine2 = str;
        }

        public final void setCity(@Nullable String str) {
            this.city = str;
        }

        public final void setCountry(@Nullable String str) {
            this.country = str;
        }

        public final void setPostalCode(@Nullable String str) {
            this.postalCode = str;
        }

        public final void setState(@Nullable String str) {
            this.state = str;
        }

        @Deprecated(message = "This function should no longer be used, since payment method functionality has moved to Wallet UI.")
        @NotNull
        public final BillingAddress toBillingAddress() {
            BillingAddress.BillingAddressBuilder billingAddressBuilder = new BillingAddress.BillingAddressBuilder();
            billingAddressBuilder.setCountry(this.country);
            billingAddressBuilder.setCity(this.city);
            billingAddressBuilder.setStateOrProvince(this.state);
            billingAddressBuilder.setPostalCode(this.postalCode);
            billingAddressBuilder.setAddressLine1(this.addressLine1);
            billingAddressBuilder.setAddressLine2(this.addressLine2);
            return new BillingAddress(billingAddressBuilder);
        }
    }

    public CardPaymentMethod(@NotNull Card card, @NotNull String str, @Nullable String str2, @Nullable String str3) {
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(str, "paymentMethodId");
        this.paymentMethodId = str;
        this.retrievalReferenceKey = str2;
        this.retrievalReferenceNumber = str3;
        fromCard(card);
    }

    private final void fromCard(Card card) {
        this.paymentMethodType = card.getPaymentMethodType();
        this.name = card.getCardholderName();
        this.creditCardNumber = card.getCardNumberMasked();
        this.expirationYear = card.getExpirationYear();
        this.expirationMonth = card.getExpirationMonth();
        this.address = new Address().fromBillingAddress(card.getBillingAddress());
        this.paymentMethod = card.getCardType();
        this.cvv2 = card.getCvv2();
        this.brandName = card.getBrandName();
    }

    @Nullable
    public final String getActive() {
        return this.active;
    }

    @Nullable
    public final CreditCardUtils.BrandName getBrandName() {
        return this.brandName;
    }

    @NotNull
    public final Card getCard() {
        Card.CardBuilder cardBuilderBuilder = Card.INSTANCE.builder();
        cardBuilderBuilder.setCardholderName(this.name);
        Address address = this.address;
        Intrinsics.checkNotNull(address);
        cardBuilderBuilder.setBillingAddress(address.toBillingAddress());
        cardBuilderBuilder.setCvv2(this.cvv2);
        cardBuilderBuilder.setCardNumber(this.creditCardNumber);
        cardBuilderBuilder.setExpirationMonth(this.expirationMonth);
        cardBuilderBuilder.setExpirationYear(this.expirationYear);
        cardBuilderBuilder.setPaymentMethodType(this.paymentMethodType);
        cardBuilderBuilder.setCardType(this.paymentMethod);
        cardBuilderBuilder.setBrandName(this.brandName);
        return cardBuilderBuilder.build();
    }

    @Nullable
    public final String getCardStatus() {
        return this.cardStatus;
    }

    @NotNull
    public final String getPaymentMethodId() {
        return this.paymentMethodId;
    }

    @NotNull
    public final PaymentReference getPaymentReference() {
        return new PaymentReference(this.retrievalReferenceNumber, this.retrievalReferenceKey);
    }
}
