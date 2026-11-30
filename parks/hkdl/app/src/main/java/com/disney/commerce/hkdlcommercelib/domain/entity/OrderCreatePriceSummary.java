package com.disney.commerce.hkdlcommercelib.domain.entity;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005HÆ\u0003JI\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010¨\u0006!"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/domain/entity/OrderCreatePriceSummary;", C4Constants.LogDomain.DEFAULT, "originalPrice", C4Constants.LogDomain.DEFAULT, "discounts", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/domain/entity/OrderCreateProductItemDiscountList;", "rounding", "price", "charges", "Lcom/disney/commerce/hkdlcommercelib/domain/entity/OrderCreateCharge;", "<init>", "(DLjava/util/List;DDLjava/util/List;)V", "getOriginalPrice", "()D", "getDiscounts", "()Ljava/util/List;", "getRounding", "getPrice", "getCharges", "component1", "component2", "component3", "component4", "component5", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class OrderCreatePriceSummary {
    public static final int $stable = 8;
    private final List<OrderCreateCharge> charges;
    private final List<OrderCreateProductItemDiscountList> discounts;
    private final double originalPrice;
    private final double price;
    private final double rounding;

    public OrderCreatePriceSummary(double d, List<OrderCreateProductItemDiscountList> list, double d2, double d3, List<OrderCreateCharge> list2) {
        Intrinsics.checkNotNullParameter(list, "discounts");
        this.originalPrice = d;
        this.discounts = list;
        this.rounding = d2;
        this.price = d3;
        this.charges = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrderCreatePriceSummary copy$default(OrderCreatePriceSummary orderCreatePriceSummary, double d, List list, double d2, double d3, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            d = orderCreatePriceSummary.originalPrice;
        }
        double d4 = d;
        if ((i & 2) != 0) {
            list = orderCreatePriceSummary.discounts;
        }
        List list3 = list;
        if ((i & 4) != 0) {
            d2 = orderCreatePriceSummary.rounding;
        }
        return orderCreatePriceSummary.copy(d4, list3, d2, (i & 8) != 0 ? orderCreatePriceSummary.price : d3, (i & 16) != 0 ? orderCreatePriceSummary.charges : list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getOriginalPrice() {
        return this.originalPrice;
    }

    public final List<OrderCreateProductItemDiscountList> component2() {
        return this.discounts;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getRounding() {
        return this.rounding;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final double getPrice() {
        return this.price;
    }

    public final List<OrderCreateCharge> component5() {
        return this.charges;
    }

    public final OrderCreatePriceSummary copy(double originalPrice, List<OrderCreateProductItemDiscountList> discounts, double rounding, double price, List<OrderCreateCharge> charges) {
        Intrinsics.checkNotNullParameter(discounts, "discounts");
        return new OrderCreatePriceSummary(originalPrice, discounts, rounding, price, charges);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrderCreatePriceSummary)) {
            return false;
        }
        OrderCreatePriceSummary orderCreatePriceSummary = (OrderCreatePriceSummary) other;
        return Double.compare(this.originalPrice, orderCreatePriceSummary.originalPrice) == 0 && Intrinsics.areEqual(this.discounts, orderCreatePriceSummary.discounts) && Double.compare(this.rounding, orderCreatePriceSummary.rounding) == 0 && Double.compare(this.price, orderCreatePriceSummary.price) == 0 && Intrinsics.areEqual(this.charges, orderCreatePriceSummary.charges);
    }

    public final List<OrderCreateCharge> getCharges() {
        return this.charges;
    }

    public final List<OrderCreateProductItemDiscountList> getDiscounts() {
        return this.discounts;
    }

    public final double getOriginalPrice() {
        return this.originalPrice;
    }

    public final double getPrice() {
        return this.price;
    }

    public final double getRounding() {
        return this.rounding;
    }

    public int hashCode() {
        int iHashCode = ((((((Double.hashCode(this.originalPrice) * 31) + this.discounts.hashCode()) * 31) + Double.hashCode(this.rounding)) * 31) + Double.hashCode(this.price)) * 31;
        List<OrderCreateCharge> list = this.charges;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        return "OrderCreatePriceSummary(originalPrice=" + this.originalPrice + ", discounts=" + this.discounts + ", rounding=" + this.rounding + ", price=" + this.price + ", charges=" + this.charges + ")";
    }
}
