package com.disney.wdpro.ma.orion.domain.repositories.planning.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\bHÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006!"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PaymentResponseDomainModel;", "", "issuer", "", "maskedCardNumber", "authCode", "rrn", "amount", "", "displayAmount", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;FLjava/lang/String;)V", "getIssuer", "()Ljava/lang/String;", "getMaskedCardNumber", "getAuthCode", "getRrn", "getAmount", "()F", "getDisplayAmount", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PaymentResponseDomainModel {
    private final float amount;

    @NotNull
    private final String authCode;

    @NotNull
    private final String displayAmount;

    @NotNull
    private final String issuer;

    @NotNull
    private final String maskedCardNumber;

    @NotNull
    private final String rrn;

    public PaymentResponseDomainModel(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, float f, @NotNull String str5) {
        Intrinsics.checkNotNullParameter(str, "issuer");
        Intrinsics.checkNotNullParameter(str2, "maskedCardNumber");
        Intrinsics.checkNotNullParameter(str3, "authCode");
        Intrinsics.checkNotNullParameter(str4, "rrn");
        Intrinsics.checkNotNullParameter(str5, "displayAmount");
        this.issuer = str;
        this.maskedCardNumber = str2;
        this.authCode = str3;
        this.rrn = str4;
        this.amount = f;
        this.displayAmount = str5;
    }

    public static /* synthetic */ PaymentResponseDomainModel copy$default(PaymentResponseDomainModel paymentResponseDomainModel, String str, String str2, String str3, String str4, float f, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = paymentResponseDomainModel.issuer;
        }
        if ((i & 2) != 0) {
            str2 = paymentResponseDomainModel.maskedCardNumber;
        }
        if ((i & 4) != 0) {
            str3 = paymentResponseDomainModel.authCode;
        }
        if ((i & 8) != 0) {
            str4 = paymentResponseDomainModel.rrn;
        }
        if ((i & 16) != 0) {
            f = paymentResponseDomainModel.amount;
        }
        if ((i & 32) != 0) {
            str5 = paymentResponseDomainModel.displayAmount;
        }
        float f2 = f;
        String str6 = str5;
        return paymentResponseDomainModel.copy(str, str2, str3, str4, f2, str6);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getIssuer() {
        return this.issuer;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMaskedCardNumber() {
        return this.maskedCardNumber;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAuthCode() {
        return this.authCode;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRrn() {
        return this.rrn;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final float getAmount() {
        return this.amount;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getDisplayAmount() {
        return this.displayAmount;
    }

    @NotNull
    public final PaymentResponseDomainModel copy(@NotNull String issuer, @NotNull String maskedCardNumber, @NotNull String authCode, @NotNull String rrn, float amount, @NotNull String displayAmount) {
        Intrinsics.checkNotNullParameter(issuer, "issuer");
        Intrinsics.checkNotNullParameter(maskedCardNumber, "maskedCardNumber");
        Intrinsics.checkNotNullParameter(authCode, "authCode");
        Intrinsics.checkNotNullParameter(rrn, "rrn");
        Intrinsics.checkNotNullParameter(displayAmount, "displayAmount");
        return new PaymentResponseDomainModel(issuer, maskedCardNumber, authCode, rrn, amount, displayAmount);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentResponseDomainModel)) {
            return false;
        }
        PaymentResponseDomainModel paymentResponseDomainModel = (PaymentResponseDomainModel) other;
        return Intrinsics.areEqual(this.issuer, paymentResponseDomainModel.issuer) && Intrinsics.areEqual(this.maskedCardNumber, paymentResponseDomainModel.maskedCardNumber) && Intrinsics.areEqual(this.authCode, paymentResponseDomainModel.authCode) && Intrinsics.areEqual(this.rrn, paymentResponseDomainModel.rrn) && Float.compare(this.amount, paymentResponseDomainModel.amount) == 0 && Intrinsics.areEqual(this.displayAmount, paymentResponseDomainModel.displayAmount);
    }

    public final float getAmount() {
        return this.amount;
    }

    @NotNull
    public final String getAuthCode() {
        return this.authCode;
    }

    @NotNull
    public final String getDisplayAmount() {
        return this.displayAmount;
    }

    @NotNull
    public final String getIssuer() {
        return this.issuer;
    }

    @NotNull
    public final String getMaskedCardNumber() {
        return this.maskedCardNumber;
    }

    @NotNull
    public final String getRrn() {
        return this.rrn;
    }

    public int hashCode() {
        return (((((((((this.issuer.hashCode() * 31) + this.maskedCardNumber.hashCode()) * 31) + this.authCode.hashCode()) * 31) + this.rrn.hashCode()) * 31) + Float.hashCode(this.amount)) * 31) + this.displayAmount.hashCode();
    }

    @NotNull
    public String toString() {
        return "PaymentResponseDomainModel(issuer=" + this.issuer + ", maskedCardNumber=" + this.maskedCardNumber + ", authCode=" + this.authCode + ", rrn=" + this.rrn + ", amount=" + this.amount + ", displayAmount=" + this.displayAmount + ")";
    }
}
