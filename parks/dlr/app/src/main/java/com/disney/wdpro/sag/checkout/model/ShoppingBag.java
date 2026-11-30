package com.disney.wdpro.sag.checkout.model;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J/\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/sag/checkout/model/ShoppingBag;", "", "orderId", "", "orderTotal", "Lcom/disney/wdpro/sag/checkout/model/OrderTotal;", "items", "", "Lcom/disney/wdpro/sag/checkout/model/CheckoutItem;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/sag/checkout/model/OrderTotal;Ljava/util/List;)V", "getOrderId", "()Ljava/lang/String;", "getOrderTotal", "()Lcom/disney/wdpro/sag/checkout/model/OrderTotal;", "getItems", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class ShoppingBag {
    public static final int $stable = 8;

    @NotNull
    private final List<CheckoutItem> items;

    @Nullable
    private final String orderId;

    @NotNull
    private final OrderTotal orderTotal;

    public ShoppingBag(@Nullable String str, @NotNull OrderTotal orderTotal, @NotNull List<CheckoutItem> list) {
        Intrinsics.checkNotNullParameter(orderTotal, "orderTotal");
        Intrinsics.checkNotNullParameter(list, "items");
        this.orderId = str;
        this.orderTotal = orderTotal;
        this.items = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ShoppingBag copy$default(ShoppingBag shoppingBag, String str, OrderTotal orderTotal, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = shoppingBag.orderId;
        }
        if ((i & 2) != 0) {
            orderTotal = shoppingBag.orderTotal;
        }
        if ((i & 4) != 0) {
            list = shoppingBag.items;
        }
        return shoppingBag.copy(str, orderTotal, list);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final OrderTotal getOrderTotal() {
        return this.orderTotal;
    }

    @NotNull
    public final List<CheckoutItem> component3() {
        return this.items;
    }

    @NotNull
    public final ShoppingBag copy(@Nullable String orderId, @NotNull OrderTotal orderTotal, @NotNull List<CheckoutItem> items) {
        Intrinsics.checkNotNullParameter(orderTotal, "orderTotal");
        Intrinsics.checkNotNullParameter(items, "items");
        return new ShoppingBag(orderId, orderTotal, items);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShoppingBag)) {
            return false;
        }
        ShoppingBag shoppingBag = (ShoppingBag) other;
        return Intrinsics.areEqual(this.orderId, shoppingBag.orderId) && Intrinsics.areEqual(this.orderTotal, shoppingBag.orderTotal) && Intrinsics.areEqual(this.items, shoppingBag.items);
    }

    @NotNull
    public final List<CheckoutItem> getItems() {
        return this.items;
    }

    @Nullable
    public final String getOrderId() {
        return this.orderId;
    }

    @NotNull
    public final OrderTotal getOrderTotal() {
        return this.orderTotal;
    }

    public int hashCode() {
        String str = this.orderId;
        return ((((str == null ? 0 : str.hashCode()) * 31) + this.orderTotal.hashCode()) * 31) + this.items.hashCode();
    }

    @NotNull
    public String toString() {
        return "ShoppingBag(orderId=" + this.orderId + ", orderTotal=" + this.orderTotal + ", items=" + this.items + ")";
    }
}
