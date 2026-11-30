package com.disney.wdpro.commercecheckout.ui.mvp.presenters.model;

import com.disney.wdpro.service.util.CreditCardUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003JK\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006!"}, d2 = {"Lcom/disney/wdpro/commercecheckout/ui/mvp/presenters/model/CreditCardInfo;", "", "creditCardInfoString", "", "creditCardType", "Lcom/disney/wdpro/service/util/CreditCardUtils$CreditCardType;", "creditCardIssuerName", "amountCharged", "monthlyPaymentAmount", "creditCardEnding", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/service/util/CreditCardUtils$CreditCardType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCreditCardInfoString", "()Ljava/lang/String;", "getCreditCardType", "()Lcom/disney/wdpro/service/util/CreditCardUtils$CreditCardType;", "getCreditCardIssuerName", "getAmountCharged", "getMonthlyPaymentAmount", "getCreditCardEnding", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "commerce-checkout-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CreditCardInfo {

    @NotNull
    private final String amountCharged;

    @NotNull
    private final String creditCardEnding;

    @NotNull
    private final String creditCardInfoString;

    @Nullable
    private final String creditCardIssuerName;

    @Nullable
    private final CreditCardUtils.CreditCardType creditCardType;

    @Nullable
    private final String monthlyPaymentAmount;

    public CreditCardInfo(@NotNull String str, @Nullable CreditCardUtils.CreditCardType creditCardType, @Nullable String str2, @NotNull String str3, @Nullable String str4, @NotNull String str5) {
        Intrinsics.checkNotNullParameter(str, "creditCardInfoString");
        Intrinsics.checkNotNullParameter(str3, "amountCharged");
        Intrinsics.checkNotNullParameter(str5, "creditCardEnding");
        this.creditCardInfoString = str;
        this.creditCardType = creditCardType;
        this.creditCardIssuerName = str2;
        this.amountCharged = str3;
        this.monthlyPaymentAmount = str4;
        this.creditCardEnding = str5;
    }

    public static /* synthetic */ CreditCardInfo copy$default(CreditCardInfo creditCardInfo, String str, CreditCardUtils.CreditCardType creditCardType, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = creditCardInfo.creditCardInfoString;
        }
        if ((i & 2) != 0) {
            creditCardType = creditCardInfo.creditCardType;
        }
        if ((i & 4) != 0) {
            str2 = creditCardInfo.creditCardIssuerName;
        }
        if ((i & 8) != 0) {
            str3 = creditCardInfo.amountCharged;
        }
        if ((i & 16) != 0) {
            str4 = creditCardInfo.monthlyPaymentAmount;
        }
        if ((i & 32) != 0) {
            str5 = creditCardInfo.creditCardEnding;
        }
        String str6 = str4;
        String str7 = str5;
        return creditCardInfo.copy(str, creditCardType, str2, str3, str6, str7);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCreditCardInfoString() {
        return this.creditCardInfoString;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CreditCardUtils.CreditCardType getCreditCardType() {
        return this.creditCardType;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCreditCardIssuerName() {
        return this.creditCardIssuerName;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAmountCharged() {
        return this.amountCharged;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getMonthlyPaymentAmount() {
        return this.monthlyPaymentAmount;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCreditCardEnding() {
        return this.creditCardEnding;
    }

    @NotNull
    public final CreditCardInfo copy(@NotNull String creditCardInfoString, @Nullable CreditCardUtils.CreditCardType creditCardType, @Nullable String creditCardIssuerName, @NotNull String amountCharged, @Nullable String monthlyPaymentAmount, @NotNull String creditCardEnding) {
        Intrinsics.checkNotNullParameter(creditCardInfoString, "creditCardInfoString");
        Intrinsics.checkNotNullParameter(amountCharged, "amountCharged");
        Intrinsics.checkNotNullParameter(creditCardEnding, "creditCardEnding");
        return new CreditCardInfo(creditCardInfoString, creditCardType, creditCardIssuerName, amountCharged, monthlyPaymentAmount, creditCardEnding);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreditCardInfo)) {
            return false;
        }
        CreditCardInfo creditCardInfo = (CreditCardInfo) other;
        return Intrinsics.areEqual(this.creditCardInfoString, creditCardInfo.creditCardInfoString) && this.creditCardType == creditCardInfo.creditCardType && Intrinsics.areEqual(this.creditCardIssuerName, creditCardInfo.creditCardIssuerName) && Intrinsics.areEqual(this.amountCharged, creditCardInfo.amountCharged) && Intrinsics.areEqual(this.monthlyPaymentAmount, creditCardInfo.monthlyPaymentAmount) && Intrinsics.areEqual(this.creditCardEnding, creditCardInfo.creditCardEnding);
    }

    @NotNull
    public final String getAmountCharged() {
        return this.amountCharged;
    }

    @NotNull
    public final String getCreditCardEnding() {
        return this.creditCardEnding;
    }

    @NotNull
    public final String getCreditCardInfoString() {
        return this.creditCardInfoString;
    }

    @Nullable
    public final String getCreditCardIssuerName() {
        return this.creditCardIssuerName;
    }

    @Nullable
    public final CreditCardUtils.CreditCardType getCreditCardType() {
        return this.creditCardType;
    }

    @Nullable
    public final String getMonthlyPaymentAmount() {
        return this.monthlyPaymentAmount;
    }

    public int hashCode() {
        int iHashCode = this.creditCardInfoString.hashCode() * 31;
        CreditCardUtils.CreditCardType creditCardType = this.creditCardType;
        int iHashCode2 = (iHashCode + (creditCardType == null ? 0 : creditCardType.hashCode())) * 31;
        String str = this.creditCardIssuerName;
        int iHashCode3 = (((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + this.amountCharged.hashCode()) * 31;
        String str2 = this.monthlyPaymentAmount;
        return ((iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.creditCardEnding.hashCode();
    }

    @NotNull
    public String toString() {
        return "CreditCardInfo(creditCardInfoString=" + this.creditCardInfoString + ", creditCardType=" + this.creditCardType + ", creditCardIssuerName=" + this.creditCardIssuerName + ", amountCharged=" + this.amountCharged + ", monthlyPaymentAmount=" + this.monthlyPaymentAmount + ", creditCardEnding=" + this.creditCardEnding + ")";
    }
}
