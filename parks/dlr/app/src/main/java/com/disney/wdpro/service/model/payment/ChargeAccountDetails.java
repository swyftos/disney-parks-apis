package com.disney.wdpro.service.model.payment;

import com.disney.wdpro.service.business.APIConstants;
import com.google.common.collect.n1;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Deprecated(message = "This class should no longer beused, since payment method functionality has moved to Wallet UI.")
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/service/model/payment/ChargeAccountDetails;", "", "<init>", "()V", "paymentmethodInfo", "", "Lcom/disney/wdpro/service/model/payment/ChargeAccountDetails$PaymentMethodInfo;", "getPaymentmethodInfo", "()Ljava/util/List;", "asPaymentAccountsResult", "Lcom/disney/wdpro/service/model/payment/PaymentAccountsResult;", "getAsPaymentAccountsResult", "()Lcom/disney/wdpro/service/model/payment/PaymentAccountsResult;", "PaymentMethodInfo", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ChargeAccountDetails {

    @Nullable
    private final List<PaymentMethodInfo> paymentmethodInfo;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001a\u0010\f\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u0014\u0010\u000f\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0011\u001a\u00020\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/service/model/payment/ChargeAccountDetails$PaymentMethodInfo;", "", "<init>", "()V", "isSubAccountPaymentMethod", "", "()Z", "setSubAccountPaymentMethod", "(Z)V", "chargingPriviligesIndicator", "getChargingPriviligesIndicator", "setChargingPriviligesIndicator", "active", "getActive", "setActive", "paymentMethodName", "", "paymentMethodId", "", "paymentMethodEndDate", "getPaymentMethodEndDate", "()Ljava/lang/String;", "setPaymentMethodEndDate", "(Ljava/lang/String;)V", "paymentMethodtypeName", "cardTO", "Lcom/disney/wdpro/service/model/payment/ChargeAccountDetails$PaymentMethodInfo$CardTo;", "CardTo", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @Deprecated(message = "This class should no longer beused, since payment method functionality has moved to Wallet UI.")
    public static final class PaymentMethodInfo {
        private boolean active;

        @JvmField
        @Nullable
        public CardTo cardTO;
        private boolean chargingPriviligesIndicator;
        private boolean isSubAccountPaymentMethod;

        @Nullable
        private String paymentMethodEndDate;

        @JvmField
        public int paymentMethodId;

        @JvmField
        @Nullable
        public String paymentMethodName;

        @JvmField
        @Nullable
        public String paymentMethodtypeName;

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0017\u0018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0010\"\u0004\b\u0016\u0010\u0012¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/service/model/payment/ChargeAccountDetails$PaymentMethodInfo$CardTo;", "", "<init>", "()V", "creditCardNumber", "", "cardAuthorizationInfo", "Lcom/disney/wdpro/service/model/payment/ChargeAccountDetails$PaymentMethodInfo$CardTo$CardAuthorizationInfo;", APIConstants.JsonKeys.ADDRESS, "Lcom/disney/wdpro/service/model/payment/ChargeAccountDetails$PaymentMethodInfo$CardTo$Address;", "getAddress", "()Lcom/disney/wdpro/service/model/payment/ChargeAccountDetails$PaymentMethodInfo$CardTo$Address;", "setAddress", "(Lcom/disney/wdpro/service/model/payment/ChargeAccountDetails$PaymentMethodInfo$CardTo$Address;)V", "creditCardType", "getCreditCardType", "()Ljava/lang/String;", "setCreditCardType", "(Ljava/lang/String;)V", APIConstants.JsonKeys.NAME, "cardStatus", "getCardStatus", "setCardStatus", "CardAuthorizationInfo", "Address", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        @Deprecated(message = "This class should no longer beused, since payment method functionality has moved to Wallet UI.")
        public static final class CardTo {

            @Nullable
            private Address address;

            @JvmField
            @Nullable
            public CardAuthorizationInfo cardAuthorizationInfo;

            @Nullable
            private String cardStatus;

            @JvmField
            @Nullable
            public String creditCardNumber;

            @Nullable
            private String creditCardType;

            @JvmField
            @Nullable
            public String name;

            @Deprecated(message = "This class should no longer beused, since payment method functionality has moved to Wallet UI.")
            @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\t¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/service/model/payment/ChargeAccountDetails$PaymentMethodInfo$CardTo$Address;", "", "<init>", "()V", "state", "", "getState", "()Ljava/lang/String;", "setState", "(Ljava/lang/String;)V", "addressLineOne", "getAddressLineOne", "setAddressLineOne", "addressLineTwo", "getAddressLineTwo", "setAddressLineTwo", APIConstants.UrlParams.CITY, "getCity", "setCity", "country", "getCountry", "setCountry", "postalCode", "getPostalCode", "setPostalCode", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final class Address {

                @Nullable
                private String addressLineOne;

                @Nullable
                private String addressLineTwo;

                @Nullable
                private String city;

                @Nullable
                private String country;

                @Nullable
                private String postalCode;

                @Nullable
                private String state;

                @Nullable
                public final String getAddressLineOne() {
                    return this.addressLineOne;
                }

                @Nullable
                public final String getAddressLineTwo() {
                    return this.addressLineTwo;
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

                public final void setAddressLineOne(@Nullable String str) {
                    this.addressLineOne = str;
                }

                public final void setAddressLineTwo(@Nullable String str) {
                    this.addressLineTwo = str;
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
            }

            @Deprecated(message = "This class should no longer beused, since payment method functionality has moved to Wallet UI.")
            @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/service/model/payment/ChargeAccountDetails$PaymentMethodInfo$CardTo$CardAuthorizationInfo;", "", "<init>", "()V", "retrievalReferenceNumber", "", "expirationYear", "", "expirationMonth", "retrievalReferenceNumberKey", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final class CardAuthorizationInfo {

                @JvmField
                public int expirationMonth;

                @JvmField
                public int expirationYear;

                @JvmField
                @Nullable
                public String retrievalReferenceNumber;

                @JvmField
                @Nullable
                public String retrievalReferenceNumberKey;
            }

            @Nullable
            public final Address getAddress() {
                return this.address;
            }

            @Nullable
            public final String getCardStatus() {
                return this.cardStatus;
            }

            @Nullable
            public final String getCreditCardType() {
                return this.creditCardType;
            }

            public final void setAddress(@Nullable Address address) {
                this.address = address;
            }

            public final void setCardStatus(@Nullable String str) {
                this.cardStatus = str;
            }

            public final void setCreditCardType(@Nullable String str) {
                this.creditCardType = str;
            }
        }

        public final boolean getActive() {
            return this.active;
        }

        public final boolean getChargingPriviligesIndicator() {
            return this.chargingPriviligesIndicator;
        }

        @Nullable
        public final String getPaymentMethodEndDate() {
            return this.paymentMethodEndDate;
        }

        /* JADX INFO: renamed from: isSubAccountPaymentMethod, reason: from getter */
        public final boolean getIsSubAccountPaymentMethod() {
            return this.isSubAccountPaymentMethod;
        }

        public final void setActive(boolean z) {
            this.active = z;
        }

        public final void setChargingPriviligesIndicator(boolean z) {
            this.chargingPriviligesIndicator = z;
        }

        public final void setPaymentMethodEndDate(@Nullable String str) {
            this.paymentMethodEndDate = str;
        }

        public final void setSubAccountPaymentMethod(boolean z) {
            this.isSubAccountPaymentMethod = z;
        }
    }

    @NotNull
    public final PaymentAccountsResult getAsPaymentAccountsResult() {
        return new PaymentAccountsResult(n1.l(new PaymentAccount[]{new PaymentAccount(this)}));
    }

    @Nullable
    public final List<PaymentMethodInfo> getPaymentmethodInfo() {
        return this.paymentmethodInfo;
    }
}
