package com.disney.wdpro.profile_ui.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.profile_ui.AnalyticsConstants;
import com.disney.wdpro.service.model.BillingAddress;
import com.disney.wdpro.service.model.Card;
import com.disney.wdpro.service.model.payment.CardPaymentMethod;
import com.disney.wdpro.service.model.payment.PaymentReference;
import com.disney.wdpro.service.util.CreditCardUtils;
import java.util.Collection;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Deprecated(message = "This class should no longer be used, since payment method functionality has moved to Wallet UI.")
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 ?2\u00020\u00012\u00020\u0002:\u0002@?B\u0011\b\u0012\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0012\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019R\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001d\u0010\u0019R\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0017\u001a\u0004\b\u001f\u0010\u0019R\u0019\u0010 \u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b \u0010\u0017\u001a\u0004\b!\u0010\u0019R\u0019\u0010#\u001a\u0004\u0018\u00010\"8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0019\u0010'\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b'\u0010\u0017\u001a\u0004\b(\u0010\u0019R\u0019\u0010*\u001a\u0004\u0018\u00010)8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R(\u0010/\u001a\u0004\u0018\u00010\u00152\b\u0010.\u001a\u0004\u0018\u00010\u00158\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b/\u0010\u0017\u001a\u0004\b0\u0010\u0019R(\u00101\u001a\u0004\u0018\u00010\u00152\b\u0010.\u001a\u0004\u0018\u00010\u00158\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b1\u0010\u0017\u001a\u0004\b2\u0010\u0019R(\u00103\u001a\u0004\u0018\u00010\u00152\b\u0010.\u001a\u0004\u0018\u00010\u00158\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b3\u0010\u0017\u001a\u0004\b4\u0010\u0019R(\u00106\u001a\u0004\u0018\u0001052\b\u0010.\u001a\u0004\u0018\u0001058\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R(\u0010;\u001a\u0004\u0018\u00010:2\b\u0010.\u001a\u0004\u0018\u00010:8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>¨\u0006A"}, d2 = {"Lcom/disney/wdpro/profile_ui/model/CardInformation;", "Lcom/disney/wdpro/commons/adapter/g;", "Landroid/os/Parcelable;", "Lcom/disney/wdpro/profile_ui/model/CardInformation$Builder;", "builder", "<init>", "(Lcom/disney/wdpro/profile_ui/model/CardInformation$Builder;)V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "", "isActive", "()Z", "", "getViewType", "()I", "describeContents", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "", "chargeAccountId", "Ljava/lang/String;", "getChargeAccountId", "()Ljava/lang/String;", "cardNumber", "getCardNumber", "cardHolderName", "getCardHolderName", "expirationMonth", "getExpirationMonth", "expirationYear", "getExpirationYear", "Lcom/disney/wdpro/profile_ui/model/PaymentMethod;", AnalyticsConstants.PAYMENT_METHOD, "Lcom/disney/wdpro/profile_ui/model/PaymentMethod;", "getPaymentMethod", "()Lcom/disney/wdpro/profile_ui/model/PaymentMethod;", "cvv2", "getCvv2", "Lcom/disney/wdpro/service/model/BillingAddress;", "address", "Lcom/disney/wdpro/service/model/BillingAddress;", "getAddress", "()Lcom/disney/wdpro/service/model/BillingAddress;", "value", "visibleDigits", "getVisibleDigits", "active", "getActive", "cardStatus", "getCardStatus", "Lcom/disney/wdpro/service/model/payment/PaymentReference;", "retrievalReference", "Lcom/disney/wdpro/service/model/payment/PaymentReference;", "getRetrievalReference", "()Lcom/disney/wdpro/service/model/payment/PaymentReference;", "Lcom/disney/wdpro/service/util/CreditCardUtils$BrandName;", "brandName", "Lcom/disney/wdpro/service/util/CreditCardUtils$BrandName;", "getBrandName", "()Lcom/disney/wdpro/service/util/CreditCardUtils$BrandName;", "Companion", "Builder", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CardInformation implements com.disney.wdpro.commons.adapter.g, Parcelable {

    @Nullable
    private String active;

    @Nullable
    private final BillingAddress address;

    @Nullable
    private CreditCardUtils.BrandName brandName;

    @Nullable
    private final String cardHolderName;

    @Nullable
    private final String cardNumber;

    @Nullable
    private String cardStatus;

    @Nullable
    private final String chargeAccountId;

    @Nullable
    private final String cvv2;

    @Nullable
    private final String expirationMonth;

    @Nullable
    private final String expirationYear;

    @Nullable
    private final PaymentMethod paymentMethod;

    @Nullable
    private PaymentReference retrievalReference;

    @Nullable
    private String visibleDigits;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    @NotNull
    public static final Parcelable.Creator<CardInformation> CREATOR = new Parcelable.Creator<CardInformation>() { // from class: com.disney.wdpro.profile_ui.model.CardInformation$Companion$CREATOR$1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CardInformation createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new CardInformation(parcel, (DefaultConstructorMarker) null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CardInformation[] newArray(int size) {
            return new CardInformation[size];
        }
    };

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001Bc\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0012\u001a\u00020\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003J\u0010\u0010\u0015\u001a\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003J\u0010\u0010\u0017\u001a\u00020\u00002\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003J\u0010\u0010\u0019\u001a\u00020\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003J\u0010\u00103\u001a\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\u0003J\u0010\u0010\"\u001a\u00020\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\fJ\u0010\u00104\u001a\u00020\u00002\b\u0010%\u001a\u0004\u0018\u00010\u0003J\u0010\u00105\u001a\u00020\u00002\b\u0010'\u001a\u0004\u0018\u00010\u0003J\u0010\u00106\u001a\u00020\u00002\b\u0010)\u001a\u0004\u0018\u00010\u0003J\u0010\u00107\u001a\u00020\u00002\b\u0010,\u001a\u0004\u0018\u00010+J\u0010\u00108\u001a\u00020\u00002\b\u00100\u001a\u0004\u0018\u00010/J\u0010\u0010\u001c\u001a\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u0006\u00109\u001a\u00020:R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0010\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0013R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0010\"\u0004\b\u0017\u0010\u0013R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0010\"\u0004\b\u0019\u0010\u0013R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0010\"\u0004\b\u001f\u0010\u0013R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010%\u001a\u0004\u0018\u00010\u00032\b\u0010$\u001a\u0004\u0018\u00010\u0003@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0010R\"\u0010'\u001a\u0004\u0018\u00010\u00032\b\u0010$\u001a\u0004\u0018\u00010\u0003@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0010R\"\u0010)\u001a\u0004\u0018\u00010\u00032\b\u0010$\u001a\u0004\u0018\u00010\u0003@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u0010R\"\u0010,\u001a\u0004\u0018\u00010+2\b\u0010$\u001a\u0004\u0018\u00010+@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\"\u00100\u001a\u0004\u0018\u00010/2\b\u0010$\u001a\u0004\u0018\u00010/@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b1\u00102¨\u0006;"}, d2 = {"Lcom/disney/wdpro/profile_ui/model/CardInformation$Builder;", "", "chargeAccountId", "", "cardNumber", "cardHolderName", "expirationMonth", "expirationYear", AnalyticsConstants.PAYMENT_METHOD, "Lcom/disney/wdpro/profile_ui/model/PaymentMethod;", "cvv2", "address", "Lcom/disney/wdpro/service/model/BillingAddress;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/profile_ui/model/PaymentMethod;Ljava/lang/String;Lcom/disney/wdpro/service/model/BillingAddress;)V", "getChargeAccountId", "()Ljava/lang/String;", "getCardNumber", "setCardNumber", "(Ljava/lang/String;)V", "getCardHolderName", "setCardHolderName", "getExpirationMonth", "setExpirationMonth", "getExpirationYear", "setExpirationYear", "getPaymentMethod", "()Lcom/disney/wdpro/profile_ui/model/PaymentMethod;", "setPaymentMethod", "(Lcom/disney/wdpro/profile_ui/model/PaymentMethod;)V", "getCvv2", "setCvv2", "getAddress", "()Lcom/disney/wdpro/service/model/BillingAddress;", "setAddress", "(Lcom/disney/wdpro/service/model/BillingAddress;)V", "value", "visibleDigits", "getVisibleDigits", "active", "getActive", "cardStatus", "getCardStatus", "Lcom/disney/wdpro/service/util/CreditCardUtils$BrandName;", "brandName", "getBrandName", "()Lcom/disney/wdpro/service/util/CreditCardUtils$BrandName;", "Lcom/disney/wdpro/service/model/payment/PaymentReference;", "retrievalReference", "getRetrievalReference", "()Lcom/disney/wdpro/service/model/payment/PaymentReference;", "setCVV2", "setVisibleDigits", "setActive", "setCardStatus", "setBrandName", "setRetrievalReference", "build", "Lcom/disney/wdpro/profile_ui/model/CardInformation;", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @Deprecated(message = "This class should no longer be used, since payment method functionality has moved to Wallet UI.")
    @SourceDebugExtension({"SMAP\nCardInformation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CardInformation.kt\ncom/disney/wdpro/profile_ui/model/CardInformation$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,228:1\n1#2:229\n*E\n"})
    public static final class Builder {

        @Nullable
        private String active;

        @Nullable
        private BillingAddress address;

        @Nullable
        private CreditCardUtils.BrandName brandName;

        @Nullable
        private String cardHolderName;

        @Nullable
        private String cardNumber;

        @Nullable
        private String cardStatus;

        @NotNull
        private final String chargeAccountId;

        @Nullable
        private String cvv2;

        @Nullable
        private String expirationMonth;

        @Nullable
        private String expirationYear;

        @Nullable
        private PaymentMethod paymentMethod;

        @Nullable
        private PaymentReference retrievalReference;

        @Nullable
        private String visibleDigits;

        public Builder(@NotNull String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable PaymentMethod paymentMethod, @Nullable String str6, @Nullable BillingAddress billingAddress) {
            Intrinsics.checkNotNullParameter(str, "chargeAccountId");
            this.chargeAccountId = str;
            this.cardNumber = str2;
            this.cardHolderName = str3;
            this.expirationMonth = str4;
            this.expirationYear = str5;
            this.paymentMethod = paymentMethod;
            this.cvv2 = str6;
            this.address = billingAddress;
        }

        @NotNull
        public final CardInformation build() {
            return new CardInformation(this, (DefaultConstructorMarker) null);
        }

        @Nullable
        public final String getActive() {
            return this.active;
        }

        @Nullable
        public final BillingAddress getAddress() {
            return this.address;
        }

        @Nullable
        public final CreditCardUtils.BrandName getBrandName() {
            return this.brandName;
        }

        @Nullable
        public final String getCardHolderName() {
            return this.cardHolderName;
        }

        @Nullable
        public final String getCardNumber() {
            return this.cardNumber;
        }

        @Nullable
        public final String getCardStatus() {
            return this.cardStatus;
        }

        @NotNull
        public final String getChargeAccountId() {
            return this.chargeAccountId;
        }

        @Nullable
        public final String getCvv2() {
            return this.cvv2;
        }

        @Nullable
        public final String getExpirationMonth() {
            return this.expirationMonth;
        }

        @Nullable
        public final String getExpirationYear() {
            return this.expirationYear;
        }

        @Nullable
        public final PaymentMethod getPaymentMethod() {
            return this.paymentMethod;
        }

        @Nullable
        public final PaymentReference getRetrievalReference() {
            return this.retrievalReference;
        }

        @Nullable
        public final String getVisibleDigits() {
            return this.visibleDigits;
        }

        @NotNull
        public final Builder setActive(@Nullable String active) {
            this.active = active;
            return this;
        }

        /* JADX INFO: renamed from: setAddress, reason: collision with other method in class */
        public final void m536setAddress(@Nullable BillingAddress billingAddress) {
            this.address = billingAddress;
        }

        @NotNull
        public final Builder setBrandName(@Nullable CreditCardUtils.BrandName brandName) {
            this.brandName = brandName;
            return this;
        }

        @NotNull
        public final Builder setCVV2(@Nullable String cvv2) {
            this.cvv2 = cvv2;
            return this;
        }

        /* JADX INFO: renamed from: setCardHolderName, reason: collision with other method in class */
        public final void m537setCardHolderName(@Nullable String str) {
            this.cardHolderName = str;
        }

        /* JADX INFO: renamed from: setCardNumber, reason: collision with other method in class */
        public final void m538setCardNumber(@Nullable String str) {
            this.cardNumber = str;
        }

        @NotNull
        public final Builder setCardStatus(@Nullable String cardStatus) {
            this.cardStatus = cardStatus;
            return this;
        }

        public final void setCvv2(@Nullable String str) {
            this.cvv2 = str;
        }

        /* JADX INFO: renamed from: setExpirationMonth, reason: collision with other method in class */
        public final void m539setExpirationMonth(@Nullable String str) {
            this.expirationMonth = str;
        }

        /* JADX INFO: renamed from: setExpirationYear, reason: collision with other method in class */
        public final void m540setExpirationYear(@Nullable String str) {
            this.expirationYear = str;
        }

        /* JADX INFO: renamed from: setPaymentMethod, reason: collision with other method in class */
        public final void m541setPaymentMethod(@Nullable PaymentMethod paymentMethod) {
            this.paymentMethod = paymentMethod;
        }

        @NotNull
        public final Builder setRetrievalReference(@Nullable PaymentReference retrievalReference) {
            this.retrievalReference = retrievalReference;
            return this;
        }

        @NotNull
        public final Builder setVisibleDigits(@Nullable String visibleDigits) {
            this.visibleDigits = visibleDigits;
            return this;
        }

        @NotNull
        public final Builder setAddress(@Nullable BillingAddress address) {
            this.address = address;
            return this;
        }

        @NotNull
        public final Builder setCardHolderName(@Nullable String cardHolderName) {
            this.cardHolderName = cardHolderName;
            return this;
        }

        @NotNull
        public final Builder setCardNumber(@Nullable String cardNumber) {
            this.cardNumber = cardNumber;
            return this;
        }

        @NotNull
        public final Builder setExpirationMonth(@Nullable String expirationMonth) {
            this.expirationMonth = expirationMonth;
            return this;
        }

        @NotNull
        public final Builder setExpirationYear(@Nullable String expirationYear) {
            this.expirationYear = expirationYear;
            return this;
        }

        @NotNull
        public final Builder setPaymentMethod(@Nullable PaymentMethod paymentMethod) {
            this.paymentMethod = paymentMethod;
            return this;
        }

        public /* synthetic */ Builder(String str, String str2, String str3, String str4, String str5, PaymentMethod paymentMethod, String str6, BillingAddress billingAddress, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : paymentMethod, (i & 64) != 0 ? null : str6, (i & 128) != 0 ? null : billingAddress);
        }
    }

    @Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b2\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u00102\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00060\u0010H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J)\u0010\u0017\u001a\u00020\u00162\u0006\u0010\n\u001a\u00020\t2\b\u0010\u0015\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J3\u0010\u001d\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0007¢\u0006\u0004\b\u001d\u0010\u001eR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\r0\u001f8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b \u0010!¨\u0006\""}, d2 = {"Lcom/disney/wdpro/profile_ui/model/CardInformation$Companion;", "", "<init>", "()V", "Lcom/disney/wdpro/service/model/Card;", "card", "", "validCreditCardFields", "(Lcom/disney/wdpro/service/model/Card;)Z", "", "chargeAccountId", "Lcom/google/common/base/k;", "Lcom/disney/wdpro/service/model/payment/CardPaymentMethod;", "Lcom/disney/wdpro/profile_ui/model/CardInformation;", "transformFromCardPaymentMethodFunction", "(Ljava/lang/String;)Lcom/google/common/base/k;", "Lkotlin/Function1;", "transformFromCardPaymentMethod", "(Ljava/lang/String;)Lkotlin/jvm/functions/Function1;", "filterCardPaymentMethodFunction", "()Lkotlin/jvm/functions/Function1;", "paymentMethodId", "Lcom/disney/wdpro/profile_ui/model/CardInformation$Builder;", "extractCard", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/service/model/Card;)Lcom/disney/wdpro/profile_ui/model/CardInformation$Builder;", "Lcom/disney/wdpro/profile_ui/model/PaymentMethod;", AnalyticsConstants.PAYMENT_METHOD, "Lcom/disney/wdpro/service/model/payment/PaymentReference;", "paymentReference", "createCardInformation", "(Lcom/disney/wdpro/service/model/Card;Ljava/lang/String;Lcom/disney/wdpro/profile_ui/model/PaymentMethod;Lcom/disney/wdpro/service/model/payment/PaymentReference;)Lcom/disney/wdpro/profile_ui/model/CardInformation;", "Landroid/os/Parcelable$Creator;", "CREATOR", "Landroid/os/Parcelable$Creator;", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCardInformation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CardInformation.kt\ncom/disney/wdpro/profile_ui/model/CardInformation$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,228:1\n1740#2,3:229\n*S KotlinDebug\n*F\n+ 1 CardInformation.kt\ncom/disney/wdpro/profile_ui/model/CardInformation$Companion\n*L\n182#1:229,3\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean filterCardPaymentMethodFunction$lambda$0(CardPaymentMethod cardPaymentMethod) {
            Intrinsics.checkNotNullParameter(cardPaymentMethod, "it");
            return CardInformation.INSTANCE.validCreditCardFields(cardPaymentMethod.getCard()) && CreditCardUtils.CreditCardType.Companion.getTypeFromCard(cardPaymentMethod.getCard()) != null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CardInformation transformFromCardPaymentMethod$lambda$0(String str, CardPaymentMethod cardPaymentMethod) {
            Intrinsics.checkNotNullParameter(cardPaymentMethod, "it");
            return CardInformation.INSTANCE.extractCard(str, cardPaymentMethod.getPaymentMethodId(), cardPaymentMethod.getCard()).setActive(cardPaymentMethod.getActive()).setCardStatus(cardPaymentMethod.getCardStatus()).setBrandName(cardPaymentMethod.getBrandName()).setRetrievalReference(cardPaymentMethod.getPaymentReference()).build();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CardInformation transformFromCardPaymentMethodFunction$lambda$0(String str, CardPaymentMethod cardPaymentMethod) {
            Function1<CardPaymentMethod, CardInformation> function1TransformFromCardPaymentMethod = CardInformation.INSTANCE.transformFromCardPaymentMethod(str);
            Intrinsics.checkNotNull(cardPaymentMethod);
            return (CardInformation) function1TransformFromCardPaymentMethod.invoke(cardPaymentMethod);
        }

        private final boolean validCreditCardFields(Card card) {
            List<String> listListOf = CollectionsKt.listOf(new String[]{card.getExpirationMonth(), card.getExpirationYear(), card.getCardNumber(), card.getCardHolderName(), card.getCardType()});
            if ((listListOf instanceof Collection) && listListOf.isEmpty()) {
                return true;
            }
            for (String str : listListOf) {
                if (str == null || str.length() == 0) {
                    return false;
                }
            }
            return true;
        }

        @Deprecated(message = "This function should no longer be used, since payment method functionality has moved to Wallet UI.")
        @JvmStatic
        @NotNull
        public final CardInformation createCardInformation(@NotNull Card card, @NotNull String chargeAccountId, @Nullable PaymentMethod paymentMethod, @Nullable PaymentReference paymentReference) {
            Intrinsics.checkNotNullParameter(card, "card");
            Intrinsics.checkNotNullParameter(chargeAccountId, "chargeAccountId");
            return new Builder(chargeAccountId, null, null, null, null, null, null, null, 254, null).setCardNumber(card.getCardNumber()).setCardHolderName(card.getCardHolderName()).setExpirationMonth(card.getExpirationMonth()).setExpirationYear(card.getExpirationYear()).setPaymentMethod(paymentMethod).setCVV2(card.getCvv2()).setAddress(card.getBillingAddress()).setRetrievalReference(paymentReference).build();
        }

        @Deprecated(message = "This function should no longer be used, since payment method functionality has moved to Wallet UI.")
        @JvmStatic
        @NotNull
        public final Builder extractCard(@NotNull String chargeAccountId, @Nullable String paymentMethodId, @NotNull Card card) {
            Intrinsics.checkNotNullParameter(chargeAccountId, "chargeAccountId");
            Intrinsics.checkNotNullParameter(card, "card");
            Builder expirationYear = new Builder(chargeAccountId, null, null, null, null, null, null, null, 254, null).setCardNumber(card.getCardNumber()).setCardHolderName(card.getCardHolderName()).setExpirationMonth(card.getExpirationMonth()).setExpirationYear(card.getExpirationYear());
            String paymentMethodType = card.getPaymentMethodType();
            Intrinsics.checkNotNull(paymentMethodType);
            String cardType = card.getCardType();
            Intrinsics.checkNotNull(cardType);
            return expirationYear.setPaymentMethod(new PaymentMethod.Builder(paymentMethodType, cardType).setPaymentMethodId(paymentMethodId).build()).setCVV2(card.getCvv2()).setAddress(card.getBillingAddress()).setVisibleDigits(card.getCardNumberLastFourDigits());
        }

        @Deprecated(message = "This function should no longer be used, since payment method functionality has moved to Wallet UI.")
        @NotNull
        public final Function1<CardPaymentMethod, Boolean> filterCardPaymentMethodFunction() {
            return new Function1() { // from class: com.disney.wdpro.profile_ui.model.b
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(CardInformation.Companion.filterCardPaymentMethodFunction$lambda$0((CardPaymentMethod) obj));
                }
            };
        }

        @Deprecated(message = "This function should no longer be used, since payment method functionality has moved to Wallet UI.")
        @NotNull
        public final Function1<CardPaymentMethod, CardInformation> transformFromCardPaymentMethod(@NotNull final String chargeAccountId) {
            Intrinsics.checkNotNullParameter(chargeAccountId, "chargeAccountId");
            return new Function1() { // from class: com.disney.wdpro.profile_ui.model.c
                public final Object invoke(Object obj) {
                    return CardInformation.Companion.transformFromCardPaymentMethod$lambda$0(chargeAccountId, (CardPaymentMethod) obj);
                }
            };
        }

        @Deprecated(message = "This function should no longer be used, since payment method functionality has moved to Wallet UI.")
        @JvmStatic
        @NotNull
        public final com.google.common.base.k<CardPaymentMethod, CardInformation> transformFromCardPaymentMethodFunction(@NotNull final String chargeAccountId) {
            Intrinsics.checkNotNullParameter(chargeAccountId, "chargeAccountId");
            return new com.google.common.base.k() { // from class: com.disney.wdpro.profile_ui.model.a
                public final Object apply(Object obj) {
                    return CardInformation.Companion.transformFromCardPaymentMethodFunction$lambda$0(chargeAccountId, (CardPaymentMethod) obj);
                }
            };
        }

        private Companion() {
        }
    }

    public /* synthetic */ CardInformation(Parcel parcel, DefaultConstructorMarker defaultConstructorMarker) {
        this(parcel);
    }

    @Deprecated(message = "This function should no longer be used, since payment method functionality has moved to Wallet UI.")
    @JvmStatic
    @NotNull
    public static final CardInformation createCardInformation(@NotNull Card card, @NotNull String str, @Nullable PaymentMethod paymentMethod, @Nullable PaymentReference paymentReference) {
        return INSTANCE.createCardInformation(card, str, paymentMethod, paymentReference);
    }

    @Deprecated(message = "This function should no longer be used, since payment method functionality has moved to Wallet UI.")
    @JvmStatic
    @NotNull
    public static final Builder extractCard(@NotNull String str, @Nullable String str2, @NotNull Card card) {
        return INSTANCE.extractCard(str, str2, card);
    }

    @Deprecated(message = "This function should no longer be used, since payment method functionality has moved to Wallet UI.")
    @JvmStatic
    @NotNull
    public static final com.google.common.base.k<CardPaymentMethod, CardInformation> transformFromCardPaymentMethodFunction(@NotNull String str) {
        return INSTANCE.transformFromCardPaymentMethodFunction(str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Nullable
    public final String getActive() {
        return this.active;
    }

    @Nullable
    public final BillingAddress getAddress() {
        return this.address;
    }

    @Nullable
    public final CreditCardUtils.BrandName getBrandName() {
        return this.brandName;
    }

    @Nullable
    public final String getCardHolderName() {
        return this.cardHolderName;
    }

    @Nullable
    public final String getCardNumber() {
        return this.cardNumber;
    }

    @Nullable
    public final String getCardStatus() {
        return this.cardStatus;
    }

    @Nullable
    public final String getChargeAccountId() {
        return this.chargeAccountId;
    }

    @Nullable
    public final String getCvv2() {
        return this.cvv2;
    }

    @Nullable
    public final String getExpirationMonth() {
        return this.expirationMonth;
    }

    @Nullable
    public final String getExpirationYear() {
        return this.expirationYear;
    }

    @Nullable
    public final PaymentMethod getPaymentMethod() {
        return this.paymentMethod;
    }

    @Nullable
    public final PaymentReference getRetrievalReference() {
        return this.retrievalReference;
    }

    public int getViewType() {
        return 10;
    }

    @Nullable
    public final String getVisibleDigits() {
        return this.visibleDigits;
    }

    @Deprecated(message = "This function should no longer be used, since payment method functionality has moved to Wallet UI.")
    public final boolean isActive() {
        String str = this.active;
        return str == null || Boolean.valueOf(str).booleanValue();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.chargeAccountId);
        parcel.writeString(this.cardNumber);
        parcel.writeString(this.cardHolderName);
        parcel.writeString(this.visibleDigits);
        parcel.writeString(this.active);
        parcel.writeString(this.cardStatus);
        CreditCardUtils.BrandName brandName = this.brandName;
        Intrinsics.checkNotNull(brandName);
        parcel.writeString(brandName.getValue());
        parcel.writeString(this.expirationMonth);
        parcel.writeString(this.expirationYear);
        parcel.writeParcelable(this.paymentMethod, flags);
        parcel.writeString(this.cvv2);
        parcel.writeSerializable(this.address);
        parcel.writeSerializable(this.retrievalReference);
    }

    public /* synthetic */ CardInformation(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    private CardInformation(Builder builder) {
        this.chargeAccountId = builder.getChargeAccountId();
        this.cardNumber = builder.getCardNumber();
        this.cardHolderName = builder.getCardHolderName();
        this.expirationMonth = builder.getExpirationMonth();
        this.expirationYear = builder.getExpirationYear();
        this.paymentMethod = builder.getPaymentMethod();
        this.cvv2 = builder.getCvv2();
        this.address = builder.getAddress();
        this.visibleDigits = builder.getVisibleDigits();
        this.active = builder.getActive();
        this.cardStatus = builder.getCardStatus();
        this.brandName = builder.getBrandName() != null ? builder.getBrandName() : CreditCardUtils.BrandName.GENERIC;
        this.retrievalReference = builder.getRetrievalReference();
    }

    private CardInformation(Parcel parcel) {
        this.chargeAccountId = parcel.readString();
        this.cardNumber = parcel.readString();
        this.cardHolderName = parcel.readString();
        this.visibleDigits = parcel.readString();
        this.active = parcel.readString();
        this.cardStatus = parcel.readString();
        String string = parcel.readString();
        Intrinsics.checkNotNull(string);
        this.brandName = CreditCardUtils.BrandName.valueOf(string);
        this.expirationMonth = parcel.readString();
        this.expirationYear = parcel.readString();
        this.paymentMethod = (PaymentMethod) parcel.readParcelable(PaymentMethod.class.getClassLoader());
        this.cvv2 = parcel.readString();
        this.address = parcel.readSerializable();
        this.retrievalReference = parcel.readSerializable();
    }
}
