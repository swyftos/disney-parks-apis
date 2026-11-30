package com.disney.wdpro.bookingservices.model;

import java.io.Serializable;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/bookingservices/model/Price;", "Ljava/io/Serializable;", "currency", "Lcom/disney/wdpro/bookingservices/model/Currency;", "value", "Ljava/math/BigDecimal;", "<init>", "(Lcom/disney/wdpro/bookingservices/model/Currency;Ljava/math/BigDecimal;)V", "getCurrency", "()Lcom/disney/wdpro/bookingservices/model/Currency;", "getValue", "()Ljava/math/BigDecimal;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Price implements Serializable {

    @NotNull
    private final Currency currency;

    @NotNull
    private final BigDecimal value;

    /* JADX WARN: Multi-variable type inference failed */
    public Price() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ Price copy$default(Price price, Currency currency, BigDecimal bigDecimal, int i, Object obj) {
        if ((i & 1) != 0) {
            currency = price.currency;
        }
        if ((i & 2) != 0) {
            bigDecimal = price.value;
        }
        return price.copy(currency, bigDecimal);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Currency getCurrency() {
        return this.currency;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final BigDecimal getValue() {
        return this.value;
    }

    @NotNull
    public final Price copy(@NotNull Currency currency, @NotNull BigDecimal value) {
        Intrinsics.checkNotNullParameter(currency, "currency");
        Intrinsics.checkNotNullParameter(value, "value");
        return new Price(currency, value);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Price)) {
            return false;
        }
        Price price = (Price) other;
        return this.currency == price.currency && Intrinsics.areEqual(this.value, price.value);
    }

    @NotNull
    public final Currency getCurrency() {
        return this.currency;
    }

    @NotNull
    public final BigDecimal getValue() {
        return this.value;
    }

    public int hashCode() {
        return (this.currency.hashCode() * 31) + this.value.hashCode();
    }

    @NotNull
    public String toString() {
        return "Price(currency=" + this.currency + ", value=" + this.value + ")";
    }

    public Price(@NotNull Currency currency, @NotNull BigDecimal bigDecimal) {
        Intrinsics.checkNotNullParameter(currency, "currency");
        Intrinsics.checkNotNullParameter(bigDecimal, "value");
        this.currency = currency;
        this.value = bigDecimal;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ Price(Currency currency, BigDecimal bigDecimal, int i, DefaultConstructorMarker defaultConstructorMarker) {
        currency = (i & 1) != 0 ? Currency.USD : currency;
        if ((i & 2) != 0) {
            bigDecimal = BigDecimal.ZERO;
            Intrinsics.checkNotNullExpressionValue(bigDecimal, "ZERO");
        }
        this(currency, bigDecimal);
    }
}
