package com.disney.wdpro.service.model.payment;

import com.couchbase.lite.internal.BaseTLSIdentity;
import com.couchbase.lite.internal.core.C4Constants;
import com.google.common.collect.Lists;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmField;

/* JADX INFO: compiled from: ChargeAccountDetails.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Deprecated(message = "This class should no longer beused, since payment method functionality has moved to Wallet UI.")
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\fB\u0005¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/service/model/payment/ChargeAccountDetails;", "", "()V", "asPaymentAccountsResult", "Lcom/disney/wdpro/service/model/payment/PaymentAccountsResult;", "getAsPaymentAccountsResult", "()Lcom/disney/wdpro/service/model/payment/PaymentAccountsResult;", "paymentmethodInfo", "", "Lcom/disney/wdpro/service/model/payment/ChargeAccountDetails$PaymentMethodInfo;", "getPaymentmethodInfo", "()Ljava/util/List;", "PaymentMethodInfo", "profile-services_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class ChargeAccountDetails {
    private final List<PaymentMethodInfo> paymentmethodInfo;

    public final List<PaymentMethodInfo> getPaymentmethodInfo() {
        return this.paymentmethodInfo;
    }

    public final PaymentAccountsResult getAsPaymentAccountsResult() {
        return new PaymentAccountsResult(Lists.newArrayList(new PaymentAccount[]{new PaymentAccount(this)}));
    }

    /* JADX INFO: compiled from: ChargeAccountDetails.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001aB\u0005¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\u0006\"\u0004\b\r\u0010\bR\u001a\u0010\u000e\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0006\"\u0004\b\u000f\u0010\bR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0012\u0010\u0016\u001a\u00020\u00178\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/service/model/payment/ChargeAccountDetails$PaymentMethodInfo;", "", "()V", "active", "", "getActive", "()Z", "setActive", "(Z)V", "cardTO", "Lcom/disney/wdpro/service/model/payment/ChargeAccountDetails$PaymentMethodInfo$CardTo;", "chargingPriviligesIndicator", "getChargingPriviligesIndicator", "setChargingPriviligesIndicator", "isSubAccountPaymentMethod", "setSubAccountPaymentMethod", "paymentMethodEndDate", "", "getPaymentMethodEndDate", "()Ljava/lang/String;", "setPaymentMethodEndDate", "(Ljava/lang/String;)V", "paymentMethodId", "", "paymentMethodName", "paymentMethodtypeName", "CardTo", "profile-services_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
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

        /* JADX INFO: renamed from: isSubAccountPaymentMethod, reason: from getter */
        public final boolean getIsSubAccountPaymentMethod() {
            return this.isSubAccountPaymentMethod;
        }

        public final void setSubAccountPaymentMethod(boolean z) {
            this.isSubAccountPaymentMethod = z;
        }

        public final boolean getChargingPriviligesIndicator() {
            return this.chargingPriviligesIndicator;
        }

        public final void setChargingPriviligesIndicator(boolean z) {
            this.chargingPriviligesIndicator = z;
        }

        public final boolean getActive() {
            return this.active;
        }

        public final void setActive(boolean z) {
            this.active = z;
        }

        public final String getPaymentMethodEndDate() {
            return this.paymentMethodEndDate;
        }

        public final void setPaymentMethodEndDate(String str) {
            this.paymentMethodEndDate = str;
        }

        /* JADX INFO: compiled from: ChargeAccountDetails.kt */
        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0016\u0017B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0010R\u0014\u0010\u0015\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/service/model/payment/ChargeAccountDetails$PaymentMethodInfo$CardTo;", "", "()V", "address", "Lcom/disney/wdpro/service/model/payment/ChargeAccountDetails$PaymentMethodInfo$CardTo$Address;", "getAddress", "()Lcom/disney/wdpro/service/model/payment/ChargeAccountDetails$PaymentMethodInfo$CardTo$Address;", "setAddress", "(Lcom/disney/wdpro/service/model/payment/ChargeAccountDetails$PaymentMethodInfo$CardTo$Address;)V", "cardAuthorizationInfo", "Lcom/disney/wdpro/service/model/payment/ChargeAccountDetails$PaymentMethodInfo$CardTo$CardAuthorizationInfo;", "cardStatus", "", "getCardStatus", "()Ljava/lang/String;", "setCardStatus", "(Ljava/lang/String;)V", "creditCardNumber", "creditCardType", "getCreditCardType", "setCreditCardType", "name", "Address", "CardAuthorizationInfo", "profile-services_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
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

            /* JADX INFO: compiled from: ChargeAccountDetails.kt */
            @Deprecated(message = "This class should no longer beused, since payment method functionality has moved to Wallet UI.")
            @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u0012\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/service/model/payment/ChargeAccountDetails$PaymentMethodInfo$CardTo$CardAuthorizationInfo;", "", "()V", "expirationMonth", "", "expirationYear", "retrievalReferenceNumber", "", "retrievalReferenceNumberKey", "profile-services_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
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

            public final void setAddress(Address address) {
                this.address = address;
            }

            public final String getCreditCardType() {
                return this.creditCardType;
            }

            public final void setCreditCardType(String str) {
                this.creditCardType = str;
            }

            public final String getCardStatus() {
                return this.cardStatus;
            }

            public final void setCardStatus(String str) {
                this.cardStatus = str;
            }

            /* JADX INFO: compiled from: ChargeAccountDetails.kt */
            @Deprecated(message = "This class should no longer beused, since payment method functionality has moved to Wallet UI.")
            @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\b¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/service/model/payment/ChargeAccountDetails$PaymentMethodInfo$CardTo$Address;", "", "()V", "addressLineOne", "", "getAddressLineOne", "()Ljava/lang/String;", "setAddressLineOne", "(Ljava/lang/String;)V", "addressLineTwo", "getAddressLineTwo", "setAddressLineTwo", "city", "getCity", "setCity", "country", "getCountry", "setCountry", BaseTLSIdentity.CERT_ATTRIBUTE_POSTAL_CODE, "getPostalCode", "setPostalCode", "state", "getState", "setState", "profile-services_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
            public static final class Address {
                private String addressLineOne;
                private String addressLineTwo;
                private String city;
                private String country;
                private String postalCode;
                private String state;

                public final String getState() {
                    return this.state;
                }

                public final void setState(String str) {
                    this.state = str;
                }

                public final String getAddressLineOne() {
                    return this.addressLineOne;
                }

                public final void setAddressLineOne(String str) {
                    this.addressLineOne = str;
                }

                public final String getAddressLineTwo() {
                    return this.addressLineTwo;
                }

                public final void setAddressLineTwo(String str) {
                    this.addressLineTwo = str;
                }

                public final String getCity() {
                    return this.city;
                }

                public final void setCity(String str) {
                    this.city = str;
                }

                public final String getCountry() {
                    return this.country;
                }

                public final void setCountry(String str) {
                    this.country = str;
                }

                public final String getPostalCode() {
                    return this.postalCode;
                }

                public final void setPostalCode(String str) {
                    this.postalCode = str;
                }
            }
        }
    }
}
