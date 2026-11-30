package com.disney.wdpro.bookingservices.dto;

import com.disney.wdpro.bookingservices.model.Currency;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\nHÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003JO\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010 \u001a\u00020\n2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000f¨\u0006%"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/UnitPriceDto;", "", "commission", "", "currency", "Lcom/disney/wdpro/bookingservices/model/Currency;", "gratuity", "subtotal", "tax", "taxIncluded", "", "total", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/bookingservices/model/Currency;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "getCommission", "()Ljava/lang/String;", "getCurrency", "()Lcom/disney/wdpro/bookingservices/model/Currency;", "getGratuity", "getSubtotal", "getTax", "getTaxIncluded", "()Z", "getTotal", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class UnitPriceDto {

    @NotNull
    private final String commission;

    @NotNull
    private final Currency currency;

    @NotNull
    private final String gratuity;

    @NotNull
    private final String subtotal;

    @NotNull
    private final String tax;
    private final boolean taxIncluded;

    @NotNull
    private final String total;

    public UnitPriceDto(@NotNull String str, @NotNull Currency currency, @NotNull String str2, @NotNull String str3, @NotNull String str4, boolean z, @NotNull String str5) {
        Intrinsics.checkNotNullParameter(str, "commission");
        Intrinsics.checkNotNullParameter(currency, "currency");
        Intrinsics.checkNotNullParameter(str2, "gratuity");
        Intrinsics.checkNotNullParameter(str3, "subtotal");
        Intrinsics.checkNotNullParameter(str4, "tax");
        Intrinsics.checkNotNullParameter(str5, "total");
        this.commission = str;
        this.currency = currency;
        this.gratuity = str2;
        this.subtotal = str3;
        this.tax = str4;
        this.taxIncluded = z;
        this.total = str5;
    }

    public static /* synthetic */ UnitPriceDto copy$default(UnitPriceDto unitPriceDto, String str, Currency currency, String str2, String str3, String str4, boolean z, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = unitPriceDto.commission;
        }
        if ((i & 2) != 0) {
            currency = unitPriceDto.currency;
        }
        if ((i & 4) != 0) {
            str2 = unitPriceDto.gratuity;
        }
        if ((i & 8) != 0) {
            str3 = unitPriceDto.subtotal;
        }
        if ((i & 16) != 0) {
            str4 = unitPriceDto.tax;
        }
        if ((i & 32) != 0) {
            z = unitPriceDto.taxIncluded;
        }
        if ((i & 64) != 0) {
            str5 = unitPriceDto.total;
        }
        boolean z2 = z;
        String str6 = str5;
        String str7 = str4;
        String str8 = str2;
        return unitPriceDto.copy(str, currency, str8, str3, str7, z2, str6);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCommission() {
        return this.commission;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Currency getCurrency() {
        return this.currency;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getGratuity() {
        return this.gratuity;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSubtotal() {
        return this.subtotal;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTax() {
        return this.tax;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getTaxIncluded() {
        return this.taxIncluded;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getTotal() {
        return this.total;
    }

    @NotNull
    public final UnitPriceDto copy(@NotNull String commission, @NotNull Currency currency, @NotNull String gratuity, @NotNull String subtotal, @NotNull String tax, boolean taxIncluded, @NotNull String total) {
        Intrinsics.checkNotNullParameter(commission, "commission");
        Intrinsics.checkNotNullParameter(currency, "currency");
        Intrinsics.checkNotNullParameter(gratuity, "gratuity");
        Intrinsics.checkNotNullParameter(subtotal, "subtotal");
        Intrinsics.checkNotNullParameter(tax, "tax");
        Intrinsics.checkNotNullParameter(total, "total");
        return new UnitPriceDto(commission, currency, gratuity, subtotal, tax, taxIncluded, total);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UnitPriceDto)) {
            return false;
        }
        UnitPriceDto unitPriceDto = (UnitPriceDto) other;
        return Intrinsics.areEqual(this.commission, unitPriceDto.commission) && this.currency == unitPriceDto.currency && Intrinsics.areEqual(this.gratuity, unitPriceDto.gratuity) && Intrinsics.areEqual(this.subtotal, unitPriceDto.subtotal) && Intrinsics.areEqual(this.tax, unitPriceDto.tax) && this.taxIncluded == unitPriceDto.taxIncluded && Intrinsics.areEqual(this.total, unitPriceDto.total);
    }

    @NotNull
    public final String getCommission() {
        return this.commission;
    }

    @NotNull
    public final Currency getCurrency() {
        return this.currency;
    }

    @NotNull
    public final String getGratuity() {
        return this.gratuity;
    }

    @NotNull
    public final String getSubtotal() {
        return this.subtotal;
    }

    @NotNull
    public final String getTax() {
        return this.tax;
    }

    public final boolean getTaxIncluded() {
        return this.taxIncluded;
    }

    @NotNull
    public final String getTotal() {
        return this.total;
    }

    public int hashCode() {
        return (((((((((((this.commission.hashCode() * 31) + this.currency.hashCode()) * 31) + this.gratuity.hashCode()) * 31) + this.subtotal.hashCode()) * 31) + this.tax.hashCode()) * 31) + Boolean.hashCode(this.taxIncluded)) * 31) + this.total.hashCode();
    }

    @NotNull
    public String toString() {
        return "UnitPriceDto(commission=" + this.commission + ", currency=" + this.currency + ", gratuity=" + this.gratuity + ", subtotal=" + this.subtotal + ", tax=" + this.tax + ", taxIncluded=" + this.taxIncluded + ", total=" + this.total + ")";
    }
}
