package com.disney.wdpro.paymentsui.model;

import com.disney.wdpro.payments.models.Address;
import com.disney.wdpro.payments.models.Phone;
import com.disney.wdpro.payments.models.enums.CardTypeEnum;
import com.disney.wdpro.payments.models.enums.IssuerNameEnum;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.athome.utils.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BasicCardDetails.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b$\b\u0086\b\u0018\u00002\u00020\u0001Bm\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0002\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001c\u001a\u00020\u00122\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\u0017R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b \u0010\u0017R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010$\u001a\u0004\b%\u0010&R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u001e\u001a\u0004\b'\u0010\u0017R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010(\u001a\u0004\b)\u0010*R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u0010+\u001a\u0004\b,\u0010-R\"\u0010\u000f\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\"\u0010\u0010\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010.\u001a\u0004\b3\u00100\"\u0004\b4\u00102R\"\u0010\u0011\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u001e\u001a\u0004\b5\u0010\u0017\"\u0004\b6\u00107R\"\u0010\u0013\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u00108\u001a\u0004\b\u0013\u00109\"\u0004\b:\u0010;¨\u0006<"}, d2 = {"Lcom/disney/wdpro/paymentsui/model/BasicCardDetails;", "", "", "maskedCardNumber", "cardHolderName", "Lcom/disney/wdpro/payments/models/Phone;", "phoneNumber", "Lcom/disney/wdpro/payments/models/Address;", "billingAddress", "expirationDate", "Lcom/disney/wdpro/payments/models/enums/CardTypeEnum;", Constants.CARD_TYPE, "Lcom/disney/wdpro/payments/models/enums/IssuerNameEnum;", "issuer", "", AnalyticsConstants.BALANCE, "appliedAmount", "cardProductName", "", "isStoredCard", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/payments/models/Phone;Lcom/disney/wdpro/payments/models/Address;Ljava/lang/String;Lcom/disney/wdpro/payments/models/enums/CardTypeEnum;Lcom/disney/wdpro/payments/models/enums/IssuerNameEnum;DDLjava/lang/String;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getMaskedCardNumber", "getCardHolderName", "Lcom/disney/wdpro/payments/models/Phone;", "getPhoneNumber", "()Lcom/disney/wdpro/payments/models/Phone;", "Lcom/disney/wdpro/payments/models/Address;", "getBillingAddress", "()Lcom/disney/wdpro/payments/models/Address;", "getExpirationDate", "Lcom/disney/wdpro/payments/models/enums/CardTypeEnum;", "getCardType", "()Lcom/disney/wdpro/payments/models/enums/CardTypeEnum;", "Lcom/disney/wdpro/payments/models/enums/IssuerNameEnum;", "getIssuer", "()Lcom/disney/wdpro/payments/models/enums/IssuerNameEnum;", "D", "getBalance", "()D", "setBalance", "(D)V", "getAppliedAmount", "setAppliedAmount", "getCardProductName", "setCardProductName", "(Ljava/lang/String;)V", "Z", "()Z", "setStoredCard", "(Z)V", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class BasicCardDetails {
    private double appliedAmount;
    private double balance;
    private final Address billingAddress;
    private final String cardHolderName;
    private String cardProductName;
    private final CardTypeEnum cardType;
    private final String expirationDate;
    private boolean isStoredCard;
    private final IssuerNameEnum issuer;
    private final String maskedCardNumber;
    private final Phone phoneNumber;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BasicCardDetails)) {
            return false;
        }
        BasicCardDetails basicCardDetails = (BasicCardDetails) other;
        return Intrinsics.areEqual(this.maskedCardNumber, basicCardDetails.maskedCardNumber) && Intrinsics.areEqual(this.cardHolderName, basicCardDetails.cardHolderName) && Intrinsics.areEqual(this.phoneNumber, basicCardDetails.phoneNumber) && Intrinsics.areEqual(this.billingAddress, basicCardDetails.billingAddress) && Intrinsics.areEqual(this.expirationDate, basicCardDetails.expirationDate) && this.cardType == basicCardDetails.cardType && this.issuer == basicCardDetails.issuer && Double.compare(this.balance, basicCardDetails.balance) == 0 && Double.compare(this.appliedAmount, basicCardDetails.appliedAmount) == 0 && Intrinsics.areEqual(this.cardProductName, basicCardDetails.cardProductName) && this.isStoredCard == basicCardDetails.isStoredCard;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v21, types: [int] */
    /* JADX WARN: Type inference failed for: r3v2, types: [int] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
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
        int iHashCode6 = (((((((iHashCode5 + (issuerNameEnum != null ? issuerNameEnum.hashCode() : 0)) * 31) + Double.hashCode(this.balance)) * 31) + Double.hashCode(this.appliedAmount)) * 31) + this.cardProductName.hashCode()) * 31;
        boolean z = this.isStoredCard;
        ?? r3 = z;
        if (z) {
            r3 = 1;
        }
        return iHashCode6 + r3;
    }

    public String toString() {
        return "BasicCardDetails(maskedCardNumber=" + this.maskedCardNumber + ", cardHolderName=" + this.cardHolderName + ", phoneNumber=" + this.phoneNumber + ", billingAddress=" + this.billingAddress + ", expirationDate=" + this.expirationDate + ", cardType=" + this.cardType + ", issuer=" + this.issuer + ", balance=" + this.balance + ", appliedAmount=" + this.appliedAmount + ", cardProductName=" + this.cardProductName + ", isStoredCard=" + this.isStoredCard + ')';
    }

    public BasicCardDetails(String maskedCardNumber, String str, Phone phone, Address address, String str2, CardTypeEnum cardType, IssuerNameEnum issuerNameEnum, double d, double d2, String cardProductName, boolean z) {
        Intrinsics.checkNotNullParameter(maskedCardNumber, "maskedCardNumber");
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        Intrinsics.checkNotNullParameter(cardProductName, "cardProductName");
        this.maskedCardNumber = maskedCardNumber;
        this.cardHolderName = str;
        this.phoneNumber = phone;
        this.billingAddress = address;
        this.expirationDate = str2;
        this.cardType = cardType;
        this.issuer = issuerNameEnum;
        this.balance = d;
        this.appliedAmount = d2;
        this.cardProductName = cardProductName;
        this.isStoredCard = z;
    }

    public /* synthetic */ BasicCardDetails(String str, String str2, Phone phone, Address address, String str3, CardTypeEnum cardTypeEnum, IssuerNameEnum issuerNameEnum, double d, double d2, String str4, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, phone, address, str3, cardTypeEnum, issuerNameEnum, (i & 128) != 0 ? 0.0d : d, (i & 256) != 0 ? 0.0d : d2, str4, z);
    }
}
