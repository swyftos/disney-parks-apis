package com.disney.wdpro.service.model;

import com.disney.wdpro.service.business.APIConstants;
import com.disney.wdpro.service.util.CreditCardUtils;
import com.disney.wdpro.service.utils.Constants;
import com.google.common.base.m;
import com.google.common.base.o;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Deprecated(message = "This class should no longer be used, since payment method functionality has moved to Wallet UI.")
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0017\u0018\u0000 :2\u00020\u0001:\u00029:B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003BY\b\u0017\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0002\u0010\u000eB\u0011\b\u0017\u0012\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0002\u0010\u0011J\b\u0010.\u001a\u00020\u0005H\u0016J\b\u0010/\u001a\u000200H\u0016J\u0013\u00101\u001a\u0002022\b\u00103\u001a\u0004\u0018\u000104H\u0096\u0002J\u0010\u00105\u001a\u0002022\u0006\u00106\u001a\u00020\u0000H\u0007R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R(\u0010\u0013\u001a\u0004\u0018\u00010\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u00058F@BX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\u0018\u001a\u0004\u0018\u00010\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\"\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\"\u0010\t\u001a\u0004\u0018\u00010\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0015R\"\u0010\n\u001a\u0004\u0018\u00010\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0015R\"\u0010\u000b\u001a\u0004\u0018\u00010\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0015R$\u0010\f\u001a\u0004\u0018\u00010\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u00058\u0006@BX\u0087\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0015R\"\u0010 \u001a\u0004\u0018\u00010\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0015R \u0010\r\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0015\"\u0004\b#\u0010\u0017R\u001c\u0010$\u001a\u0004\u0018\u00010%X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u0013\u0010*\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b+\u0010\u0015R\u0013\u0010,\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b-\u0010\u0015R\u0011\u00107\u001a\u0002028F¢\u0006\u0006\u001a\u0004\b7\u00108¨\u0006;"}, d2 = {"Lcom/disney/wdpro/service/model/Card;", "Ljava/io/Serializable;", "<init>", "()V", "cardholderName", "", "billingAddress", "Lcom/disney/wdpro/service/model/BillingAddress;", "cvv2", "cardNumber", "expirationMonth", "expirationYear", "paymentMethodType", "cardType", "(Ljava/lang/String;Lcom/disney/wdpro/service/model/BillingAddress;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "builder", "Lcom/disney/wdpro/service/model/Card$CardBuilder;", "(Lcom/disney/wdpro/service/model/Card$CardBuilder;)V", APIConstants.JsonKeys.NAME, "cardHolderName", "getCardHolderName", "()Ljava/lang/String;", "setCardHolderName", "(Ljava/lang/String;)V", Constants.VALUE, "getBillingAddress", "()Lcom/disney/wdpro/service/model/BillingAddress;", "getCvv2", "getCardNumber", "getExpirationMonth", "getExpirationYear", "getPaymentMethodType", "paymentMethodId", "getPaymentMethodId", "getCardType", "setCardType", "brandName", "Lcom/disney/wdpro/service/util/CreditCardUtils$BrandName;", "getBrandName", "()Lcom/disney/wdpro/service/util/CreditCardUtils$BrandName;", "setBrandName", "(Lcom/disney/wdpro/service/util/CreditCardUtils$BrandName;)V", "cardNumberLastFourDigits", "getCardNumberLastFourDigits", "cardNumberMasked", "getCardNumberMasked", "toString", "hashCode", "", "equals", "", "obj", "", "isSameCard", "other", "isCardMasked", "()Z", "CardBuilder", "Companion", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Card.kt\ncom/disney/wdpro/service/model/Card\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,224:1\n1#2:225\n*E\n"})
public class Card implements Serializable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final int FOUR_DIGITS = 4;

    @Nullable
    private BillingAddress billingAddress;

    @Nullable
    private CreditCardUtils.BrandName brandName;

    @Nullable
    private String cardNumber;

    @SerializedName("cardSubType")
    @Nullable
    private String cardType;

    @Nullable
    private String cardholderName;

    @Nullable
    private String cvv2;

    @Nullable
    private String expirationMonth;

    @Nullable
    private String expirationYear;

    @Nullable
    private String paymentMethodId;

    @SerializedName("cardType")
    @Nullable
    private String paymentMethodType;

    @Deprecated(message = "This class should no longer be used, since payment method functionality has moved to Wallet UI.")
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010+\u001a\u00020\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005J\u0010\u0010,\u001a\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ\u0010\u0010-\u001a\u00020\u00002\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005J\u0010\u0010.\u001a\u00020\u00002\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005J\u0010\u0010/\u001a\u00020\u00002\b\u0010\u0016\u001a\u0004\u0018\u00010\u0005J\u0010\u00100\u001a\u00020\u00002\b\u0010\u0019\u001a\u0004\u0018\u00010\u0005J\u0010\u00101\u001a\u00020\u00002\b\u0010\u001c\u001a\u0004\u0018\u00010\u0005J\u0010\u00102\u001a\u00020\u00002\b\u0010\u001f\u001a\u0004\u0018\u00010\u0005J\u0010\u00103\u001a\u00020\u00002\b\u0010\"\u001a\u0004\u0018\u00010\u0005J\u0010\u00104\u001a\u00020\u00002\b\u0010%\u001a\u0004\u0018\u00010&J\u0006\u00105\u001a\u000206R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\tR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\tR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0007\"\u0004\b\u001e\u0010\tR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0007\"\u0004\b!\u0010\tR\u001c\u0010\"\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0007\"\u0004\b$\u0010\tR\u001c\u0010%\u001a\u0004\u0018\u00010&X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*¨\u00067"}, d2 = {"Lcom/disney/wdpro/service/model/Card$CardBuilder;", "", "<init>", "()V", "cardholderName", "", "getCardholderName$profile_services_release", "()Ljava/lang/String;", "setCardholderName$profile_services_release", "(Ljava/lang/String;)V", "billingAddress", "Lcom/disney/wdpro/service/model/BillingAddress;", "getBillingAddress$profile_services_release", "()Lcom/disney/wdpro/service/model/BillingAddress;", "setBillingAddress$profile_services_release", "(Lcom/disney/wdpro/service/model/BillingAddress;)V", "cvv2", "getCvv2$profile_services_release", "setCvv2$profile_services_release", "cardNumber", "getCardNumber$profile_services_release", "setCardNumber$profile_services_release", "expirationMonth", "getExpirationMonth$profile_services_release", "setExpirationMonth$profile_services_release", "expirationYear", "getExpirationYear$profile_services_release", "setExpirationYear$profile_services_release", "paymentMethodType", "getPaymentMethodType$profile_services_release", "setPaymentMethodType$profile_services_release", "paymentMethodId", "getPaymentMethodId$profile_services_release", "setPaymentMethodId$profile_services_release", "cardType", "getCardType$profile_services_release", "setCardType$profile_services_release", "brandName", "Lcom/disney/wdpro/service/util/CreditCardUtils$BrandName;", "getBrandName$profile_services_release", "()Lcom/disney/wdpro/service/util/CreditCardUtils$BrandName;", "setBrandName$profile_services_release", "(Lcom/disney/wdpro/service/util/CreditCardUtils$BrandName;)V", "setCardholderName", "setBillingAddress", "setCvv2", "setCardNumber", "setExpirationMonth", "setExpirationYear", "setPaymentMethodType", "setPaymentMethodId", "setCardType", "setBrandName", "build", "Lcom/disney/wdpro/service/model/Card;", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class CardBuilder {

        @Nullable
        private BillingAddress billingAddress;

        @Nullable
        private CreditCardUtils.BrandName brandName;

        @Nullable
        private String cardNumber;

        @Nullable
        private String cardType;

        @Nullable
        private String cardholderName;

        @Nullable
        private String cvv2;

        @Nullable
        private String expirationMonth;

        @Nullable
        private String expirationYear;

        @Nullable
        private String paymentMethodId;

        @Nullable
        private String paymentMethodType;

        @NotNull
        public final Card build() {
            return new Card(this);
        }

        @Nullable
        /* JADX INFO: renamed from: getBillingAddress$profile_services_release, reason: from getter */
        public final BillingAddress getBillingAddress() {
            return this.billingAddress;
        }

        @Nullable
        /* JADX INFO: renamed from: getBrandName$profile_services_release, reason: from getter */
        public final CreditCardUtils.BrandName getBrandName() {
            return this.brandName;
        }

        @Nullable
        /* JADX INFO: renamed from: getCardNumber$profile_services_release, reason: from getter */
        public final String getCardNumber() {
            return this.cardNumber;
        }

        @Nullable
        /* JADX INFO: renamed from: getCardType$profile_services_release, reason: from getter */
        public final String getCardType() {
            return this.cardType;
        }

        @Nullable
        /* JADX INFO: renamed from: getCardholderName$profile_services_release, reason: from getter */
        public final String getCardholderName() {
            return this.cardholderName;
        }

        @Nullable
        /* JADX INFO: renamed from: getCvv2$profile_services_release, reason: from getter */
        public final String getCvv2() {
            return this.cvv2;
        }

        @Nullable
        /* JADX INFO: renamed from: getExpirationMonth$profile_services_release, reason: from getter */
        public final String getExpirationMonth() {
            return this.expirationMonth;
        }

        @Nullable
        /* JADX INFO: renamed from: getExpirationYear$profile_services_release, reason: from getter */
        public final String getExpirationYear() {
            return this.expirationYear;
        }

        @Nullable
        /* JADX INFO: renamed from: getPaymentMethodId$profile_services_release, reason: from getter */
        public final String getPaymentMethodId() {
            return this.paymentMethodId;
        }

        @Nullable
        /* JADX INFO: renamed from: getPaymentMethodType$profile_services_release, reason: from getter */
        public final String getPaymentMethodType() {
            return this.paymentMethodType;
        }

        @NotNull
        public final CardBuilder setBillingAddress(@Nullable BillingAddress billingAddress) {
            this.billingAddress = billingAddress;
            return this;
        }

        public final void setBillingAddress$profile_services_release(@Nullable BillingAddress billingAddress) {
            this.billingAddress = billingAddress;
        }

        @NotNull
        public final CardBuilder setBrandName(@Nullable CreditCardUtils.BrandName brandName) {
            this.brandName = brandName;
            return this;
        }

        public final void setBrandName$profile_services_release(@Nullable CreditCardUtils.BrandName brandName) {
            this.brandName = brandName;
        }

        @NotNull
        public final CardBuilder setCardNumber(@Nullable String cardNumber) {
            this.cardNumber = cardNumber;
            return this;
        }

        public final void setCardNumber$profile_services_release(@Nullable String str) {
            this.cardNumber = str;
        }

        @NotNull
        public final CardBuilder setCardType(@Nullable String cardType) {
            this.cardType = cardType;
            return this;
        }

        public final void setCardType$profile_services_release(@Nullable String str) {
            this.cardType = str;
        }

        @NotNull
        public final CardBuilder setCardholderName(@Nullable String cardholderName) {
            this.cardholderName = cardholderName;
            return this;
        }

        public final void setCardholderName$profile_services_release(@Nullable String str) {
            this.cardholderName = str;
        }

        @NotNull
        public final CardBuilder setCvv2(@Nullable String cvv2) {
            this.cvv2 = cvv2;
            return this;
        }

        public final void setCvv2$profile_services_release(@Nullable String str) {
            this.cvv2 = str;
        }

        @NotNull
        public final CardBuilder setExpirationMonth(@Nullable String expirationMonth) {
            this.expirationMonth = expirationMonth;
            return this;
        }

        public final void setExpirationMonth$profile_services_release(@Nullable String str) {
            this.expirationMonth = str;
        }

        @NotNull
        public final CardBuilder setExpirationYear(@Nullable String expirationYear) {
            this.expirationYear = expirationYear;
            return this;
        }

        public final void setExpirationYear$profile_services_release(@Nullable String str) {
            this.expirationYear = str;
        }

        @NotNull
        public final CardBuilder setPaymentMethodId(@Nullable String paymentMethodId) {
            this.paymentMethodId = paymentMethodId;
            return this;
        }

        public final void setPaymentMethodId$profile_services_release(@Nullable String str) {
            this.paymentMethodId = str;
        }

        @NotNull
        public final CardBuilder setPaymentMethodType(@Nullable String paymentMethodType) {
            this.paymentMethodType = paymentMethodType;
            return this;
        }

        public final void setPaymentMethodType$profile_services_release(@Nullable String str) {
            this.paymentMethodType = str;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0007H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/service/model/Card$Companion;", "", "<init>", "()V", "FOUR_DIGITS", "", "builder", "Lcom/disney/wdpro/service/model/Card$CardBuilder;", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Deprecated(message = "This function should no longer be used, since payment method functionality has moved to Wallet UI.")
        @JvmStatic
        @NotNull
        public final CardBuilder builder() {
            return new CardBuilder();
        }

        private Companion() {
        }
    }

    public Card() {
    }

    @Deprecated(message = "This function should no longer be used, since payment method functionality has moved to Wallet UI.")
    @JvmStatic
    @NotNull
    public static final CardBuilder builder() {
        return INSTANCE.builder();
    }

    private final void setCardHolderName(String str) {
        this.cardholderName = str;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type kotlin.Any");
            if (Intrinsics.areEqual(getClass(), obj.getClass())) {
                Card card = (Card) obj;
                if (Intrinsics.areEqual(this.cvv2, card.cvv2) && Intrinsics.areEqual(this.expirationYear, card.expirationYear) && isSameCard(card)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Nullable
    public final BillingAddress getBillingAddress() {
        return this.billingAddress;
    }

    @Nullable
    public final CreditCardUtils.BrandName getBrandName() {
        return this.brandName;
    }

    @Nullable
    /* JADX INFO: renamed from: getCardHolderName, reason: from getter */
    public final String getCardholderName() {
        return this.cardholderName;
    }

    @Nullable
    public final String getCardNumber() {
        return this.cardNumber;
    }

    @Nullable
    public final String getCardNumberLastFourDigits() {
        String str = this.cardNumber;
        if (str != null) {
            return StringsKt.takeLast(str, 4);
        }
        return null;
    }

    @Nullable
    public final String getCardNumberMasked() {
        String cardNumberLastFourDigits = getCardNumberLastFourDigits();
        if (cardNumberLastFourDigits == null) {
            return null;
        }
        return "xxxxxxxxxxxx" + cardNumberLastFourDigits;
    }

    @Nullable
    public final String getCardType() {
        return this.cardType;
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
    public final String getPaymentMethodId() {
        return this.paymentMethodId;
    }

    @Nullable
    public final String getPaymentMethodType() {
        return this.paymentMethodType;
    }

    public int hashCode() {
        return o.b(new Object[]{this.billingAddress, this.cardNumber, this.cardType, this.cardholderName, this.cvv2, this.expirationMonth, this.expirationYear, this.paymentMethodType});
    }

    public final boolean isCardMasked() {
        String str = this.cardNumber;
        Intrinsics.checkNotNull(str);
        return CreditCardUtils.isCardMasked(str);
    }

    @Deprecated(message = "This function should no longer be used, since payment method functionality has moved to Wallet UI.")
    public final boolean isSameCard(@NotNull Card other) {
        Intrinsics.checkNotNullParameter(other, "other");
        String str = this.expirationYear;
        Intrinsics.checkNotNull(str);
        String strEnsureTwoDigitYear = CreditCardUtils.ensureTwoDigitYear(str);
        String str2 = other.expirationYear;
        Intrinsics.checkNotNull(str2);
        String strEnsureTwoDigitYear2 = CreditCardUtils.ensureTwoDigitYear(str2);
        CreditCardUtils.CreditCardType.Companion companion = CreditCardUtils.CreditCardType.INSTANCE;
        CreditCardUtils.CreditCardType fromName = companion.getFromName(this.cardType);
        if (fromName == null) {
            fromName = companion.getFromShortName(this.cardType);
        }
        CreditCardUtils.CreditCardType fromName2 = companion.getFromName(other.cardType);
        if (fromName2 == null) {
            fromName2 = companion.getFromShortName(other.cardType);
        }
        return Intrinsics.areEqual(this.billingAddress, other.billingAddress) && Intrinsics.areEqual(this.cardNumber, other.cardNumber) && Intrinsics.areEqual(this.cardholderName, other.cardholderName) && Intrinsics.areEqual(this.expirationMonth, other.expirationMonth) && Intrinsics.areEqual(this.paymentMethodType, other.paymentMethodType) && Intrinsics.areEqual(strEnsureTwoDigitYear, strEnsureTwoDigitYear2) && fromName == fromName2;
    }

    public final void setBrandName(@Nullable CreditCardUtils.BrandName brandName) {
        this.brandName = brandName;
    }

    public final void setCardType(@Nullable String str) {
        this.cardType = str;
    }

    @NotNull
    public String toString() {
        String string = m.c(this).d("cardHolderName", this.cardholderName).d("expirationYear", this.expirationYear).d("billingAddress", this.billingAddress).d("cvv2", "not shown").d(this.cardNumber, getCardNumberLastFourDigits()).d("expirationMonth", this.expirationMonth).d("expirationYear", this.expirationYear).d("paymentMethodType", this.paymentMethodType).d("paymentMethodId", this.paymentMethodId).d("cardTpye", this.cardType).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Deprecated(message = "This constructor should no longer be used, since payment method functionality has moved to Wallet UI.")
    public Card(@Nullable String str, @Nullable BillingAddress billingAddress, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7) {
        this.cardholderName = str;
        this.billingAddress = billingAddress;
        this.cvv2 = str2;
        this.cardNumber = str3;
        this.expirationMonth = str4;
        this.expirationYear = str5;
        this.paymentMethodType = str6;
        this.cardType = str7;
    }

    @Deprecated(message = "This constructor should no longer be used, since payment method functionality has moved to Wallet UI.")
    public Card(@NotNull CardBuilder cardBuilder) {
        Intrinsics.checkNotNullParameter(cardBuilder, "builder");
        this.cardholderName = cardBuilder.getCardholderName();
        this.billingAddress = cardBuilder.getBillingAddress();
        this.cvv2 = cardBuilder.getCvv2();
        this.cardNumber = cardBuilder.getCardNumber();
        this.expirationMonth = cardBuilder.getExpirationMonth();
        this.expirationYear = cardBuilder.getExpirationYear();
        this.paymentMethodType = cardBuilder.getPaymentMethodType();
        this.paymentMethodId = cardBuilder.getPaymentMethodId();
        this.cardType = cardBuilder.getCardType();
        this.brandName = cardBuilder.getBrandName();
    }
}
