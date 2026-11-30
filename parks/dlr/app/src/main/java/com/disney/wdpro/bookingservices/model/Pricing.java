package com.disney.wdpro.bookingservices.model;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\nHÆ\u0003JO\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\n2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020$HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006%"}, d2 = {"Lcom/disney/wdpro/bookingservices/model/Pricing;", "Ljava/io/Serializable;", "subtotal", "Lcom/disney/wdpro/bookingservices/model/Price;", "tax", "total", "gratuity", "baseTotalValue", "totalTicketValue", "taxIncluded", "", "<init>", "(Lcom/disney/wdpro/bookingservices/model/Price;Lcom/disney/wdpro/bookingservices/model/Price;Lcom/disney/wdpro/bookingservices/model/Price;Lcom/disney/wdpro/bookingservices/model/Price;Lcom/disney/wdpro/bookingservices/model/Price;Lcom/disney/wdpro/bookingservices/model/Price;Z)V", "getSubtotal", "()Lcom/disney/wdpro/bookingservices/model/Price;", "getTax", "getTotal", "getGratuity", "getBaseTotalValue", "getTotalTicketValue", "getTaxIncluded", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "", "hashCode", "", "toString", "", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Pricing implements Serializable {

    @NotNull
    private final Price baseTotalValue;

    @NotNull
    private final Price gratuity;

    @NotNull
    private final Price subtotal;

    @NotNull
    private final Price tax;
    private final boolean taxIncluded;

    @NotNull
    private final Price total;

    @NotNull
    private final Price totalTicketValue;

    public Pricing(@NotNull Price price, @NotNull Price price2, @NotNull Price price3, @NotNull Price price4, @NotNull Price price5, @NotNull Price price6, boolean z) {
        Intrinsics.checkNotNullParameter(price, "subtotal");
        Intrinsics.checkNotNullParameter(price2, "tax");
        Intrinsics.checkNotNullParameter(price3, "total");
        Intrinsics.checkNotNullParameter(price4, "gratuity");
        Intrinsics.checkNotNullParameter(price5, "baseTotalValue");
        Intrinsics.checkNotNullParameter(price6, "totalTicketValue");
        this.subtotal = price;
        this.tax = price2;
        this.total = price3;
        this.gratuity = price4;
        this.baseTotalValue = price5;
        this.totalTicketValue = price6;
        this.taxIncluded = z;
    }

    public static /* synthetic */ Pricing copy$default(Pricing pricing, Price price, Price price2, Price price3, Price price4, Price price5, Price price6, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            price = pricing.subtotal;
        }
        if ((i & 2) != 0) {
            price2 = pricing.tax;
        }
        if ((i & 4) != 0) {
            price3 = pricing.total;
        }
        if ((i & 8) != 0) {
            price4 = pricing.gratuity;
        }
        if ((i & 16) != 0) {
            price5 = pricing.baseTotalValue;
        }
        if ((i & 32) != 0) {
            price6 = pricing.totalTicketValue;
        }
        if ((i & 64) != 0) {
            z = pricing.taxIncluded;
        }
        Price price7 = price6;
        boolean z2 = z;
        Price price8 = price5;
        Price price9 = price3;
        return pricing.copy(price, price2, price9, price4, price8, price7, z2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Price getSubtotal() {
        return this.subtotal;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Price getTax() {
        return this.tax;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Price getTotal() {
        return this.total;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Price getGratuity() {
        return this.gratuity;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Price getBaseTotalValue() {
        return this.baseTotalValue;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Price getTotalTicketValue() {
        return this.totalTicketValue;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getTaxIncluded() {
        return this.taxIncluded;
    }

    @NotNull
    public final Pricing copy(@NotNull Price subtotal, @NotNull Price tax, @NotNull Price total, @NotNull Price gratuity, @NotNull Price baseTotalValue, @NotNull Price totalTicketValue, boolean taxIncluded) {
        Intrinsics.checkNotNullParameter(subtotal, "subtotal");
        Intrinsics.checkNotNullParameter(tax, "tax");
        Intrinsics.checkNotNullParameter(total, "total");
        Intrinsics.checkNotNullParameter(gratuity, "gratuity");
        Intrinsics.checkNotNullParameter(baseTotalValue, "baseTotalValue");
        Intrinsics.checkNotNullParameter(totalTicketValue, "totalTicketValue");
        return new Pricing(subtotal, tax, total, gratuity, baseTotalValue, totalTicketValue, taxIncluded);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Pricing)) {
            return false;
        }
        Pricing pricing = (Pricing) other;
        return Intrinsics.areEqual(this.subtotal, pricing.subtotal) && Intrinsics.areEqual(this.tax, pricing.tax) && Intrinsics.areEqual(this.total, pricing.total) && Intrinsics.areEqual(this.gratuity, pricing.gratuity) && Intrinsics.areEqual(this.baseTotalValue, pricing.baseTotalValue) && Intrinsics.areEqual(this.totalTicketValue, pricing.totalTicketValue) && this.taxIncluded == pricing.taxIncluded;
    }

    @NotNull
    public final Price getBaseTotalValue() {
        return this.baseTotalValue;
    }

    @NotNull
    public final Price getGratuity() {
        return this.gratuity;
    }

    @NotNull
    public final Price getSubtotal() {
        return this.subtotal;
    }

    @NotNull
    public final Price getTax() {
        return this.tax;
    }

    public final boolean getTaxIncluded() {
        return this.taxIncluded;
    }

    @NotNull
    public final Price getTotal() {
        return this.total;
    }

    @NotNull
    public final Price getTotalTicketValue() {
        return this.totalTicketValue;
    }

    public int hashCode() {
        return (((((((((((this.subtotal.hashCode() * 31) + this.tax.hashCode()) * 31) + this.total.hashCode()) * 31) + this.gratuity.hashCode()) * 31) + this.baseTotalValue.hashCode()) * 31) + this.totalTicketValue.hashCode()) * 31) + Boolean.hashCode(this.taxIncluded);
    }

    @NotNull
    public String toString() {
        return "Pricing(subtotal=" + this.subtotal + ", tax=" + this.tax + ", total=" + this.total + ", gratuity=" + this.gratuity + ", baseTotalValue=" + this.baseTotalValue + ", totalTicketValue=" + this.totalTicketValue + ", taxIncluded=" + this.taxIncluded + ")";
    }
}
