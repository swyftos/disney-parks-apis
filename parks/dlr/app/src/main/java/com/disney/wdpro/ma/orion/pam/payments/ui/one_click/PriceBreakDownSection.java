package com.disney.wdpro.ma.orion.pam.payments.ui.one_click;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/PriceBreakDownSection;", "", "subTotal", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/PriceDescriptor;", "tax", "total", "currencyCode", "", "<init>", "(Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/PriceDescriptor;Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/PriceDescriptor;Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/PriceDescriptor;Ljava/lang/String;)V", "getSubTotal", "()Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/PriceDescriptor;", "getTax", "getTotal", "getCurrencyCode", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PriceBreakDownSection {
    public static final int $stable = 0;

    @NotNull
    private final String currencyCode;

    @NotNull
    private final PriceDescriptor subTotal;

    @NotNull
    private final PriceDescriptor tax;

    @NotNull
    private final PriceDescriptor total;

    public PriceBreakDownSection(@NotNull PriceDescriptor priceDescriptor, @NotNull PriceDescriptor priceDescriptor2, @NotNull PriceDescriptor priceDescriptor3, @NotNull String str) {
        Intrinsics.checkNotNullParameter(priceDescriptor, "subTotal");
        Intrinsics.checkNotNullParameter(priceDescriptor2, "tax");
        Intrinsics.checkNotNullParameter(priceDescriptor3, "total");
        Intrinsics.checkNotNullParameter(str, "currencyCode");
        this.subTotal = priceDescriptor;
        this.tax = priceDescriptor2;
        this.total = priceDescriptor3;
        this.currencyCode = str;
    }

    public static /* synthetic */ PriceBreakDownSection copy$default(PriceBreakDownSection priceBreakDownSection, PriceDescriptor priceDescriptor, PriceDescriptor priceDescriptor2, PriceDescriptor priceDescriptor3, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            priceDescriptor = priceBreakDownSection.subTotal;
        }
        if ((i & 2) != 0) {
            priceDescriptor2 = priceBreakDownSection.tax;
        }
        if ((i & 4) != 0) {
            priceDescriptor3 = priceBreakDownSection.total;
        }
        if ((i & 8) != 0) {
            str = priceBreakDownSection.currencyCode;
        }
        return priceBreakDownSection.copy(priceDescriptor, priceDescriptor2, priceDescriptor3, str);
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
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCurrencyCode() {
        return this.currencyCode;
    }

    @NotNull
    public final PriceBreakDownSection copy(@NotNull PriceDescriptor subTotal, @NotNull PriceDescriptor tax, @NotNull PriceDescriptor total, @NotNull String currencyCode) {
        Intrinsics.checkNotNullParameter(subTotal, "subTotal");
        Intrinsics.checkNotNullParameter(tax, "tax");
        Intrinsics.checkNotNullParameter(total, "total");
        Intrinsics.checkNotNullParameter(currencyCode, "currencyCode");
        return new PriceBreakDownSection(subTotal, tax, total, currencyCode);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriceBreakDownSection)) {
            return false;
        }
        PriceBreakDownSection priceBreakDownSection = (PriceBreakDownSection) other;
        return Intrinsics.areEqual(this.subTotal, priceBreakDownSection.subTotal) && Intrinsics.areEqual(this.tax, priceBreakDownSection.tax) && Intrinsics.areEqual(this.total, priceBreakDownSection.total) && Intrinsics.areEqual(this.currencyCode, priceBreakDownSection.currencyCode);
    }

    @NotNull
    public final String getCurrencyCode() {
        return this.currencyCode;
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
        return (((((this.subTotal.hashCode() * 31) + this.tax.hashCode()) * 31) + this.total.hashCode()) * 31) + this.currencyCode.hashCode();
    }

    @NotNull
    public String toString() {
        return "PriceBreakDownSection(subTotal=" + this.subTotal + ", tax=" + this.tax + ", total=" + this.total + ", currencyCode=" + this.currencyCode + ")";
    }

    public /* synthetic */ PriceBreakDownSection(PriceDescriptor priceDescriptor, PriceDescriptor priceDescriptor2, PriceDescriptor priceDescriptor3, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(priceDescriptor, priceDescriptor2, priceDescriptor3, (i & 8) != 0 ? "USD" : str);
    }
}
