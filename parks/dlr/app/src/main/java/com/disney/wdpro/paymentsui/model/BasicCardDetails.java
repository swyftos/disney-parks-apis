package com.disney.wdpro.paymentsui.model;

import com.disney.wdpro.payments.models.Address;
import com.disney.wdpro.payments.models.Phone;
import com.disney.wdpro.payments.models.enums.CardTypeEnum;
import com.disney.wdpro.payments.models.enums.IssuerNameEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b)\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bm\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00103\u001a\u00020\u000bHÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\rHÆ\u0003J\t\u00105\u001a\u00020\u000fHÆ\u0003J\t\u00106\u001a\u00020\u000fHÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0013HÆ\u0003J\u0081\u0001\u00109\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u0013HÆ\u0001J\u0013\u0010:\u001a\u00020\u00132\b\u0010;\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010<\u001a\u00020=HÖ\u0001J\t\u0010>\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001a\u0010\u0010\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010#\"\u0004\b'\u0010%R\u001a\u0010\u0011\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0017\"\u0004\b)\u0010*R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010+\"\u0004\b,\u0010-¨\u0006?"}, d2 = {"Lcom/disney/wdpro/paymentsui/model/BasicCardDetails;", "", "maskedCardNumber", "", "cardHolderName", "phoneNumber", "Lcom/disney/wdpro/payments/models/Phone;", "billingAddress", "Lcom/disney/wdpro/payments/models/Address;", "expirationDate", "cardType", "Lcom/disney/wdpro/payments/models/enums/CardTypeEnum;", "issuer", "Lcom/disney/wdpro/payments/models/enums/IssuerNameEnum;", "balance", "", "appliedAmount", "cardProductName", "isStoredCard", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/payments/models/Phone;Lcom/disney/wdpro/payments/models/Address;Ljava/lang/String;Lcom/disney/wdpro/payments/models/enums/CardTypeEnum;Lcom/disney/wdpro/payments/models/enums/IssuerNameEnum;DDLjava/lang/String;Z)V", "getMaskedCardNumber", "()Ljava/lang/String;", "getCardHolderName", "getPhoneNumber", "()Lcom/disney/wdpro/payments/models/Phone;", "getBillingAddress", "()Lcom/disney/wdpro/payments/models/Address;", "getExpirationDate", "getCardType", "()Lcom/disney/wdpro/payments/models/enums/CardTypeEnum;", "getIssuer", "()Lcom/disney/wdpro/payments/models/enums/IssuerNameEnum;", "getBalance", "()D", "setBalance", "(D)V", "getAppliedAmount", "setAppliedAmount", "getCardProductName", "setCardProductName", "(Ljava/lang/String;)V", "()Z", "setStoredCard", "(Z)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "other", "hashCode", "", "toString", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class BasicCardDetails {
    private double appliedAmount;
    private double balance;

    @Nullable
    private final Address billingAddress;

    @Nullable
    private final String cardHolderName;

    @NotNull
    private String cardProductName;

    @NotNull
    private final CardTypeEnum cardType;

    @Nullable
    private final String expirationDate;
    private boolean isStoredCard;

    @Nullable
    private final IssuerNameEnum issuer;

    @NotNull
    private final String maskedCardNumber;

    @Nullable
    private final Phone phoneNumber;

    public BasicCardDetails(@NotNull String str, @Nullable String str2, @Nullable Phone phone, @Nullable Address address, @Nullable String str3, @NotNull CardTypeEnum cardTypeEnum, @Nullable IssuerNameEnum issuerNameEnum, double d, double d2, @NotNull String str4, boolean z) {
        Intrinsics.checkNotNullParameter(str, "maskedCardNumber");
        Intrinsics.checkNotNullParameter(cardTypeEnum, "cardType");
        Intrinsics.checkNotNullParameter(str4, "cardProductName");
        this.maskedCardNumber = str;
        this.cardHolderName = str2;
        this.phoneNumber = phone;
        this.billingAddress = address;
        this.expirationDate = str3;
        this.cardType = cardTypeEnum;
        this.issuer = issuerNameEnum;
        this.balance = d;
        this.appliedAmount = d2;
        this.cardProductName = str4;
        this.isStoredCard = z;
    }

    public static /* synthetic */ BasicCardDetails copy$default(BasicCardDetails basicCardDetails, String str, String str2, Phone phone, Address address, String str3, CardTypeEnum cardTypeEnum, IssuerNameEnum issuerNameEnum, double d, double d2, String str4, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = basicCardDetails.maskedCardNumber;
        }
        return basicCardDetails.copy(str, (i & 2) != 0 ? basicCardDetails.cardHolderName : str2, (i & 4) != 0 ? basicCardDetails.phoneNumber : phone, (i & 8) != 0 ? basicCardDetails.billingAddress : address, (i & 16) != 0 ? basicCardDetails.expirationDate : str3, (i & 32) != 0 ? basicCardDetails.cardType : cardTypeEnum, (i & 64) != 0 ? basicCardDetails.issuer : issuerNameEnum, (i & 128) != 0 ? basicCardDetails.balance : d, (i & 256) != 0 ? basicCardDetails.appliedAmount : d2, (i & 512) != 0 ? basicCardDetails.cardProductName : str4, (i & 1024) != 0 ? basicCardDetails.isStoredCard : z);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMaskedCardNumber() {
        return this.maskedCardNumber;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getCardProductName() {
        return this.cardProductName;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getIsStoredCard() {
        return this.isStoredCard;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCardHolderName() {
        return this.cardHolderName;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Phone getPhoneNumber() {
        return this.phoneNumber;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Address getBillingAddress() {
        return this.billingAddress;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getExpirationDate() {
        return this.expirationDate;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final CardTypeEnum getCardType() {
        return this.cardType;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final IssuerNameEnum getIssuer() {
        return this.issuer;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final double getBalance() {
        return this.balance;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final double getAppliedAmount() {
        return this.appliedAmount;
    }

    @NotNull
    public final BasicCardDetails copy(@NotNull String maskedCardNumber, @Nullable String cardHolderName, @Nullable Phone phoneNumber, @Nullable Address billingAddress, @Nullable String expirationDate, @NotNull CardTypeEnum cardType, @Nullable IssuerNameEnum issuer, double balance, double appliedAmount, @NotNull String cardProductName, boolean isStoredCard) {
        Intrinsics.checkNotNullParameter(maskedCardNumber, "maskedCardNumber");
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        Intrinsics.checkNotNullParameter(cardProductName, "cardProductName");
        return new BasicCardDetails(maskedCardNumber, cardHolderName, phoneNumber, billingAddress, expirationDate, cardType, issuer, balance, appliedAmount, cardProductName, isStoredCard);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BasicCardDetails)) {
            return false;
        }
        BasicCardDetails basicCardDetails = (BasicCardDetails) other;
        return Intrinsics.areEqual(this.maskedCardNumber, basicCardDetails.maskedCardNumber) && Intrinsics.areEqual(this.cardHolderName, basicCardDetails.cardHolderName) && Intrinsics.areEqual(this.phoneNumber, basicCardDetails.phoneNumber) && Intrinsics.areEqual(this.billingAddress, basicCardDetails.billingAddress) && Intrinsics.areEqual(this.expirationDate, basicCardDetails.expirationDate) && this.cardType == basicCardDetails.cardType && this.issuer == basicCardDetails.issuer && Double.compare(this.balance, basicCardDetails.balance) == 0 && Double.compare(this.appliedAmount, basicCardDetails.appliedAmount) == 0 && Intrinsics.areEqual(this.cardProductName, basicCardDetails.cardProductName) && this.isStoredCard == basicCardDetails.isStoredCard;
    }

    public final double getAppliedAmount() {
        return this.appliedAmount;
    }

    public final double getBalance() {
        return this.balance;
    }

    @Nullable
    public final Address getBillingAddress() {
        return this.billingAddress;
    }

    @Nullable
    public final String getCardHolderName() {
        return this.cardHolderName;
    }

    @NotNull
    public final String getCardProductName() {
        return this.cardProductName;
    }

    @NotNull
    public final CardTypeEnum getCardType() {
        return this.cardType;
    }

    @Nullable
    public final String getExpirationDate() {
        return this.expirationDate;
    }

    @Nullable
    public final IssuerNameEnum getIssuer() {
        return this.issuer;
    }

    @NotNull
    public final String getMaskedCardNumber() {
        return this.maskedCardNumber;
    }

    @Nullable
    public final Phone getPhoneNumber() {
        return this.phoneNumber;
    }

    public int hashCode() {
        int iHashCode = this.maskedCardNumber.hashCode() * 31;
        String str = this.cardHolderName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Phone phone = this.phoneNumber;
        int iHashCode3 = (iHashCode2 + (phone == null ? 0 : phone.hashCode())) * 31;
        Address address = this.billingAddress;
        int iHashCode4 = (iHashCode3 + (address == null ? 0 : address.hashCode())) * 31;
        String str2 = this.expirationDate;
        int iHashCode5 = (((iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.cardType.hashCode()) * 31;
        IssuerNameEnum issuerNameEnum = this.issuer;
        return ((((((((iHashCode5 + (issuerNameEnum != null ? issuerNameEnum.hashCode() : 0)) * 31) + Double.hashCode(this.balance)) * 31) + Double.hashCode(this.appliedAmount)) * 31) + this.cardProductName.hashCode()) * 31) + Boolean.hashCode(this.isStoredCard);
    }

    public final boolean isStoredCard() {
        return this.isStoredCard;
    }

    public final void setAppliedAmount(double d) {
        this.appliedAmount = d;
    }

    public final void setBalance(double d) {
        this.balance = d;
    }

    public final void setCardProductName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.cardProductName = str;
    }

    public final void setStoredCard(boolean z) {
        this.isStoredCard = z;
    }

    @NotNull
    public String toString() {
        return "BasicCardDetails(maskedCardNumber=" + this.maskedCardNumber + ", cardHolderName=" + this.cardHolderName + ", phoneNumber=" + this.phoneNumber + ", billingAddress=" + this.billingAddress + ", expirationDate=" + this.expirationDate + ", cardType=" + this.cardType + ", issuer=" + this.issuer + ", balance=" + this.balance + ", appliedAmount=" + this.appliedAmount + ", cardProductName=" + this.cardProductName + ", isStoredCard=" + this.isStoredCard + ")";
    }

    public /* synthetic */ BasicCardDetails(String str, String str2, Phone phone, Address address, String str3, CardTypeEnum cardTypeEnum, IssuerNameEnum issuerNameEnum, double d, double d2, String str4, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, phone, address, str3, cardTypeEnum, issuerNameEnum, (i & 128) != 0 ? 0.0d : d, (i & 256) != 0 ? 0.0d : d2, str4, z);
    }
}
