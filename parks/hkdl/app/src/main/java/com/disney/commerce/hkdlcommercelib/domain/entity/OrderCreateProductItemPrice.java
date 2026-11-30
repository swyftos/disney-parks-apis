package com.disney.commerce.hkdlcommercelib.domain.entity;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u0011\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003JD\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000e\u0010\fR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000f\u0010\fR\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001f"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/domain/entity/OrderCreateProductItemPrice;", C4Constants.LogDomain.DEFAULT, "unitPrice", C4Constants.LogDomain.DEFAULT, "unitPriceAdjustment", "totalPrice", "discounts", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/domain/entity/OrderCreateProductItemDiscountList;", "<init>", "(Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/util/List;)V", "getUnitPrice", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getUnitPriceAdjustment", "getTotalPrice", "getDiscounts", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/util/List;)Lcom/disney/commerce/hkdlcommercelib/domain/entity/OrderCreateProductItemPrice;", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class OrderCreateProductItemPrice {
    public static final int $stable = 8;
    private final List<OrderCreateProductItemDiscountList> discounts;
    private final Double totalPrice;
    private final Double unitPrice;
    private final Double unitPriceAdjustment;

    public OrderCreateProductItemPrice(Double d, Double d2, Double d3, List<OrderCreateProductItemDiscountList> list) {
        this.unitPrice = d;
        this.unitPriceAdjustment = d2;
        this.totalPrice = d3;
        this.discounts = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrderCreateProductItemPrice copy$default(OrderCreateProductItemPrice orderCreateProductItemPrice, Double d, Double d2, Double d3, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            d = orderCreateProductItemPrice.unitPrice;
        }
        if ((i & 2) != 0) {
            d2 = orderCreateProductItemPrice.unitPriceAdjustment;
        }
        if ((i & 4) != 0) {
            d3 = orderCreateProductItemPrice.totalPrice;
        }
        if ((i & 8) != 0) {
            list = orderCreateProductItemPrice.discounts;
        }
        return orderCreateProductItemPrice.copy(d, d2, d3, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Double getUnitPrice() {
        return this.unitPrice;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Double getUnitPriceAdjustment() {
        return this.unitPriceAdjustment;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Double getTotalPrice() {
        return this.totalPrice;
    }

    public final List<OrderCreateProductItemDiscountList> component4() {
        return this.discounts;
    }

    public final OrderCreateProductItemPrice copy(Double unitPrice, Double unitPriceAdjustment, Double totalPrice, List<OrderCreateProductItemDiscountList> discounts) {
        return new OrderCreateProductItemPrice(unitPrice, unitPriceAdjustment, totalPrice, discounts);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrderCreateProductItemPrice)) {
            return false;
        }
        OrderCreateProductItemPrice orderCreateProductItemPrice = (OrderCreateProductItemPrice) other;
        return Intrinsics.areEqual(this.unitPrice, orderCreateProductItemPrice.unitPrice) && Intrinsics.areEqual(this.unitPriceAdjustment, orderCreateProductItemPrice.unitPriceAdjustment) && Intrinsics.areEqual(this.totalPrice, orderCreateProductItemPrice.totalPrice) && Intrinsics.areEqual(this.discounts, orderCreateProductItemPrice.discounts);
    }

    public final List<OrderCreateProductItemDiscountList> getDiscounts() {
        return this.discounts;
    }

    public final Double getTotalPrice() {
        return this.totalPrice;
    }

    public final Double getUnitPrice() {
        return this.unitPrice;
    }

    public final Double getUnitPriceAdjustment() {
        return this.unitPriceAdjustment;
    }

    public int hashCode() {
        Double d = this.unitPrice;
        int iHashCode = (d == null ? 0 : d.hashCode()) * 31;
        Double d2 = this.unitPriceAdjustment;
        int iHashCode2 = (iHashCode + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.totalPrice;
        int iHashCode3 = (iHashCode2 + (d3 == null ? 0 : d3.hashCode())) * 31;
        List<OrderCreateProductItemDiscountList> list = this.discounts;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "OrderCreateProductItemPrice(unitPrice=" + this.unitPrice + ", unitPriceAdjustment=" + this.unitPriceAdjustment + ", totalPrice=" + this.totalPrice + ", discounts=" + this.discounts + ")";
    }
}
