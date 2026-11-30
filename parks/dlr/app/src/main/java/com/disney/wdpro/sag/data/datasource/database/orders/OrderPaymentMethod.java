package com.disney.wdpro.sag.data.datasource.database.orders;

import com.disney.wdpro.payments.models.enums.IssuerNameEnum;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\u001c\u001a\u00020\tHÆ\u0003J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u0016JP\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0002\u0010\u001fJ\u0013\u0010 \u001a\u00020\u000b2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\n\u0010\u0016¨\u0006%"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/orders/OrderPaymentMethod;", "", "cardName", "", "cardNumber", "cardType", "cardIssuer", "Lcom/disney/wdpro/payments/models/enums/IssuerNameEnum;", "amount", "", "isStored", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/payments/models/enums/IssuerNameEnum;FLjava/lang/Boolean;)V", "getCardName", "()Ljava/lang/String;", "getCardNumber", "getCardType", "getCardIssuer", "()Lcom/disney/wdpro/payments/models/enums/IssuerNameEnum;", "getAmount", "()F", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/payments/models/enums/IssuerNameEnum;FLjava/lang/Boolean;)Lcom/disney/wdpro/sag/data/datasource/database/orders/OrderPaymentMethod;", "equals", "other", "hashCode", "", "toString", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class OrderPaymentMethod {
    public static final int $stable = 0;
    private final float amount;

    @Nullable
    private final IssuerNameEnum cardIssuer;

    @Nullable
    private final String cardName;

    @NotNull
    private final String cardNumber;

    @NotNull
    private final String cardType;

    @Nullable
    private final Boolean isStored;

    public OrderPaymentMethod(@Nullable String str, @NotNull String str2, @NotNull String str3, @Nullable IssuerNameEnum issuerNameEnum, float f, @Nullable Boolean bool) {
        Intrinsics.checkNotNullParameter(str2, "cardNumber");
        Intrinsics.checkNotNullParameter(str3, "cardType");
        this.cardName = str;
        this.cardNumber = str2;
        this.cardType = str3;
        this.cardIssuer = issuerNameEnum;
        this.amount = f;
        this.isStored = bool;
    }

    public static /* synthetic */ OrderPaymentMethod copy$default(OrderPaymentMethod orderPaymentMethod, String str, String str2, String str3, IssuerNameEnum issuerNameEnum, float f, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orderPaymentMethod.cardName;
        }
        if ((i & 2) != 0) {
            str2 = orderPaymentMethod.cardNumber;
        }
        if ((i & 4) != 0) {
            str3 = orderPaymentMethod.cardType;
        }
        if ((i & 8) != 0) {
            issuerNameEnum = orderPaymentMethod.cardIssuer;
        }
        if ((i & 16) != 0) {
            f = orderPaymentMethod.amount;
        }
        if ((i & 32) != 0) {
            bool = orderPaymentMethod.isStored;
        }
        float f2 = f;
        Boolean bool2 = bool;
        return orderPaymentMethod.copy(str, str2, str3, issuerNameEnum, f2, bool2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCardName() {
        return this.cardName;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCardNumber() {
        return this.cardNumber;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCardType() {
        return this.cardType;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final IssuerNameEnum getCardIssuer() {
        return this.cardIssuer;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final float getAmount() {
        return this.amount;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getIsStored() {
        return this.isStored;
    }

    @NotNull
    public final OrderPaymentMethod copy(@Nullable String cardName, @NotNull String cardNumber, @NotNull String cardType, @Nullable IssuerNameEnum cardIssuer, float amount, @Nullable Boolean isStored) {
        Intrinsics.checkNotNullParameter(cardNumber, "cardNumber");
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        return new OrderPaymentMethod(cardName, cardNumber, cardType, cardIssuer, amount, isStored);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrderPaymentMethod)) {
            return false;
        }
        OrderPaymentMethod orderPaymentMethod = (OrderPaymentMethod) other;
        return Intrinsics.areEqual(this.cardName, orderPaymentMethod.cardName) && Intrinsics.areEqual(this.cardNumber, orderPaymentMethod.cardNumber) && Intrinsics.areEqual(this.cardType, orderPaymentMethod.cardType) && this.cardIssuer == orderPaymentMethod.cardIssuer && Float.compare(this.amount, orderPaymentMethod.amount) == 0 && Intrinsics.areEqual(this.isStored, orderPaymentMethod.isStored);
    }

    public final float getAmount() {
        return this.amount;
    }

    @Nullable
    public final IssuerNameEnum getCardIssuer() {
        return this.cardIssuer;
    }

    @Nullable
    public final String getCardName() {
        return this.cardName;
    }

    @NotNull
    public final String getCardNumber() {
        return this.cardNumber;
    }

    @NotNull
    public final String getCardType() {
        return this.cardType;
    }

    public int hashCode() {
        String str = this.cardName;
        int iHashCode = (((((str == null ? 0 : str.hashCode()) * 31) + this.cardNumber.hashCode()) * 31) + this.cardType.hashCode()) * 31;
        IssuerNameEnum issuerNameEnum = this.cardIssuer;
        int iHashCode2 = (((iHashCode + (issuerNameEnum == null ? 0 : issuerNameEnum.hashCode())) * 31) + Float.hashCode(this.amount)) * 31;
        Boolean bool = this.isStored;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    @Nullable
    public final Boolean isStored() {
        return this.isStored;
    }

    @NotNull
    public String toString() {
        return "OrderPaymentMethod(cardName=" + this.cardName + ", cardNumber=" + this.cardNumber + ", cardType=" + this.cardType + ", cardIssuer=" + this.cardIssuer + ", amount=" + this.amount + ", isStored=" + this.isStored + ")";
    }
}
