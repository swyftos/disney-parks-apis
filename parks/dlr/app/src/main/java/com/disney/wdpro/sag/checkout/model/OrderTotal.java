package com.disney.wdpro.sag.checkout.model;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u0010\u001a\u00020\u0011J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00112\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/sag/checkout/model/OrderTotal;", "", "subtotal", "", "tax", "total", "originalPrice", "totalDiscount", "<init>", "(FFFFF)V", "getSubtotal", "()F", "getTax", "getTotal", "getOriginalPrice", "getTotalDiscount", "hasTotalDiscount", "", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class OrderTotal {
    public static final int $stable = 0;
    private final float originalPrice;
    private final float subtotal;
    private final float tax;
    private final float total;
    private final float totalDiscount;

    public OrderTotal(float f, float f2, float f3, float f4, float f5) {
        this.subtotal = f;
        this.tax = f2;
        this.total = f3;
        this.originalPrice = f4;
        this.totalDiscount = f5;
    }

    public static /* synthetic */ OrderTotal copy$default(OrderTotal orderTotal, float f, float f2, float f3, float f4, float f5, int i, Object obj) {
        if ((i & 1) != 0) {
            f = orderTotal.subtotal;
        }
        if ((i & 2) != 0) {
            f2 = orderTotal.tax;
        }
        if ((i & 4) != 0) {
            f3 = orderTotal.total;
        }
        if ((i & 8) != 0) {
            f4 = orderTotal.originalPrice;
        }
        if ((i & 16) != 0) {
            f5 = orderTotal.totalDiscount;
        }
        float f6 = f5;
        float f7 = f3;
        return orderTotal.copy(f, f2, f7, f4, f6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final float getSubtotal() {
        return this.subtotal;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getTax() {
        return this.tax;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getTotal() {
        return this.total;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getOriginalPrice() {
        return this.originalPrice;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final float getTotalDiscount() {
        return this.totalDiscount;
    }

    @NotNull
    public final OrderTotal copy(float subtotal, float tax, float total, float originalPrice, float totalDiscount) {
        return new OrderTotal(subtotal, tax, total, originalPrice, totalDiscount);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrderTotal)) {
            return false;
        }
        OrderTotal orderTotal = (OrderTotal) other;
        return Float.compare(this.subtotal, orderTotal.subtotal) == 0 && Float.compare(this.tax, orderTotal.tax) == 0 && Float.compare(this.total, orderTotal.total) == 0 && Float.compare(this.originalPrice, orderTotal.originalPrice) == 0 && Float.compare(this.totalDiscount, orderTotal.totalDiscount) == 0;
    }

    public final float getOriginalPrice() {
        return this.originalPrice;
    }

    public final float getSubtotal() {
        return this.subtotal;
    }

    public final float getTax() {
        return this.tax;
    }

    public final float getTotal() {
        return this.total;
    }

    public final float getTotalDiscount() {
        return this.totalDiscount;
    }

    public final boolean hasTotalDiscount() {
        return this.totalDiscount > 0.0f;
    }

    public int hashCode() {
        return (((((((Float.hashCode(this.subtotal) * 31) + Float.hashCode(this.tax)) * 31) + Float.hashCode(this.total)) * 31) + Float.hashCode(this.originalPrice)) * 31) + Float.hashCode(this.totalDiscount);
    }

    @NotNull
    public String toString() {
        return "OrderTotal(subtotal=" + this.subtotal + ", tax=" + this.tax + ", total=" + this.total + ", originalPrice=" + this.originalPrice + ", totalDiscount=" + this.totalDiscount + ")";
    }
}
