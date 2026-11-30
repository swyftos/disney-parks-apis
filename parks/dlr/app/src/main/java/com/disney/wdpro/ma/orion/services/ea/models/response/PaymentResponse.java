package com.disney.wdpro.ma.orion.services.ea.models.response;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0012J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003JV\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\r¨\u0006#"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/PaymentResponse;", "", "issuer", "", "maskedCardNumber", "authCode", "rrn", "amount", "", "displayAmount", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;)V", "getIssuer", "()Ljava/lang/String;", "getMaskedCardNumber", "getAuthCode", "getRrn", "getAmount", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getDisplayAmount", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;)Lcom/disney/wdpro/ma/orion/services/ea/models/response/PaymentResponse;", "equals", "", "other", "hashCode", "", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PaymentResponse {

    @Nullable
    private final Float amount;

    @Nullable
    private final String authCode;

    @Nullable
    private final String displayAmount;

    @Nullable
    private final String issuer;

    @Nullable
    private final String maskedCardNumber;

    @Nullable
    private final String rrn;

    public PaymentResponse(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable Float f, @Nullable String str5) {
        this.issuer = str;
        this.maskedCardNumber = str2;
        this.authCode = str3;
        this.rrn = str4;
        this.amount = f;
        this.displayAmount = str5;
    }

    public static /* synthetic */ PaymentResponse copy$default(PaymentResponse paymentResponse, String str, String str2, String str3, String str4, Float f, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = paymentResponse.issuer;
        }
        if ((i & 2) != 0) {
            str2 = paymentResponse.maskedCardNumber;
        }
        if ((i & 4) != 0) {
            str3 = paymentResponse.authCode;
        }
        if ((i & 8) != 0) {
            str4 = paymentResponse.rrn;
        }
        if ((i & 16) != 0) {
            f = paymentResponse.amount;
        }
        if ((i & 32) != 0) {
            str5 = paymentResponse.displayAmount;
        }
        Float f2 = f;
        String str6 = str5;
        return paymentResponse.copy(str, str2, str3, str4, f2, str6);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getIssuer() {
        return this.issuer;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMaskedCardNumber() {
        return this.maskedCardNumber;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAuthCode() {
        return this.authCode;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRrn() {
        return this.rrn;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Float getAmount() {
        return this.amount;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getDisplayAmount() {
        return this.displayAmount;
    }

    @NotNull
    public final PaymentResponse copy(@Nullable String issuer, @Nullable String maskedCardNumber, @Nullable String authCode, @Nullable String rrn, @Nullable Float amount, @Nullable String displayAmount) {
        return new PaymentResponse(issuer, maskedCardNumber, authCode, rrn, amount, displayAmount);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentResponse)) {
            return false;
        }
        PaymentResponse paymentResponse = (PaymentResponse) other;
        return Intrinsics.areEqual(this.issuer, paymentResponse.issuer) && Intrinsics.areEqual(this.maskedCardNumber, paymentResponse.maskedCardNumber) && Intrinsics.areEqual(this.authCode, paymentResponse.authCode) && Intrinsics.areEqual(this.rrn, paymentResponse.rrn) && Intrinsics.areEqual(this.amount, paymentResponse.amount) && Intrinsics.areEqual(this.displayAmount, paymentResponse.displayAmount);
    }

    @Nullable
    public final Float getAmount() {
        return this.amount;
    }

    @Nullable
    public final String getAuthCode() {
        return this.authCode;
    }

    @Nullable
    public final String getDisplayAmount() {
        return this.displayAmount;
    }

    @Nullable
    public final String getIssuer() {
        return this.issuer;
    }

    @Nullable
    public final String getMaskedCardNumber() {
        return this.maskedCardNumber;
    }

    @Nullable
    public final String getRrn() {
        return this.rrn;
    }

    public int hashCode() {
        String str = this.issuer;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.maskedCardNumber;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.authCode;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.rrn;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Float f = this.amount;
        int iHashCode5 = (iHashCode4 + (f == null ? 0 : f.hashCode())) * 31;
        String str5 = this.displayAmount;
        return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PaymentResponse(issuer=" + this.issuer + ", maskedCardNumber=" + this.maskedCardNumber + ", authCode=" + this.authCode + ", rrn=" + this.rrn + ", amount=" + this.amount + ", displayAmount=" + this.displayAmount + ")";
    }
}
