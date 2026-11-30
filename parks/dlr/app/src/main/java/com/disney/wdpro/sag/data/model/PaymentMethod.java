package com.disney.wdpro.sag.data.model;

import com.disney.wdpro.payments.models.enums.IssuerNameEnum;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010\u001e\u001a\u00020\u000bHÆ\u0003JI\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010 \u001a\u00020\u000b2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006%"}, d2 = {"Lcom/disney/wdpro/sag/data/model/PaymentMethod;", "", "amount", "", "cardHolderName", "", "cardType", "cardNumber", "issuer", "Lcom/disney/wdpro/payments/models/enums/IssuerNameEnum;", "isStored", "", "<init>", "(DLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/payments/models/enums/IssuerNameEnum;Z)V", "getAmount", "()D", "getCardHolderName", "()Ljava/lang/String;", "getCardType", "getCardNumber", "getIssuer", "()Lcom/disney/wdpro/payments/models/enums/IssuerNameEnum;", "()Z", "setStored", "(Z)V", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class PaymentMethod {
    public static final int $stable = 8;
    private final double amount;

    @Nullable
    private final String cardHolderName;

    @NotNull
    private final String cardNumber;

    @NotNull
    private final String cardType;
    private boolean isStored;

    @Nullable
    private final IssuerNameEnum issuer;

    public PaymentMethod(double d, @Nullable String str, @NotNull String str2, @NotNull String str3, @Nullable IssuerNameEnum issuerNameEnum, boolean z) {
        Intrinsics.checkNotNullParameter(str2, "cardType");
        Intrinsics.checkNotNullParameter(str3, "cardNumber");
        this.amount = d;
        this.cardHolderName = str;
        this.cardType = str2;
        this.cardNumber = str3;
        this.issuer = issuerNameEnum;
        this.isStored = z;
    }

    public static /* synthetic */ PaymentMethod copy$default(PaymentMethod paymentMethod, double d, String str, String str2, String str3, IssuerNameEnum issuerNameEnum, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            d = paymentMethod.amount;
        }
        double d2 = d;
        if ((i & 2) != 0) {
            str = paymentMethod.cardHolderName;
        }
        String str4 = str;
        if ((i & 4) != 0) {
            str2 = paymentMethod.cardType;
        }
        String str5 = str2;
        if ((i & 8) != 0) {
            str3 = paymentMethod.cardNumber;
        }
        String str6 = str3;
        if ((i & 16) != 0) {
            issuerNameEnum = paymentMethod.issuer;
        }
        IssuerNameEnum issuerNameEnum2 = issuerNameEnum;
        if ((i & 32) != 0) {
            z = paymentMethod.isStored;
        }
        return paymentMethod.copy(d2, str4, str5, str6, issuerNameEnum2, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getAmount() {
        return this.amount;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCardHolderName() {
        return this.cardHolderName;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCardType() {
        return this.cardType;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCardNumber() {
        return this.cardNumber;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final IssuerNameEnum getIssuer() {
        return this.issuer;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsStored() {
        return this.isStored;
    }

    @NotNull
    public final PaymentMethod copy(double amount, @Nullable String cardHolderName, @NotNull String cardType, @NotNull String cardNumber, @Nullable IssuerNameEnum issuer, boolean isStored) {
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        Intrinsics.checkNotNullParameter(cardNumber, "cardNumber");
        return new PaymentMethod(amount, cardHolderName, cardType, cardNumber, issuer, isStored);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentMethod)) {
            return false;
        }
        PaymentMethod paymentMethod = (PaymentMethod) other;
        return Double.compare(this.amount, paymentMethod.amount) == 0 && Intrinsics.areEqual(this.cardHolderName, paymentMethod.cardHolderName) && Intrinsics.areEqual(this.cardType, paymentMethod.cardType) && Intrinsics.areEqual(this.cardNumber, paymentMethod.cardNumber) && this.issuer == paymentMethod.issuer && this.isStored == paymentMethod.isStored;
    }

    public final double getAmount() {
        return this.amount;
    }

    @Nullable
    public final String getCardHolderName() {
        return this.cardHolderName;
    }

    @NotNull
    public final String getCardNumber() {
        return this.cardNumber;
    }

    @NotNull
    public final String getCardType() {
        return this.cardType;
    }

    @Nullable
    public final IssuerNameEnum getIssuer() {
        return this.issuer;
    }

    public int hashCode() {
        int iHashCode = Double.hashCode(this.amount) * 31;
        String str = this.cardHolderName;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.cardType.hashCode()) * 31) + this.cardNumber.hashCode()) * 31;
        IssuerNameEnum issuerNameEnum = this.issuer;
        return ((iHashCode2 + (issuerNameEnum != null ? issuerNameEnum.hashCode() : 0)) * 31) + Boolean.hashCode(this.isStored);
    }

    public final boolean isStored() {
        return this.isStored;
    }

    public final void setStored(boolean z) {
        this.isStored = z;
    }

    @NotNull
    public String toString() {
        return "PaymentMethod(amount=" + this.amount + ", cardHolderName=" + this.cardHolderName + ", cardType=" + this.cardType + ", cardNumber=" + this.cardNumber + ", issuer=" + this.issuer + ", isStored=" + this.isStored + ")";
    }
}
