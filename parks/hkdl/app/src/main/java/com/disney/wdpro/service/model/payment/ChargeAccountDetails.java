package com.disney.wdpro.service.model.payment;

import com.disney.wdpro.profile_ui.AnalyticsConstants;
import com.disney.wdpro.service.business.APIConstants;
import com.google.common.collect.u0;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmField;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Deprecated(message = "This class should no longer beused, since payment method functionality has moved to Wallet UI.")
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/service/model/payment/ChargeAccountDetails;", "", "<init>", "()V", "paymentmethodInfo", "", "Lcom/disney/wdpro/service/model/payment/ChargeAccountDetails$PaymentMethodInfo;", "getPaymentmethodInfo", "()Ljava/util/List;", "asPaymentAccountsResult", "Lcom/disney/wdpro/service/model/payment/PaymentAccountsResult;", "getAsPaymentAccountsResult", "()Lcom/disney/wdpro/service/model/payment/PaymentAccountsResult;", "PaymentMethodInfo", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ChargeAccountDetails {
    private final List<PaymentMethodInfo> paymentmethodInfo;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001a\u0010\f\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u0014\u0010\u000f\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0011\u001a\u00020\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/service/model/payment/ChargeAccountDetails$PaymentMethodInfo;", "", "<init>", "()V", "isSubAccountPaymentMethod", "", "()Z", "setSubAccountPaymentMethod", "(Z)V", "chargingPriviligesIndicator", "getChargingPriviligesIndicator", "setChargingPriviligesIndicator", "active", "getActive", "setActive", "paymentMethodName", "", "paymentMethodId", "", "paymentMethodEndDate", "getPaymentMethodEndDate", "()Ljava/lang/String;", "setPaymentMethodEndDate", "(Ljava/lang/String;)V", "paymentMethodtypeName", "cardTO", "Lcom/disney/wdpro/service/model/payment/ChargeAccountDetails$PaymentMethodInfo$CardTo;", "CardTo", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @Deprecated(message = "This class should no longer beused, since payment method functionality has moved to Wallet UI.")
    public static final class PaymentMethodInfo {
        private boolean active;

        @JvmField
        public CardTo cardTO;
        private boolean chargingPriviligesIndicator;
        private boolean isSubAccountPaymentMethod;
        private String paymentMethodEndDate;

        @JvmField
        public int paymentMethodId;

        @JvmField
        public String paymentMethodName;

        @JvmField
        public String paymentMethodtypeName;

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0017\u0018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0010\"\u0004\b\u0016\u0010\u0012¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/service/model/payment/ChargeAccountDetails$PaymentMethodInfo$CardTo;", "", "<init>", "()V", "creditCardNumber", "", "cardAuthorizationInfo", "Lcom/disney/wdpro/service/model/payment/ChargeAccountDetails$PaymentMethodInfo$CardTo$CardAuthorizationInfo;", APIConstants.JsonKeys.ADDRESS, "Lcom/disney/wdpro/service/model/payment/ChargeAccountDetails$PaymentMethodInfo$CardTo$Address;", "getAddress", "()Lcom/disney/wdpro/service/model/payment/ChargeAccountDetails$PaymentMethodInfo$CardTo$Address;", "setAddress", "(Lcom/disney/wdpro/service/model/payment/ChargeAccountDetails$PaymentMethodInfo$CardTo$Address;)V", "creditCardType", "getCreditCardType", "()Ljava/lang/String;", "setCreditCardType", "(Ljava/lang/String;)V", APIConstants.JsonKeys.NAME, "cardStatus", "getCardStatus", "setCardStatus", "CardAuthorizationInfo", "Address", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        @Deprecated(message = "This class should no longer beused, since payment method functionality has moved to Wallet UI.")
        public static final class CardTo {
            private Address address;

            @JvmField
            public CardAuthorizationInfo cardAuthorizationInfo;
            private String cardStatus;

            @JvmField
            public String creditCardNumber;
            private String creditCardType;

            @JvmField
            public String name;

            @Deprecated(message = "This class should no longer beused, since payment method functionality has moved to Wallet UI.")
            @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\t¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/service/model/payment/ChargeAccountDetails$PaymentMethodInfo$CardTo$Address;", "", "<init>", "()V", "state", "", "getState", "()Ljava/lang/String;", "setState", "(Ljava/lang/String;)V", "addressLineOne", "getAddressLineOne", "setAddressLineOne", "addressLineTwo", "getAddressLineTwo", "setAddressLineTwo", APIConstants.UrlParams.CITY, "getCity", "setCity", AnalyticsConstants.ACTION_COUNTRY, "getCountry", "setCountry", "postalCode", "getPostalCode", "setPostalCode", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final class Address {
                private String addressLineOne;
                private String addressLineTwo;
                private String city;
                private String country;
                private String postalCode;
                private String state;

                public final String getAddressLineOne() {
                    return this.addressLineOne;
                }

                public final String getAddressLineTwo() {
                    return this.addressLineTwo;
                }

                public final String getCity() {
                    return this.city;
                }

                public final String getCountry() {
                    return this.country;
                }

                public final String getPostalCode() {
                    return this.postalCode;
                }

                public final String getState() {
                    return this.state;
                }

                public final void setAddressLineOne(String str) {
                    this.addressLineOne = str;
                }

                public final void setAddressLineTwo(String str) {
                    this.addressLineTwo = str;
                }

                public final void setCity(String str) {
                    this.city = str;
                }

                public final void setCountry(String str) {
                    this.country = str;
                }

                public final void setPostalCode(String str) {
                    this.postalCode = str;
                }

                public final void setState(String str) {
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
                public String retrievalReferenceNumber;

                @JvmField
                public String retrievalReferenceNumberKey;
            }

            public final Address getAddress() {
                return this.address;
            }

            public final String getCardStatus() {
                return this.cardStatus;
            }

            public final String getCreditCardType() {
                return this.creditCardType;
            }

            public final void setAddress(Address address) {
                this.address = address;
            }

            public final void setCardStatus(String str) {
                this.cardStatus = str;
            }

            public final void setCreditCardType(String str) {
                this.creditCardType = str;
            }
        }

        public final boolean getActive() {
            return this.active;
        }

        public final boolean getChargingPriviligesIndicator() {
            return this.chargingPriviligesIndicator;
        }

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

        public final void setPaymentMethodEndDate(String str) {
            this.paymentMethodEndDate = str;
        }

        public final void setSubAccountPaymentMethod(boolean z) {
            this.isSubAccountPaymentMethod = z;
        }
    }

    public final PaymentAccountsResult getAsPaymentAccountsResult() {
        return new PaymentAccountsResult(u0.k(new PaymentAccount[]{new PaymentAccount(this)}));
    }

    public final List<PaymentMethodInfo> getPaymentmethodInfo() {
        return this.paymentmethodInfo;
    }
}
