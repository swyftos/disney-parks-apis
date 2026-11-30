package com.disney.wdpro.sag.checkout.model;

import com.disney.wdpro.payments.models.enums.CardTypeEnum;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J;\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011¨\u0006 "}, d2 = {"Lcom/disney/wdpro/sag/checkout/model/StoredValueCard;", "", "maskNumber", "", "cardType", "Lcom/disney/wdpro/payments/models/enums/CardTypeEnum;", "balance", "", "remainingBalance", "chargedAmount", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/payments/models/enums/CardTypeEnum;FFF)V", "getMaskNumber", "()Ljava/lang/String;", "getCardType", "()Lcom/disney/wdpro/payments/models/enums/CardTypeEnum;", "getBalance", "()F", "getRemainingBalance", "getChargedAmount", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class StoredValueCard {
    public static final int $stable = 0;
    private final float balance;

    @NotNull
    private final CardTypeEnum cardType;
    private final float chargedAmount;

    @NotNull
    private final String maskNumber;
    private final float remainingBalance;

    public StoredValueCard(@NotNull String str, @NotNull CardTypeEnum cardTypeEnum, float f, float f2, float f3) {
        Intrinsics.checkNotNullParameter(str, "maskNumber");
        Intrinsics.checkNotNullParameter(cardTypeEnum, "cardType");
        this.maskNumber = str;
        this.cardType = cardTypeEnum;
        this.balance = f;
        this.remainingBalance = f2;
        this.chargedAmount = f3;
    }

    public static /* synthetic */ StoredValueCard copy$default(StoredValueCard storedValueCard, String str, CardTypeEnum cardTypeEnum, float f, float f2, float f3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = storedValueCard.maskNumber;
        }
        if ((i & 2) != 0) {
            cardTypeEnum = storedValueCard.cardType;
        }
        if ((i & 4) != 0) {
            f = storedValueCard.balance;
        }
        if ((i & 8) != 0) {
            f2 = storedValueCard.remainingBalance;
        }
        if ((i & 16) != 0) {
            f3 = storedValueCard.chargedAmount;
        }
        float f4 = f3;
        float f5 = f;
        return storedValueCard.copy(str, cardTypeEnum, f5, f2, f4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMaskNumber() {
        return this.maskNumber;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CardTypeEnum getCardType() {
        return this.cardType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getBalance() {
        return this.balance;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getRemainingBalance() {
        return this.remainingBalance;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final float getChargedAmount() {
        return this.chargedAmount;
    }

    @NotNull
    public final StoredValueCard copy(@NotNull String maskNumber, @NotNull CardTypeEnum cardType, float balance, float remainingBalance, float chargedAmount) {
        Intrinsics.checkNotNullParameter(maskNumber, "maskNumber");
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        return new StoredValueCard(maskNumber, cardType, balance, remainingBalance, chargedAmount);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StoredValueCard)) {
            return false;
        }
        StoredValueCard storedValueCard = (StoredValueCard) other;
        return Intrinsics.areEqual(this.maskNumber, storedValueCard.maskNumber) && this.cardType == storedValueCard.cardType && Float.compare(this.balance, storedValueCard.balance) == 0 && Float.compare(this.remainingBalance, storedValueCard.remainingBalance) == 0 && Float.compare(this.chargedAmount, storedValueCard.chargedAmount) == 0;
    }

    public final float getBalance() {
        return this.balance;
    }

    @NotNull
    public final CardTypeEnum getCardType() {
        return this.cardType;
    }

    public final float getChargedAmount() {
        return this.chargedAmount;
    }

    @NotNull
    public final String getMaskNumber() {
        return this.maskNumber;
    }

    public final float getRemainingBalance() {
        return this.remainingBalance;
    }

    public int hashCode() {
        return (((((((this.maskNumber.hashCode() * 31) + this.cardType.hashCode()) * 31) + Float.hashCode(this.balance)) * 31) + Float.hashCode(this.remainingBalance)) * 31) + Float.hashCode(this.chargedAmount);
    }

    @NotNull
    public String toString() {
        return "StoredValueCard(maskNumber=" + this.maskNumber + ", cardType=" + this.cardType + ", balance=" + this.balance + ", remainingBalance=" + this.remainingBalance + ", chargedAmount=" + this.chargedAmount + ")";
    }
}
