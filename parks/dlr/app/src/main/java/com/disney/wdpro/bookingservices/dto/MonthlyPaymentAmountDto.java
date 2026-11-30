package com.disney.wdpro.bookingservices.dto;

import com.disney.wdpro.bookingservices.model.Currency;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/MonthlyPaymentAmountDto;", "", "currency", "Lcom/disney/wdpro/bookingservices/model/Currency;", "value", "", "<init>", "(Lcom/disney/wdpro/bookingservices/model/Currency;Ljava/lang/String;)V", "getCurrency", "()Lcom/disney/wdpro/bookingservices/model/Currency;", "getValue", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MonthlyPaymentAmountDto {

    @NotNull
    private final Currency currency;

    @NotNull
    private final String value;

    public MonthlyPaymentAmountDto(@NotNull Currency currency, @NotNull String str) {
        Intrinsics.checkNotNullParameter(currency, "currency");
        Intrinsics.checkNotNullParameter(str, "value");
        this.currency = currency;
        this.value = str;
    }

    public static /* synthetic */ MonthlyPaymentAmountDto copy$default(MonthlyPaymentAmountDto monthlyPaymentAmountDto, Currency currency, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            currency = monthlyPaymentAmountDto.currency;
        }
        if ((i & 2) != 0) {
            str = monthlyPaymentAmountDto.value;
        }
        return monthlyPaymentAmountDto.copy(currency, str);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Currency getCurrency() {
        return this.currency;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    @NotNull
    public final MonthlyPaymentAmountDto copy(@NotNull Currency currency, @NotNull String value) {
        Intrinsics.checkNotNullParameter(currency, "currency");
        Intrinsics.checkNotNullParameter(value, "value");
        return new MonthlyPaymentAmountDto(currency, value);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MonthlyPaymentAmountDto)) {
            return false;
        }
        MonthlyPaymentAmountDto monthlyPaymentAmountDto = (MonthlyPaymentAmountDto) other;
        return this.currency == monthlyPaymentAmountDto.currency && Intrinsics.areEqual(this.value, monthlyPaymentAmountDto.value);
    }

    @NotNull
    public final Currency getCurrency() {
        return this.currency;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        return (this.currency.hashCode() * 31) + this.value.hashCode();
    }

    @NotNull
    public String toString() {
        return "MonthlyPaymentAmountDto(currency=" + this.currency + ", value=" + this.value + ")";
    }
}
