package com.disney.wdpro.bookingservices.dto;

import com.disney.wdpro.bookingservices.model.Currency;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010 \u001a\u00020\nHÆ\u0003J\t\u0010!\u001a\u00020\fHÆ\u0003J[\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0013\u0010#\u001a\u00020\f2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006("}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/PricingDto;", "", "subtotal", "", "tax", "gratuity", "total", "baseTotalValue", "totalTicketValue", "currency", "Lcom/disney/wdpro/bookingservices/model/Currency;", "taxIncluded", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/bookingservices/model/Currency;Z)V", "getSubtotal", "()Ljava/lang/String;", "getTax", "getGratuity", "getTotal", "getBaseTotalValue", "getTotalTicketValue", "getCurrency", "()Lcom/disney/wdpro/bookingservices/model/Currency;", "getTaxIncluded", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PricingDto {

    @NotNull
    private final String baseTotalValue;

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

    @Nullable
    private final String totalTicketValue;

    public PricingDto(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @Nullable String str6, @NotNull Currency currency, boolean z) {
        Intrinsics.checkNotNullParameter(str, "subtotal");
        Intrinsics.checkNotNullParameter(str2, "tax");
        Intrinsics.checkNotNullParameter(str3, "gratuity");
        Intrinsics.checkNotNullParameter(str4, "total");
        Intrinsics.checkNotNullParameter(str5, "baseTotalValue");
        Intrinsics.checkNotNullParameter(currency, "currency");
        this.subtotal = str;
        this.tax = str2;
        this.gratuity = str3;
        this.total = str4;
        this.baseTotalValue = str5;
        this.totalTicketValue = str6;
        this.currency = currency;
        this.taxIncluded = z;
    }

    public static /* synthetic */ PricingDto copy$default(PricingDto pricingDto, String str, String str2, String str3, String str4, String str5, String str6, Currency currency, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = pricingDto.subtotal;
        }
        if ((i & 2) != 0) {
            str2 = pricingDto.tax;
        }
        if ((i & 4) != 0) {
            str3 = pricingDto.gratuity;
        }
        if ((i & 8) != 0) {
            str4 = pricingDto.total;
        }
        if ((i & 16) != 0) {
            str5 = pricingDto.baseTotalValue;
        }
        if ((i & 32) != 0) {
            str6 = pricingDto.totalTicketValue;
        }
        if ((i & 64) != 0) {
            currency = pricingDto.currency;
        }
        if ((i & 128) != 0) {
            z = pricingDto.taxIncluded;
        }
        Currency currency2 = currency;
        boolean z2 = z;
        String str7 = str5;
        String str8 = str6;
        return pricingDto.copy(str, str2, str3, str4, str7, str8, currency2, z2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSubtotal() {
        return this.subtotal;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTax() {
        return this.tax;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getGratuity() {
        return this.gratuity;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTotal() {
        return this.total;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getBaseTotalValue() {
        return this.baseTotalValue;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTotalTicketValue() {
        return this.totalTicketValue;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Currency getCurrency() {
        return this.currency;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getTaxIncluded() {
        return this.taxIncluded;
    }

    @NotNull
    public final PricingDto copy(@NotNull String subtotal, @NotNull String tax, @NotNull String gratuity, @NotNull String total, @NotNull String baseTotalValue, @Nullable String totalTicketValue, @NotNull Currency currency, boolean taxIncluded) {
        Intrinsics.checkNotNullParameter(subtotal, "subtotal");
        Intrinsics.checkNotNullParameter(tax, "tax");
        Intrinsics.checkNotNullParameter(gratuity, "gratuity");
        Intrinsics.checkNotNullParameter(total, "total");
        Intrinsics.checkNotNullParameter(baseTotalValue, "baseTotalValue");
        Intrinsics.checkNotNullParameter(currency, "currency");
        return new PricingDto(subtotal, tax, gratuity, total, baseTotalValue, totalTicketValue, currency, taxIncluded);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PricingDto)) {
            return false;
        }
        PricingDto pricingDto = (PricingDto) other;
        return Intrinsics.areEqual(this.subtotal, pricingDto.subtotal) && Intrinsics.areEqual(this.tax, pricingDto.tax) && Intrinsics.areEqual(this.gratuity, pricingDto.gratuity) && Intrinsics.areEqual(this.total, pricingDto.total) && Intrinsics.areEqual(this.baseTotalValue, pricingDto.baseTotalValue) && Intrinsics.areEqual(this.totalTicketValue, pricingDto.totalTicketValue) && this.currency == pricingDto.currency && this.taxIncluded == pricingDto.taxIncluded;
    }

    @NotNull
    public final String getBaseTotalValue() {
        return this.baseTotalValue;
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

    @Nullable
    public final String getTotalTicketValue() {
        return this.totalTicketValue;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.subtotal.hashCode() * 31) + this.tax.hashCode()) * 31) + this.gratuity.hashCode()) * 31) + this.total.hashCode()) * 31) + this.baseTotalValue.hashCode()) * 31;
        String str = this.totalTicketValue;
        return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.currency.hashCode()) * 31) + Boolean.hashCode(this.taxIncluded);
    }

    @NotNull
    public String toString() {
        return "PricingDto(subtotal=" + this.subtotal + ", tax=" + this.tax + ", gratuity=" + this.gratuity + ", total=" + this.total + ", baseTotalValue=" + this.baseTotalValue + ", totalTicketValue=" + this.totalTicketValue + ", currency=" + this.currency + ", taxIncluded=" + this.taxIncluded + ")";
    }
}
