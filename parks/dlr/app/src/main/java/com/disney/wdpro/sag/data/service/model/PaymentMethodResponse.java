package com.disney.wdpro.sag.data.service.model;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\nHÆ\u0003JE\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\n2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0014¨\u0006!"}, d2 = {"Lcom/disney/wdpro/sag/data/service/model/PaymentMethodResponse;", "", "amount", "", "cardType", "", "cardProductName", "issuerName", "displayNumber", "isStored", "", "<init>", "(FLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getAmount", "()F", "getCardType", "()Ljava/lang/String;", "getCardProductName", "getIssuerName", "getDisplayNumber", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class PaymentMethodResponse {
    public static final int $stable = 0;
    private final float amount;

    @NotNull
    private final String cardProductName;

    @NotNull
    private final String cardType;

    @NotNull
    private final String displayNumber;
    private final boolean isStored;

    @NotNull
    private final String issuerName;

    public PaymentMethodResponse(float f, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, boolean z) {
        Intrinsics.checkNotNullParameter(str, "cardType");
        Intrinsics.checkNotNullParameter(str2, "cardProductName");
        Intrinsics.checkNotNullParameter(str3, "issuerName");
        Intrinsics.checkNotNullParameter(str4, "displayNumber");
        this.amount = f;
        this.cardType = str;
        this.cardProductName = str2;
        this.issuerName = str3;
        this.displayNumber = str4;
        this.isStored = z;
    }

    public static /* synthetic */ PaymentMethodResponse copy$default(PaymentMethodResponse paymentMethodResponse, float f, String str, String str2, String str3, String str4, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            f = paymentMethodResponse.amount;
        }
        if ((i & 2) != 0) {
            str = paymentMethodResponse.cardType;
        }
        if ((i & 4) != 0) {
            str2 = paymentMethodResponse.cardProductName;
        }
        if ((i & 8) != 0) {
            str3 = paymentMethodResponse.issuerName;
        }
        if ((i & 16) != 0) {
            str4 = paymentMethodResponse.displayNumber;
        }
        if ((i & 32) != 0) {
            z = paymentMethodResponse.isStored;
        }
        String str5 = str4;
        boolean z2 = z;
        return paymentMethodResponse.copy(f, str, str2, str3, str5, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final float getAmount() {
        return this.amount;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCardType() {
        return this.cardType;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCardProductName() {
        return this.cardProductName;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getIssuerName() {
        return this.issuerName;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDisplayNumber() {
        return this.displayNumber;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsStored() {
        return this.isStored;
    }

    @NotNull
    public final PaymentMethodResponse copy(float amount, @NotNull String cardType, @NotNull String cardProductName, @NotNull String issuerName, @NotNull String displayNumber, boolean isStored) {
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        Intrinsics.checkNotNullParameter(cardProductName, "cardProductName");
        Intrinsics.checkNotNullParameter(issuerName, "issuerName");
        Intrinsics.checkNotNullParameter(displayNumber, "displayNumber");
        return new PaymentMethodResponse(amount, cardType, cardProductName, issuerName, displayNumber, isStored);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentMethodResponse)) {
            return false;
        }
        PaymentMethodResponse paymentMethodResponse = (PaymentMethodResponse) other;
        return Float.compare(this.amount, paymentMethodResponse.amount) == 0 && Intrinsics.areEqual(this.cardType, paymentMethodResponse.cardType) && Intrinsics.areEqual(this.cardProductName, paymentMethodResponse.cardProductName) && Intrinsics.areEqual(this.issuerName, paymentMethodResponse.issuerName) && Intrinsics.areEqual(this.displayNumber, paymentMethodResponse.displayNumber) && this.isStored == paymentMethodResponse.isStored;
    }

    public final float getAmount() {
        return this.amount;
    }

    @NotNull
    public final String getCardProductName() {
        return this.cardProductName;
    }

    @NotNull
    public final String getCardType() {
        return this.cardType;
    }

    @NotNull
    public final String getDisplayNumber() {
        return this.displayNumber;
    }

    @NotNull
    public final String getIssuerName() {
        return this.issuerName;
    }

    public int hashCode() {
        return (((((((((Float.hashCode(this.amount) * 31) + this.cardType.hashCode()) * 31) + this.cardProductName.hashCode()) * 31) + this.issuerName.hashCode()) * 31) + this.displayNumber.hashCode()) * 31) + Boolean.hashCode(this.isStored);
    }

    public final boolean isStored() {
        return this.isStored;
    }

    @NotNull
    public String toString() {
        return "PaymentMethodResponse(amount=" + this.amount + ", cardType=" + this.cardType + ", cardProductName=" + this.cardProductName + ", issuerName=" + this.issuerName + ", displayNumber=" + this.displayNumber + ", isStored=" + this.isStored + ")";
    }
}
