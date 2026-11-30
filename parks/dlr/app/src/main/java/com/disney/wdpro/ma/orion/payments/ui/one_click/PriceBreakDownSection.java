package com.disney.wdpro.ma.orion.payments.ui.one_click;

import com.disney.wdpro.ma.support.analytics.slist.MAAnalyticsSList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/one_click/PriceBreakDownSection;", MAAnalyticsSList.EMPTY, "subTotal", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/PriceDescriptor;", "tax", "total", "<init>", "(Lcom/disney/wdpro/ma/orion/payments/ui/one_click/PriceDescriptor;Lcom/disney/wdpro/ma/orion/payments/ui/one_click/PriceDescriptor;Lcom/disney/wdpro/ma/orion/payments/ui/one_click/PriceDescriptor;)V", "getSubTotal", "()Lcom/disney/wdpro/ma/orion/payments/ui/one_click/PriceDescriptor;", "getTax", "getTotal", "component1", "component2", "component3", "copy", "equals", MAAnalyticsSList.EMPTY, "other", "hashCode", MAAnalyticsSList.EMPTY, "toString", MAAnalyticsSList.EMPTY, "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PriceBreakDownSection {

    @NotNull
    private final PriceDescriptor subTotal;

    @NotNull
    private final PriceDescriptor tax;

    @NotNull
    private final PriceDescriptor total;

    public PriceBreakDownSection(@NotNull PriceDescriptor priceDescriptor, @NotNull PriceDescriptor priceDescriptor2, @NotNull PriceDescriptor priceDescriptor3) {
        Intrinsics.checkNotNullParameter(priceDescriptor, "subTotal");
        Intrinsics.checkNotNullParameter(priceDescriptor2, "tax");
        Intrinsics.checkNotNullParameter(priceDescriptor3, "total");
        this.subTotal = priceDescriptor;
        this.tax = priceDescriptor2;
        this.total = priceDescriptor3;
    }

    public static /* synthetic */ PriceBreakDownSection copy$default(PriceBreakDownSection priceBreakDownSection, PriceDescriptor priceDescriptor, PriceDescriptor priceDescriptor2, PriceDescriptor priceDescriptor3, int i, Object obj) {
        if ((i & 1) != 0) {
            priceDescriptor = priceBreakDownSection.subTotal;
        }
        if ((i & 2) != 0) {
            priceDescriptor2 = priceBreakDownSection.tax;
        }
        if ((i & 4) != 0) {
            priceDescriptor3 = priceBreakDownSection.total;
        }
        return priceBreakDownSection.copy(priceDescriptor, priceDescriptor2, priceDescriptor3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PriceDescriptor getSubTotal() {
        return this.subTotal;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PriceDescriptor getTax() {
        return this.tax;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PriceDescriptor getTotal() {
        return this.total;
    }

    @NotNull
    public final PriceBreakDownSection copy(@NotNull PriceDescriptor subTotal, @NotNull PriceDescriptor tax, @NotNull PriceDescriptor total) {
        Intrinsics.checkNotNullParameter(subTotal, "subTotal");
        Intrinsics.checkNotNullParameter(tax, "tax");
        Intrinsics.checkNotNullParameter(total, "total");
        return new PriceBreakDownSection(subTotal, tax, total);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriceBreakDownSection)) {
            return false;
        }
        PriceBreakDownSection priceBreakDownSection = (PriceBreakDownSection) other;
        return Intrinsics.areEqual(this.subTotal, priceBreakDownSection.subTotal) && Intrinsics.areEqual(this.tax, priceBreakDownSection.tax) && Intrinsics.areEqual(this.total, priceBreakDownSection.total);
    }

    @NotNull
    public final PriceDescriptor getSubTotal() {
        return this.subTotal;
    }

    @NotNull
    public final PriceDescriptor getTax() {
        return this.tax;
    }

    @NotNull
    public final PriceDescriptor getTotal() {
        return this.total;
    }

    public int hashCode() {
        return (((this.subTotal.hashCode() * 31) + this.tax.hashCode()) * 31) + this.total.hashCode();
    }

    @NotNull
    public String toString() {
        return "PriceBreakDownSection(subTotal=" + this.subTotal + ", tax=" + this.tax + ", total=" + this.total + ")";
    }
}
