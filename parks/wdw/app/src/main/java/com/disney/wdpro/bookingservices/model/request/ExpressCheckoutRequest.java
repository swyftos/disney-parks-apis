package com.disney.wdpro.bookingservices.model.request;

import com.disney.wdpro.bookingservices.checkout.CheckoutConstants;
import com.disney.wdpro.bookingservices.model.annualpass.BillingDetails;
import com.disney.wdpro.dine.util.DineConstants;
import com.disney.wdpro.dine.util.DineCrashHelper;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes34.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001:\u0003+,-BU\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\"\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0007HÆ\u0003Je\u0010#\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0007HÆ\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010'HÖ\u0003J\t\u0010(\u001a\u00020)HÖ\u0001J\t\u0010*\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\"\u0010\f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u001b¨\u0006."}, d2 = {"Lcom/disney/wdpro/bookingservices/model/request/ExpressCheckoutRequest;", "Ljava/io/Serializable;", "bookingTermsAndConditions", "", "confirmationEmail", "geoLocationCountry", "guests", "", "Lcom/disney/wdpro/bookingservices/model/request/ExpressCheckoutRequest$Guest;", "payment", "Lcom/disney/wdpro/bookingservices/model/request/ExpressCheckoutRequest$Payment;", "paymentSessionToken", "billingDetails", "Lcom/disney/wdpro/bookingservices/model/annualpass/BillingDetails;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/disney/wdpro/bookingservices/model/request/ExpressCheckoutRequest$Payment;Ljava/lang/String;Ljava/util/List;)V", "getBookingTermsAndConditions", "()Ljava/lang/String;", "getConfirmationEmail", "getGeoLocationCountry", "getGuests", "()Ljava/util/List;", "getPayment", "()Lcom/disney/wdpro/bookingservices/model/request/ExpressCheckoutRequest$Payment;", "getPaymentSessionToken", "getBillingDetails", "setBillingDetails", "(Ljava/util/List;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "", "hashCode", "", "toString", "Payment", "Guest", "Address", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ExpressCheckoutRequest implements Serializable {

    @Nullable
    private List<BillingDetails> billingDetails;

    @Nullable
    private final String bookingTermsAndConditions;

    @NotNull
    private final String confirmationEmail;

    @NotNull
    private final String geoLocationCountry;

    @Nullable
    private final List<Guest> guests;

    @Nullable
    private final Payment payment;

    @Nullable
    private final String paymentSessionToken;

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001:\u0002!\"B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\tHÆ\u0003J;\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006#"}, d2 = {"Lcom/disney/wdpro/bookingservices/model/request/ExpressCheckoutRequest$Payment;", "Ljava/io/Serializable;", "amount", "", "billingEmail", "billingPhone", "Lcom/disney/wdpro/bookingservices/model/request/ExpressCheckoutRequest$Payment$BillingPhone;", "currency", "paymentReference", "Lcom/disney/wdpro/bookingservices/model/request/ExpressCheckoutRequest$Payment$PaymentReference;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/bookingservices/model/request/ExpressCheckoutRequest$Payment$BillingPhone;Ljava/lang/String;Lcom/disney/wdpro/bookingservices/model/request/ExpressCheckoutRequest$Payment$PaymentReference;)V", "getAmount", "()Ljava/lang/String;", "getBillingEmail", "getBillingPhone", "()Lcom/disney/wdpro/bookingservices/model/request/ExpressCheckoutRequest$Payment$BillingPhone;", "getCurrency", "getPaymentReference", "()Lcom/disney/wdpro/bookingservices/model/request/ExpressCheckoutRequest$Payment$PaymentReference;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "BillingPhone", "PaymentReference", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Payment implements Serializable {

        @NotNull
        private final String amount;

        @NotNull
        private final String billingEmail;

        @NotNull
        private final BillingPhone billingPhone;

        @NotNull
        private final String currency;

        @NotNull
        private final PaymentReference paymentReference;

        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/bookingservices/model/request/ExpressCheckoutRequest$Payment$BillingPhone;", "Ljava/io/Serializable;", "internationalPrefix", "", "number", "preferred", "", DineCrashHelper.DINE_RESERVATION_TYPE, "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "getInternationalPrefix", "()Ljava/lang/String;", "getNumber", "getPreferred", "()Z", "getType", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class BillingPhone implements Serializable {

            @Nullable
            private final String internationalPrefix;

            @NotNull
            private final String number;
            private final boolean preferred;

            @NotNull
            private final String type;

            public BillingPhone(@Nullable String str, @NotNull String str2, boolean z, @NotNull String str3) {
                Intrinsics.checkNotNullParameter(str2, "number");
                Intrinsics.checkNotNullParameter(str3, DineCrashHelper.DINE_RESERVATION_TYPE);
                this.internationalPrefix = str;
                this.number = str2;
                this.preferred = z;
                this.type = str3;
            }

            public static /* synthetic */ BillingPhone copy$default(BillingPhone billingPhone, String str, String str2, boolean z, String str3, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = billingPhone.internationalPrefix;
                }
                if ((i & 2) != 0) {
                    str2 = billingPhone.number;
                }
                if ((i & 4) != 0) {
                    z = billingPhone.preferred;
                }
                if ((i & 8) != 0) {
                    str3 = billingPhone.type;
                }
                return billingPhone.copy(str, str2, z, str3);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getInternationalPrefix() {
                return this.internationalPrefix;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getNumber() {
                return this.number;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final boolean getPreferred() {
                return this.preferred;
            }

            @NotNull
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getType() {
                return this.type;
            }

            @NotNull
            public final BillingPhone copy(@Nullable String internationalPrefix, @NotNull String number, boolean preferred, @NotNull String type) {
                Intrinsics.checkNotNullParameter(number, "number");
                Intrinsics.checkNotNullParameter(type, DineCrashHelper.DINE_RESERVATION_TYPE);
                return new BillingPhone(internationalPrefix, number, preferred, type);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof BillingPhone)) {
                    return false;
                }
                BillingPhone billingPhone = (BillingPhone) other;
                return Intrinsics.areEqual(this.internationalPrefix, billingPhone.internationalPrefix) && Intrinsics.areEqual(this.number, billingPhone.number) && this.preferred == billingPhone.preferred && Intrinsics.areEqual(this.type, billingPhone.type);
            }

            @Nullable
            public final String getInternationalPrefix() {
                return this.internationalPrefix;
            }

            @NotNull
            public final String getNumber() {
                return this.number;
            }

            public final boolean getPreferred() {
                return this.preferred;
            }

            @NotNull
            public final String getType() {
                return this.type;
            }

            public int hashCode() {
                String str = this.internationalPrefix;
                return ((((((str == null ? 0 : str.hashCode()) * 31) + this.number.hashCode()) * 31) + Boolean.hashCode(this.preferred)) * 31) + this.type.hashCode();
            }

            @NotNull
            public String toString() {
                return "BillingPhone(internationalPrefix=" + this.internationalPrefix + ", number=" + this.number + ", preferred=" + this.preferred + ", type=" + this.type + ")";
            }
        }

        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001+BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0007HÆ\u0003J\t\u0010 \u001a\u00020\u0007HÆ\u0003J\t\u0010!\u001a\u00020\u0007HÆ\u0003J\t\u0010\"\u001a\u00020\u0007HÆ\u0003J\t\u0010#\u001a\u00020\rHÆ\u0003JY\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0013\u0010%\u001a\u00020\r2\b\u0010&\u001a\u0004\u0018\u00010'HÖ\u0003J\t\u0010(\u001a\u00020)HÖ\u0001J\t\u0010*\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0011\u0010\u000b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006,"}, d2 = {"Lcom/disney/wdpro/bookingservices/model/request/ExpressCheckoutRequest$Payment$PaymentReference;", "Ljava/io/Serializable;", "billingAddress", "Lcom/disney/wdpro/bookingservices/model/request/ExpressCheckoutRequest$Address;", "billingName", "Lcom/disney/wdpro/bookingservices/model/request/ExpressCheckoutRequest$Payment$PaymentReference$BillingName;", "cardSubType", "", "cardholderName", "cvv2", DineConstants.DEEP_LINK_PARAMETER_ID, "key", "paymentCardScan", "", "<init>", "(Lcom/disney/wdpro/bookingservices/model/request/ExpressCheckoutRequest$Address;Lcom/disney/wdpro/bookingservices/model/request/ExpressCheckoutRequest$Payment$PaymentReference$BillingName;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getBillingAddress", "()Lcom/disney/wdpro/bookingservices/model/request/ExpressCheckoutRequest$Address;", "getBillingName", "()Lcom/disney/wdpro/bookingservices/model/request/ExpressCheckoutRequest$Payment$PaymentReference$BillingName;", "getCardSubType", "()Ljava/lang/String;", "getCardholderName", "getCvv2", "getId", "getKey", "getPaymentCardScan", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "", "hashCode", "", "toString", "BillingName", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class PaymentReference implements Serializable {

            @NotNull
            private final Address billingAddress;

            @NotNull
            private final BillingName billingName;

            @NotNull
            private final String cardSubType;

            @NotNull
            private final String cardholderName;

            @NotNull
            private final String cvv2;

            @NotNull
            private final String id;

            @NotNull
            private final String key;
            private final boolean paymentCardScan;

            @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J)\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/bookingservices/model/request/ExpressCheckoutRequest$Payment$PaymentReference$BillingName;", "", "firstName", "", "lastName", "title", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getFirstName", "()Ljava/lang/String;", "getLastName", "getTitle", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class BillingName {

                @NotNull
                private final String firstName;

                @NotNull
                private final String lastName;

                @Nullable
                private final String title;

                public BillingName(@NotNull String str, @NotNull String str2, @Nullable String str3) {
                    Intrinsics.checkNotNullParameter(str, "firstName");
                    Intrinsics.checkNotNullParameter(str2, "lastName");
                    this.firstName = str;
                    this.lastName = str2;
                    this.title = str3;
                }

                public static /* synthetic */ BillingName copy$default(BillingName billingName, String str, String str2, String str3, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = billingName.firstName;
                    }
                    if ((i & 2) != 0) {
                        str2 = billingName.lastName;
                    }
                    if ((i & 4) != 0) {
                        str3 = billingName.title;
                    }
                    return billingName.copy(str, str2, str3);
                }

                @NotNull
                /* JADX INFO: renamed from: component1, reason: from getter */
                public final String getFirstName() {
                    return this.firstName;
                }

                @NotNull
                /* JADX INFO: renamed from: component2, reason: from getter */
                public final String getLastName() {
                    return this.lastName;
                }

                @Nullable
                /* JADX INFO: renamed from: component3, reason: from getter */
                public final String getTitle() {
                    return this.title;
                }

                @NotNull
                public final BillingName copy(@NotNull String firstName, @NotNull String lastName, @Nullable String title) {
                    Intrinsics.checkNotNullParameter(firstName, "firstName");
                    Intrinsics.checkNotNullParameter(lastName, "lastName");
                    return new BillingName(firstName, lastName, title);
                }

                public boolean equals(@Nullable Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof BillingName)) {
                        return false;
                    }
                    BillingName billingName = (BillingName) other;
                    return Intrinsics.areEqual(this.firstName, billingName.firstName) && Intrinsics.areEqual(this.lastName, billingName.lastName) && Intrinsics.areEqual(this.title, billingName.title);
                }

                @NotNull
                public final String getFirstName() {
                    return this.firstName;
                }

                @NotNull
                public final String getLastName() {
                    return this.lastName;
                }

                @Nullable
                public final String getTitle() {
                    return this.title;
                }

                public int hashCode() {
                    int iHashCode = ((this.firstName.hashCode() * 31) + this.lastName.hashCode()) * 31;
                    String str = this.title;
                    return iHashCode + (str == null ? 0 : str.hashCode());
                }

                @NotNull
                public String toString() {
                    return "BillingName(firstName=" + this.firstName + ", lastName=" + this.lastName + ", title=" + this.title + ")";
                }
            }

            public PaymentReference(@NotNull Address address, @NotNull BillingName billingName, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, boolean z) {
                Intrinsics.checkNotNullParameter(address, "billingAddress");
                Intrinsics.checkNotNullParameter(billingName, "billingName");
                Intrinsics.checkNotNullParameter(str, "cardSubType");
                Intrinsics.checkNotNullParameter(str2, "cardholderName");
                Intrinsics.checkNotNullParameter(str3, "cvv2");
                Intrinsics.checkNotNullParameter(str4, DineConstants.DEEP_LINK_PARAMETER_ID);
                Intrinsics.checkNotNullParameter(str5, "key");
                this.billingAddress = address;
                this.billingName = billingName;
                this.cardSubType = str;
                this.cardholderName = str2;
                this.cvv2 = str3;
                this.id = str4;
                this.key = str5;
                this.paymentCardScan = z;
            }

            public static /* synthetic */ PaymentReference copy$default(PaymentReference paymentReference, Address address, BillingName billingName, String str, String str2, String str3, String str4, String str5, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    address = paymentReference.billingAddress;
                }
                if ((i & 2) != 0) {
                    billingName = paymentReference.billingName;
                }
                if ((i & 4) != 0) {
                    str = paymentReference.cardSubType;
                }
                if ((i & 8) != 0) {
                    str2 = paymentReference.cardholderName;
                }
                if ((i & 16) != 0) {
                    str3 = paymentReference.cvv2;
                }
                if ((i & 32) != 0) {
                    str4 = paymentReference.id;
                }
                if ((i & 64) != 0) {
                    str5 = paymentReference.key;
                }
                if ((i & 128) != 0) {
                    z = paymentReference.paymentCardScan;
                }
                String str6 = str5;
                boolean z2 = z;
                String str7 = str3;
                String str8 = str4;
                return paymentReference.copy(address, billingName, str, str2, str7, str8, str6, z2);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Address getBillingAddress() {
                return this.billingAddress;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final BillingName getBillingName() {
                return this.billingName;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getCardSubType() {
                return this.cardSubType;
            }

            @NotNull
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getCardholderName() {
                return this.cardholderName;
            }

            @NotNull
            /* JADX INFO: renamed from: component5, reason: from getter */
            public final String getCvv2() {
                return this.cvv2;
            }

            @NotNull
            /* JADX INFO: renamed from: component6, reason: from getter */
            public final String getId() {
                return this.id;
            }

            @NotNull
            /* JADX INFO: renamed from: component7, reason: from getter */
            public final String getKey() {
                return this.key;
            }

            /* JADX INFO: renamed from: component8, reason: from getter */
            public final boolean getPaymentCardScan() {
                return this.paymentCardScan;
            }

            @NotNull
            public final PaymentReference copy(@NotNull Address billingAddress, @NotNull BillingName billingName, @NotNull String cardSubType, @NotNull String cardholderName, @NotNull String cvv2, @NotNull String id, @NotNull String key, boolean paymentCardScan) {
                Intrinsics.checkNotNullParameter(billingAddress, "billingAddress");
                Intrinsics.checkNotNullParameter(billingName, "billingName");
                Intrinsics.checkNotNullParameter(cardSubType, "cardSubType");
                Intrinsics.checkNotNullParameter(cardholderName, "cardholderName");
                Intrinsics.checkNotNullParameter(cvv2, "cvv2");
                Intrinsics.checkNotNullParameter(id, DineConstants.DEEP_LINK_PARAMETER_ID);
                Intrinsics.checkNotNullParameter(key, "key");
                return new PaymentReference(billingAddress, billingName, cardSubType, cardholderName, cvv2, id, key, paymentCardScan);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof PaymentReference)) {
                    return false;
                }
                PaymentReference paymentReference = (PaymentReference) other;
                return Intrinsics.areEqual(this.billingAddress, paymentReference.billingAddress) && Intrinsics.areEqual(this.billingName, paymentReference.billingName) && Intrinsics.areEqual(this.cardSubType, paymentReference.cardSubType) && Intrinsics.areEqual(this.cardholderName, paymentReference.cardholderName) && Intrinsics.areEqual(this.cvv2, paymentReference.cvv2) && Intrinsics.areEqual(this.id, paymentReference.id) && Intrinsics.areEqual(this.key, paymentReference.key) && this.paymentCardScan == paymentReference.paymentCardScan;
            }

            @NotNull
            public final Address getBillingAddress() {
                return this.billingAddress;
            }

            @NotNull
            public final BillingName getBillingName() {
                return this.billingName;
            }

            @NotNull
            public final String getCardSubType() {
                return this.cardSubType;
            }

            @NotNull
            public final String getCardholderName() {
                return this.cardholderName;
            }

            @NotNull
            public final String getCvv2() {
                return this.cvv2;
            }

            @NotNull
            public final String getId() {
                return this.id;
            }

            @NotNull
            public final String getKey() {
                return this.key;
            }

            public final boolean getPaymentCardScan() {
                return this.paymentCardScan;
            }

            public int hashCode() {
                return (((((((((((((this.billingAddress.hashCode() * 31) + this.billingName.hashCode()) * 31) + this.cardSubType.hashCode()) * 31) + this.cardholderName.hashCode()) * 31) + this.cvv2.hashCode()) * 31) + this.id.hashCode()) * 31) + this.key.hashCode()) * 31) + Boolean.hashCode(this.paymentCardScan);
            }

            @NotNull
            public String toString() {
                return "PaymentReference(billingAddress=" + this.billingAddress + ", billingName=" + this.billingName + ", cardSubType=" + this.cardSubType + ", cardholderName=" + this.cardholderName + ", cvv2=" + this.cvv2 + ", id=" + this.id + ", key=" + this.key + ", paymentCardScan=" + this.paymentCardScan + ")";
            }
        }

        public Payment(@NotNull String str, @NotNull String str2, @NotNull BillingPhone billingPhone, @NotNull String str3, @NotNull PaymentReference paymentReference) {
            Intrinsics.checkNotNullParameter(str, "amount");
            Intrinsics.checkNotNullParameter(str2, "billingEmail");
            Intrinsics.checkNotNullParameter(billingPhone, "billingPhone");
            Intrinsics.checkNotNullParameter(str3, "currency");
            Intrinsics.checkNotNullParameter(paymentReference, "paymentReference");
            this.amount = str;
            this.billingEmail = str2;
            this.billingPhone = billingPhone;
            this.currency = str3;
            this.paymentReference = paymentReference;
        }

        public static /* synthetic */ Payment copy$default(Payment payment, String str, String str2, BillingPhone billingPhone, String str3, PaymentReference paymentReference, int i, Object obj) {
            if ((i & 1) != 0) {
                str = payment.amount;
            }
            if ((i & 2) != 0) {
                str2 = payment.billingEmail;
            }
            if ((i & 4) != 0) {
                billingPhone = payment.billingPhone;
            }
            if ((i & 8) != 0) {
                str3 = payment.currency;
            }
            if ((i & 16) != 0) {
                paymentReference = payment.paymentReference;
            }
            PaymentReference paymentReference2 = paymentReference;
            BillingPhone billingPhone2 = billingPhone;
            return payment.copy(str, str2, billingPhone2, str3, paymentReference2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAmount() {
            return this.amount;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getBillingEmail() {
            return this.billingEmail;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final BillingPhone getBillingPhone() {
            return this.billingPhone;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getCurrency() {
            return this.currency;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final PaymentReference getPaymentReference() {
            return this.paymentReference;
        }

        @NotNull
        public final Payment copy(@NotNull String amount, @NotNull String billingEmail, @NotNull BillingPhone billingPhone, @NotNull String currency, @NotNull PaymentReference paymentReference) {
            Intrinsics.checkNotNullParameter(amount, "amount");
            Intrinsics.checkNotNullParameter(billingEmail, "billingEmail");
            Intrinsics.checkNotNullParameter(billingPhone, "billingPhone");
            Intrinsics.checkNotNullParameter(currency, "currency");
            Intrinsics.checkNotNullParameter(paymentReference, "paymentReference");
            return new Payment(amount, billingEmail, billingPhone, currency, paymentReference);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Payment)) {
                return false;
            }
            Payment payment = (Payment) other;
            return Intrinsics.areEqual(this.amount, payment.amount) && Intrinsics.areEqual(this.billingEmail, payment.billingEmail) && Intrinsics.areEqual(this.billingPhone, payment.billingPhone) && Intrinsics.areEqual(this.currency, payment.currency) && Intrinsics.areEqual(this.paymentReference, payment.paymentReference);
        }

        @NotNull
        public final String getAmount() {
            return this.amount;
        }

        @NotNull
        public final String getBillingEmail() {
            return this.billingEmail;
        }

        @NotNull
        public final BillingPhone getBillingPhone() {
            return this.billingPhone;
        }

        @NotNull
        public final String getCurrency() {
            return this.currency;
        }

        @NotNull
        public final PaymentReference getPaymentReference() {
            return this.paymentReference;
        }

        public int hashCode() {
            return (((((((this.amount.hashCode() * 31) + this.billingEmail.hashCode()) * 31) + this.billingPhone.hashCode()) * 31) + this.currency.hashCode()) * 31) + this.paymentReference.hashCode();
        }

        @NotNull
        public String toString() {
            return "Payment(amount=" + this.amount + ", billingEmail=" + this.billingEmail + ", billingPhone=" + this.billingPhone + ", currency=" + this.currency + ", paymentReference=" + this.paymentReference + ")";
        }
    }

    public ExpressCheckoutRequest(@Nullable String str, @NotNull String str2, @NotNull String str3, @Nullable List<Guest> list, @Nullable Payment payment, @Nullable String str4, @Nullable List<BillingDetails> list2) {
        Intrinsics.checkNotNullParameter(str2, "confirmationEmail");
        Intrinsics.checkNotNullParameter(str3, "geoLocationCountry");
        this.bookingTermsAndConditions = str;
        this.confirmationEmail = str2;
        this.geoLocationCountry = str3;
        this.guests = list;
        this.payment = payment;
        this.paymentSessionToken = str4;
        this.billingDetails = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ExpressCheckoutRequest copy$default(ExpressCheckoutRequest expressCheckoutRequest, String str, String str2, String str3, List list, Payment payment, String str4, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = expressCheckoutRequest.bookingTermsAndConditions;
        }
        if ((i & 2) != 0) {
            str2 = expressCheckoutRequest.confirmationEmail;
        }
        if ((i & 4) != 0) {
            str3 = expressCheckoutRequest.geoLocationCountry;
        }
        if ((i & 8) != 0) {
            list = expressCheckoutRequest.guests;
        }
        if ((i & 16) != 0) {
            payment = expressCheckoutRequest.payment;
        }
        if ((i & 32) != 0) {
            str4 = expressCheckoutRequest.paymentSessionToken;
        }
        if ((i & 64) != 0) {
            list2 = expressCheckoutRequest.billingDetails;
        }
        String str5 = str4;
        List list3 = list2;
        Payment payment2 = payment;
        String str6 = str3;
        return expressCheckoutRequest.copy(str, str2, str6, list, payment2, str5, list3);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBookingTermsAndConditions() {
        return this.bookingTermsAndConditions;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getConfirmationEmail() {
        return this.confirmationEmail;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getGeoLocationCountry() {
        return this.geoLocationCountry;
    }

    @Nullable
    public final List<Guest> component4() {
        return this.guests;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Payment getPayment() {
        return this.payment;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPaymentSessionToken() {
        return this.paymentSessionToken;
    }

    @Nullable
    public final List<BillingDetails> component7() {
        return this.billingDetails;
    }

    @NotNull
    public final ExpressCheckoutRequest copy(@Nullable String bookingTermsAndConditions, @NotNull String confirmationEmail, @NotNull String geoLocationCountry, @Nullable List<Guest> guests, @Nullable Payment payment, @Nullable String paymentSessionToken, @Nullable List<BillingDetails> billingDetails) {
        Intrinsics.checkNotNullParameter(confirmationEmail, "confirmationEmail");
        Intrinsics.checkNotNullParameter(geoLocationCountry, "geoLocationCountry");
        return new ExpressCheckoutRequest(bookingTermsAndConditions, confirmationEmail, geoLocationCountry, guests, payment, paymentSessionToken, billingDetails);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExpressCheckoutRequest)) {
            return false;
        }
        ExpressCheckoutRequest expressCheckoutRequest = (ExpressCheckoutRequest) other;
        return Intrinsics.areEqual(this.bookingTermsAndConditions, expressCheckoutRequest.bookingTermsAndConditions) && Intrinsics.areEqual(this.confirmationEmail, expressCheckoutRequest.confirmationEmail) && Intrinsics.areEqual(this.geoLocationCountry, expressCheckoutRequest.geoLocationCountry) && Intrinsics.areEqual(this.guests, expressCheckoutRequest.guests) && Intrinsics.areEqual(this.payment, expressCheckoutRequest.payment) && Intrinsics.areEqual(this.paymentSessionToken, expressCheckoutRequest.paymentSessionToken) && Intrinsics.areEqual(this.billingDetails, expressCheckoutRequest.billingDetails);
    }

    @Nullable
    public final List<BillingDetails> getBillingDetails() {
        return this.billingDetails;
    }

    @Nullable
    public final String getBookingTermsAndConditions() {
        return this.bookingTermsAndConditions;
    }

    @NotNull
    public final String getConfirmationEmail() {
        return this.confirmationEmail;
    }

    @NotNull
    public final String getGeoLocationCountry() {
        return this.geoLocationCountry;
    }

    @Nullable
    public final List<Guest> getGuests() {
        return this.guests;
    }

    @Nullable
    public final Payment getPayment() {
        return this.payment;
    }

    @Nullable
    public final String getPaymentSessionToken() {
        return this.paymentSessionToken;
    }

    public int hashCode() {
        String str = this.bookingTermsAndConditions;
        int iHashCode = (((((str == null ? 0 : str.hashCode()) * 31) + this.confirmationEmail.hashCode()) * 31) + this.geoLocationCountry.hashCode()) * 31;
        List<Guest> list = this.guests;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Payment payment = this.payment;
        int iHashCode3 = (iHashCode2 + (payment == null ? 0 : payment.hashCode())) * 31;
        String str2 = this.paymentSessionToken;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<BillingDetails> list2 = this.billingDetails;
        return iHashCode4 + (list2 != null ? list2.hashCode() : 0);
    }

    public final void setBillingDetails(@Nullable List<BillingDetails> list) {
        this.billingDetails = list;
    }

    @NotNull
    public String toString() {
        return "ExpressCheckoutRequest(bookingTermsAndConditions=" + this.bookingTermsAndConditions + ", confirmationEmail=" + this.confirmationEmail + ", geoLocationCountry=" + this.geoLocationCountry + ", guests=" + this.guests + ", payment=" + this.payment + ", paymentSessionToken=" + this.paymentSessionToken + ", billingDetails=" + this.billingDetails + ")";
    }

    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b+\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001:\u0002EFB\u0097\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0018\u0010\u0019J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0005HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u00103\u001a\b\u0012\u0004\u0012\u00020\u00050\bHÆ\u0003J\t\u00104\u001a\u00020\nHÆ\u0003J\t\u00105\u001a\u00020\u0005HÆ\u0003J\t\u00106\u001a\u00020\rHÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0016HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0005HÆ\u0003J·\u0001\u0010?\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010@\u001a\u00020\r2\b\u0010A\u001a\u0004\u0018\u00010BHÖ\u0003J\t\u0010C\u001a\u00020\u0003HÖ\u0001J\t\u0010D\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001dR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001dR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001dR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001dR\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001dR\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001dR\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u001d¨\u0006G"}, d2 = {"Lcom/disney/wdpro/bookingservices/model/request/ExpressCheckoutRequest$Guest;", "Ljava/io/Serializable;", "age", "", "guestName", "", "guid", "itemsAssigned", "", "name", "Lcom/disney/wdpro/bookingservices/model/request/ExpressCheckoutRequest$Guest$Name;", "participantId", "primary", "", "xid", CheckoutConstants.SWID, "address", "Lcom/disney/wdpro/bookingservices/model/request/ExpressCheckoutRequest$Address;", "birthDate", "gender", "emailAddress", "phoneNumber", "Lcom/disney/wdpro/bookingservices/model/request/ExpressCheckoutRequest$Guest$GuestPhone;", "profileLink", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/disney/wdpro/bookingservices/model/request/ExpressCheckoutRequest$Guest$Name;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/bookingservices/model/request/ExpressCheckoutRequest$Address;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/bookingservices/model/request/ExpressCheckoutRequest$Guest$GuestPhone;Ljava/lang/String;)V", "getAge", "()I", "getGuestName", "()Ljava/lang/String;", "getGuid", "getItemsAssigned", "()Ljava/util/List;", "getName", "()Lcom/disney/wdpro/bookingservices/model/request/ExpressCheckoutRequest$Guest$Name;", "getParticipantId", "getPrimary", "()Z", "getXid", "getSwid", "getAddress", "()Lcom/disney/wdpro/bookingservices/model/request/ExpressCheckoutRequest$Address;", "getBirthDate", "getGender", "getEmailAddress", "getPhoneNumber", "()Lcom/disney/wdpro/bookingservices/model/request/ExpressCheckoutRequest$Guest$GuestPhone;", "getProfileLink", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "equals", "other", "", "hashCode", "toString", "Name", "GuestPhone", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Guest implements Serializable {

        @Nullable
        private final Address address;
        private final int age;

        @Nullable
        private final String birthDate;

        @Nullable
        private final String emailAddress;

        @Nullable
        private final String gender;

        @NotNull
        private final String guestName;

        @Nullable
        private final String guid;

        @NotNull
        private final List<String> itemsAssigned;

        @NotNull
        private final Name name;

        @NotNull
        private final String participantId;

        @Nullable
        private final GuestPhone phoneNumber;
        private final boolean primary;

        @Nullable
        private final String profileLink;

        @Nullable
        private final String swid;

        @Nullable
        private final String xid;

        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/bookingservices/model/request/ExpressCheckoutRequest$Guest$GuestPhone;", "Ljava/io/Serializable;", "number", "", "phoneGuid", "preferred", "", DineCrashHelper.DINE_RESERVATION_TYPE, "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "getNumber", "()Ljava/lang/String;", "getPhoneGuid", "getPreferred", "()Z", "getType", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class GuestPhone implements Serializable {

            @NotNull
            private final String number;

            @NotNull
            private final String phoneGuid;
            private final boolean preferred;

            @NotNull
            private final String type;

            public GuestPhone(@NotNull String str, @NotNull String str2, boolean z, @NotNull String str3) {
                Intrinsics.checkNotNullParameter(str, "number");
                Intrinsics.checkNotNullParameter(str2, "phoneGuid");
                Intrinsics.checkNotNullParameter(str3, DineCrashHelper.DINE_RESERVATION_TYPE);
                this.number = str;
                this.phoneGuid = str2;
                this.preferred = z;
                this.type = str3;
            }

            public static /* synthetic */ GuestPhone copy$default(GuestPhone guestPhone, String str, String str2, boolean z, String str3, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = guestPhone.number;
                }
                if ((i & 2) != 0) {
                    str2 = guestPhone.phoneGuid;
                }
                if ((i & 4) != 0) {
                    z = guestPhone.preferred;
                }
                if ((i & 8) != 0) {
                    str3 = guestPhone.type;
                }
                return guestPhone.copy(str, str2, z, str3);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getNumber() {
                return this.number;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getPhoneGuid() {
                return this.phoneGuid;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final boolean getPreferred() {
                return this.preferred;
            }

            @NotNull
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getType() {
                return this.type;
            }

            @NotNull
            public final GuestPhone copy(@NotNull String number, @NotNull String phoneGuid, boolean preferred, @NotNull String type) {
                Intrinsics.checkNotNullParameter(number, "number");
                Intrinsics.checkNotNullParameter(phoneGuid, "phoneGuid");
                Intrinsics.checkNotNullParameter(type, DineCrashHelper.DINE_RESERVATION_TYPE);
                return new GuestPhone(number, phoneGuid, preferred, type);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof GuestPhone)) {
                    return false;
                }
                GuestPhone guestPhone = (GuestPhone) other;
                return Intrinsics.areEqual(this.number, guestPhone.number) && Intrinsics.areEqual(this.phoneGuid, guestPhone.phoneGuid) && this.preferred == guestPhone.preferred && Intrinsics.areEqual(this.type, guestPhone.type);
            }

            @NotNull
            public final String getNumber() {
                return this.number;
            }

            @NotNull
            public final String getPhoneGuid() {
                return this.phoneGuid;
            }

            public final boolean getPreferred() {
                return this.preferred;
            }

            @NotNull
            public final String getType() {
                return this.type;
            }

            public int hashCode() {
                return (((((this.number.hashCode() * 31) + this.phoneGuid.hashCode()) * 31) + Boolean.hashCode(this.preferred)) * 31) + this.type.hashCode();
            }

            @NotNull
            public String toString() {
                return "GuestPhone(number=" + this.number + ", phoneGuid=" + this.phoneGuid + ", preferred=" + this.preferred + ", type=" + this.type + ")";
            }
        }

        public Guest(int i, @NotNull String str, @Nullable String str2, @NotNull List<String> list, @NotNull Name name, @NotNull String str3, boolean z, @Nullable String str4, @Nullable String str5, @Nullable Address address, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable GuestPhone guestPhone, @Nullable String str9) {
            Intrinsics.checkNotNullParameter(str, "guestName");
            Intrinsics.checkNotNullParameter(list, "itemsAssigned");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(str3, "participantId");
            this.age = i;
            this.guestName = str;
            this.guid = str2;
            this.itemsAssigned = list;
            this.name = name;
            this.participantId = str3;
            this.primary = z;
            this.xid = str4;
            this.swid = str5;
            this.address = address;
            this.birthDate = str6;
            this.gender = str7;
            this.emailAddress = str8;
            this.phoneNumber = guestPhone;
            this.profileLink = str9;
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getAge() {
            return this.age;
        }

        @Nullable
        /* JADX INFO: renamed from: component10, reason: from getter */
        public final Address getAddress() {
            return this.address;
        }

        @Nullable
        /* JADX INFO: renamed from: component11, reason: from getter */
        public final String getBirthDate() {
            return this.birthDate;
        }

        @Nullable
        /* JADX INFO: renamed from: component12, reason: from getter */
        public final String getGender() {
            return this.gender;
        }

        @Nullable
        /* JADX INFO: renamed from: component13, reason: from getter */
        public final String getEmailAddress() {
            return this.emailAddress;
        }

        @Nullable
        /* JADX INFO: renamed from: component14, reason: from getter */
        public final GuestPhone getPhoneNumber() {
            return this.phoneNumber;
        }

        @Nullable
        /* JADX INFO: renamed from: component15, reason: from getter */
        public final String getProfileLink() {
            return this.profileLink;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getGuestName() {
            return this.guestName;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getGuid() {
            return this.guid;
        }

        @NotNull
        public final List<String> component4() {
            return this.itemsAssigned;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final Name getName() {
            return this.name;
        }

        @NotNull
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getParticipantId() {
            return this.participantId;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final boolean getPrimary() {
            return this.primary;
        }

        @Nullable
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getXid() {
            return this.xid;
        }

        @Nullable
        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getSwid() {
            return this.swid;
        }

        @NotNull
        public final Guest copy(int age, @NotNull String guestName, @Nullable String guid, @NotNull List<String> itemsAssigned, @NotNull Name name, @NotNull String participantId, boolean primary, @Nullable String xid, @Nullable String swid, @Nullable Address address, @Nullable String birthDate, @Nullable String gender, @Nullable String emailAddress, @Nullable GuestPhone phoneNumber, @Nullable String profileLink) {
            Intrinsics.checkNotNullParameter(guestName, "guestName");
            Intrinsics.checkNotNullParameter(itemsAssigned, "itemsAssigned");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(participantId, "participantId");
            return new Guest(age, guestName, guid, itemsAssigned, name, participantId, primary, xid, swid, address, birthDate, gender, emailAddress, phoneNumber, profileLink);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Guest)) {
                return false;
            }
            Guest guest = (Guest) other;
            return this.age == guest.age && Intrinsics.areEqual(this.guestName, guest.guestName) && Intrinsics.areEqual(this.guid, guest.guid) && Intrinsics.areEqual(this.itemsAssigned, guest.itemsAssigned) && Intrinsics.areEqual(this.name, guest.name) && Intrinsics.areEqual(this.participantId, guest.participantId) && this.primary == guest.primary && Intrinsics.areEqual(this.xid, guest.xid) && Intrinsics.areEqual(this.swid, guest.swid) && Intrinsics.areEqual(this.address, guest.address) && Intrinsics.areEqual(this.birthDate, guest.birthDate) && Intrinsics.areEqual(this.gender, guest.gender) && Intrinsics.areEqual(this.emailAddress, guest.emailAddress) && Intrinsics.areEqual(this.phoneNumber, guest.phoneNumber) && Intrinsics.areEqual(this.profileLink, guest.profileLink);
        }

        @Nullable
        public final Address getAddress() {
            return this.address;
        }

        public final int getAge() {
            return this.age;
        }

        @Nullable
        public final String getBirthDate() {
            return this.birthDate;
        }

        @Nullable
        public final String getEmailAddress() {
            return this.emailAddress;
        }

        @Nullable
        public final String getGender() {
            return this.gender;
        }

        @NotNull
        public final String getGuestName() {
            return this.guestName;
        }

        @Nullable
        public final String getGuid() {
            return this.guid;
        }

        @NotNull
        public final List<String> getItemsAssigned() {
            return this.itemsAssigned;
        }

        @NotNull
        public final Name getName() {
            return this.name;
        }

        @NotNull
        public final String getParticipantId() {
            return this.participantId;
        }

        @Nullable
        public final GuestPhone getPhoneNumber() {
            return this.phoneNumber;
        }

        public final boolean getPrimary() {
            return this.primary;
        }

        @Nullable
        public final String getProfileLink() {
            return this.profileLink;
        }

        @Nullable
        public final String getSwid() {
            return this.swid;
        }

        @Nullable
        public final String getXid() {
            return this.xid;
        }

        public int hashCode() {
            int iHashCode = ((Integer.hashCode(this.age) * 31) + this.guestName.hashCode()) * 31;
            String str = this.guid;
            int iHashCode2 = (((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.itemsAssigned.hashCode()) * 31) + this.name.hashCode()) * 31) + this.participantId.hashCode()) * 31) + Boolean.hashCode(this.primary)) * 31;
            String str2 = this.xid;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.swid;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            Address address = this.address;
            int iHashCode5 = (iHashCode4 + (address == null ? 0 : address.hashCode())) * 31;
            String str4 = this.birthDate;
            int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.gender;
            int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.emailAddress;
            int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
            GuestPhone guestPhone = this.phoneNumber;
            int iHashCode9 = (iHashCode8 + (guestPhone == null ? 0 : guestPhone.hashCode())) * 31;
            String str7 = this.profileLink;
            return iHashCode9 + (str7 != null ? str7.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Guest(age=" + this.age + ", guestName=" + this.guestName + ", guid=" + this.guid + ", itemsAssigned=" + this.itemsAssigned + ", name=" + this.name + ", participantId=" + this.participantId + ", primary=" + this.primary + ", xid=" + this.xid + ", swid=" + this.swid + ", address=" + this.address + ", birthDate=" + this.birthDate + ", gender=" + this.gender + ", emailAddress=" + this.emailAddress + ", phoneNumber=" + this.phoneNumber + ", profileLink=" + this.profileLink + ")";
        }

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007B\u0019\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J)\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/bookingservices/model/request/ExpressCheckoutRequest$Guest$Name;", "Ljava/io/Serializable;", "prefix", "", "firstName", "lastName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "(Ljava/lang/String;Ljava/lang/String;)V", "getPrefix", "()Ljava/lang/String;", "getFirstName", "getLastName", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Name implements Serializable {

            @NotNull
            private final String firstName;

            @NotNull
            private final String lastName;

            @Nullable
            private final String prefix;

            public Name(@Nullable String str, @NotNull String str2, @NotNull String str3) {
                Intrinsics.checkNotNullParameter(str2, "firstName");
                Intrinsics.checkNotNullParameter(str3, "lastName");
                this.prefix = str;
                this.firstName = str2;
                this.lastName = str3;
            }

            public static /* synthetic */ Name copy$default(Name name, String str, String str2, String str3, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = name.prefix;
                }
                if ((i & 2) != 0) {
                    str2 = name.firstName;
                }
                if ((i & 4) != 0) {
                    str3 = name.lastName;
                }
                return name.copy(str, str2, str3);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getPrefix() {
                return this.prefix;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getFirstName() {
                return this.firstName;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getLastName() {
                return this.lastName;
            }

            @NotNull
            public final Name copy(@Nullable String prefix, @NotNull String firstName, @NotNull String lastName) {
                Intrinsics.checkNotNullParameter(firstName, "firstName");
                Intrinsics.checkNotNullParameter(lastName, "lastName");
                return new Name(prefix, firstName, lastName);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Name)) {
                    return false;
                }
                Name name = (Name) other;
                return Intrinsics.areEqual(this.prefix, name.prefix) && Intrinsics.areEqual(this.firstName, name.firstName) && Intrinsics.areEqual(this.lastName, name.lastName);
            }

            @NotNull
            public final String getFirstName() {
                return this.firstName;
            }

            @NotNull
            public final String getLastName() {
                return this.lastName;
            }

            @Nullable
            public final String getPrefix() {
                return this.prefix;
            }

            public int hashCode() {
                String str = this.prefix;
                return ((((str == null ? 0 : str.hashCode()) * 31) + this.firstName.hashCode()) * 31) + this.lastName.hashCode();
            }

            @NotNull
            public String toString() {
                return "Name(prefix=" + this.prefix + ", firstName=" + this.firstName + ", lastName=" + this.lastName + ")";
            }

            public /* synthetic */ Name(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? null : str, str2, str3);
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public Name(@NotNull String str, @NotNull String str2) {
                this(null, str, str2);
                Intrinsics.checkNotNullParameter(str, "firstName");
                Intrinsics.checkNotNullParameter(str2, "lastName");
            }
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J=\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/bookingservices/model/request/ExpressCheckoutRequest$Address;", "Ljava/io/Serializable;", "city", "", "country", "line1", "postalCode", "stateOrProvince", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCity", "()Ljava/lang/String;", "getCountry", "getLine1", "getPostalCode", "getStateOrProvince", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Address implements Serializable {

        @NotNull
        private final String city;

        @NotNull
        private final String country;

        @NotNull
        private final String line1;

        @NotNull
        private final String postalCode;

        @Nullable
        private final String stateOrProvince;

        public Address(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @Nullable String str5) {
            Intrinsics.checkNotNullParameter(str, "city");
            Intrinsics.checkNotNullParameter(str2, "country");
            Intrinsics.checkNotNullParameter(str3, "line1");
            Intrinsics.checkNotNullParameter(str4, "postalCode");
            this.city = str;
            this.country = str2;
            this.line1 = str3;
            this.postalCode = str4;
            this.stateOrProvince = str5;
        }

        public static /* synthetic */ Address copy$default(Address address, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
            if ((i & 1) != 0) {
                str = address.city;
            }
            if ((i & 2) != 0) {
                str2 = address.country;
            }
            if ((i & 4) != 0) {
                str3 = address.line1;
            }
            if ((i & 8) != 0) {
                str4 = address.postalCode;
            }
            if ((i & 16) != 0) {
                str5 = address.stateOrProvince;
            }
            String str6 = str5;
            String str7 = str3;
            return address.copy(str, str2, str7, str4, str6);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getCity() {
            return this.city;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getCountry() {
            return this.country;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getLine1() {
            return this.line1;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getPostalCode() {
            return this.postalCode;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getStateOrProvince() {
            return this.stateOrProvince;
        }

        @NotNull
        public final Address copy(@NotNull String city, @NotNull String country, @NotNull String line1, @NotNull String postalCode, @Nullable String stateOrProvince) {
            Intrinsics.checkNotNullParameter(city, "city");
            Intrinsics.checkNotNullParameter(country, "country");
            Intrinsics.checkNotNullParameter(line1, "line1");
            Intrinsics.checkNotNullParameter(postalCode, "postalCode");
            return new Address(city, country, line1, postalCode, stateOrProvince);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Address)) {
                return false;
            }
            Address address = (Address) other;
            return Intrinsics.areEqual(this.city, address.city) && Intrinsics.areEqual(this.country, address.country) && Intrinsics.areEqual(this.line1, address.line1) && Intrinsics.areEqual(this.postalCode, address.postalCode) && Intrinsics.areEqual(this.stateOrProvince, address.stateOrProvince);
        }

        @NotNull
        public final String getCity() {
            return this.city;
        }

        @NotNull
        public final String getCountry() {
            return this.country;
        }

        @NotNull
        public final String getLine1() {
            return this.line1;
        }

        @NotNull
        public final String getPostalCode() {
            return this.postalCode;
        }

        @Nullable
        public final String getStateOrProvince() {
            return this.stateOrProvince;
        }

        public int hashCode() {
            int iHashCode = ((((((this.city.hashCode() * 31) + this.country.hashCode()) * 31) + this.line1.hashCode()) * 31) + this.postalCode.hashCode()) * 31;
            String str = this.stateOrProvince;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "Address(city=" + this.city + ", country=" + this.country + ", line1=" + this.line1 + ", postalCode=" + this.postalCode + ", stateOrProvince=" + this.stateOrProvince + ")";
        }

        public /* synthetic */ Address(String str, String str2, String str3, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, str4, (i & 16) != 0 ? "" : str5);
        }
    }
}
