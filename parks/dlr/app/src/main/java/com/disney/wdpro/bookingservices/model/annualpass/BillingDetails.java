package com.disney.wdpro.bookingservices.model.annualpass;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003JO\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006\""}, d2 = {"Lcom/disney/wdpro/bookingservices/model/annualpass/BillingDetails;", "Ljava/io/Serializable;", "billingPhone", "", "cardNumber", "expirationDate", "billingAddress", "Lcom/disney/wdpro/bookingservices/model/annualpass/BillingAddress;", "issuerName", "cardholderName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/bookingservices/model/annualpass/BillingAddress;Ljava/lang/String;Ljava/lang/String;)V", "getBillingPhone", "()Ljava/lang/String;", "getCardNumber", "getExpirationDate", "getBillingAddress", "()Lcom/disney/wdpro/bookingservices/model/annualpass/BillingAddress;", "getIssuerName", "getCardholderName", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class BillingDetails implements Serializable {

    @NotNull
    private final BillingAddress billingAddress;

    @Nullable
    private final String billingPhone;

    @Nullable
    private final String cardNumber;

    @Nullable
    private final String cardholderName;

    @Nullable
    private final String expirationDate;

    @Nullable
    private final String issuerName;

    public BillingDetails(@Nullable String str, @Nullable String str2, @Nullable String str3, @NotNull BillingAddress billingAddress, @Nullable String str4, @Nullable String str5) {
        Intrinsics.checkNotNullParameter(billingAddress, "billingAddress");
        this.billingPhone = str;
        this.cardNumber = str2;
        this.expirationDate = str3;
        this.billingAddress = billingAddress;
        this.issuerName = str4;
        this.cardholderName = str5;
    }

    public static /* synthetic */ BillingDetails copy$default(BillingDetails billingDetails, String str, String str2, String str3, BillingAddress billingAddress, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = billingDetails.billingPhone;
        }
        if ((i & 2) != 0) {
            str2 = billingDetails.cardNumber;
        }
        if ((i & 4) != 0) {
            str3 = billingDetails.expirationDate;
        }
        if ((i & 8) != 0) {
            billingAddress = billingDetails.billingAddress;
        }
        if ((i & 16) != 0) {
            str4 = billingDetails.issuerName;
        }
        if ((i & 32) != 0) {
            str5 = billingDetails.cardholderName;
        }
        String str6 = str4;
        String str7 = str5;
        return billingDetails.copy(str, str2, str3, billingAddress, str6, str7);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBillingPhone() {
        return this.billingPhone;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCardNumber() {
        return this.cardNumber;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getExpirationDate() {
        return this.expirationDate;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final BillingAddress getBillingAddress() {
        return this.billingAddress;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getIssuerName() {
        return this.issuerName;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCardholderName() {
        return this.cardholderName;
    }

    @NotNull
    public final BillingDetails copy(@Nullable String billingPhone, @Nullable String cardNumber, @Nullable String expirationDate, @NotNull BillingAddress billingAddress, @Nullable String issuerName, @Nullable String cardholderName) {
        Intrinsics.checkNotNullParameter(billingAddress, "billingAddress");
        return new BillingDetails(billingPhone, cardNumber, expirationDate, billingAddress, issuerName, cardholderName);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BillingDetails)) {
            return false;
        }
        BillingDetails billingDetails = (BillingDetails) other;
        return Intrinsics.areEqual(this.billingPhone, billingDetails.billingPhone) && Intrinsics.areEqual(this.cardNumber, billingDetails.cardNumber) && Intrinsics.areEqual(this.expirationDate, billingDetails.expirationDate) && Intrinsics.areEqual(this.billingAddress, billingDetails.billingAddress) && Intrinsics.areEqual(this.issuerName, billingDetails.issuerName) && Intrinsics.areEqual(this.cardholderName, billingDetails.cardholderName);
    }

    @NotNull
    public final BillingAddress getBillingAddress() {
        return this.billingAddress;
    }

    @Nullable
    public final String getBillingPhone() {
        return this.billingPhone;
    }

    @Nullable
    public final String getCardNumber() {
        return this.cardNumber;
    }

    @Nullable
    public final String getCardholderName() {
        return this.cardholderName;
    }

    @Nullable
    public final String getExpirationDate() {
        return this.expirationDate;
    }

    @Nullable
    public final String getIssuerName() {
        return this.issuerName;
    }

    public int hashCode() {
        String str = this.billingPhone;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.cardNumber;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.expirationDate;
        int iHashCode3 = (((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.billingAddress.hashCode()) * 31;
        String str4 = this.issuerName;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.cardholderName;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "BillingDetails(billingPhone=" + this.billingPhone + ", cardNumber=" + this.cardNumber + ", expirationDate=" + this.expirationDate + ", billingAddress=" + this.billingAddress + ", issuerName=" + this.issuerName + ", cardholderName=" + this.cardholderName + ")";
    }
}
