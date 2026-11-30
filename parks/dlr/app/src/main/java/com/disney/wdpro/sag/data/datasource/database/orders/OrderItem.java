package com.disney.wdpro.sag.data.datasource.database.orders;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.metadata.util.ServicesConstants;
import com.disney.wdpro.sag.deeplink.ScanAndGoDeepLinks;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b0\b\u0087\b\u0018\u00002\u00020\u0001B\u0081\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0007\u0012\u0006\u0010\u0013\u001a\u00020\u0007\u0012\u0006\u0010\u0014\u001a\u00020\u0007\u0012\u0006\u0010\u0015\u001a\u00020\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0007HÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00103\u001a\u00020\u000bHÆ\u0003J\u0010\u00104\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010#J\u000f\u00105\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eHÆ\u0003J\t\u00106\u001a\u00020\u0011HÆ\u0003J\t\u00107\u001a\u00020\u0007HÆ\u0003J\t\u00108\u001a\u00020\u0007HÆ\u0003J\t\u00109\u001a\u00020\u0007HÆ\u0003J\t\u0010:\u001a\u00020\u0007HÆ\u0003J¤\u0001\u0010;\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00072\b\b\u0002\u0010\u0013\u001a\u00020\u00072\b\b\u0002\u0010\u0014\u001a\u00020\u00072\b\b\u0002\u0010\u0015\u001a\u00020\u0007HÆ\u0001¢\u0006\u0002\u0010<J\u0013\u0010=\u001a\u00020\u00112\b\u0010>\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010?\u001a\u00020\u000bHÖ\u0001J\t\u0010@\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0019R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0019R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0015\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010$\u001a\u0004\b\"\u0010#R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\u0012\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001dR\u0011\u0010\u0013\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001dR\u0011\u0010\u0014\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001dR\u0011\u0010\u0015\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001d¨\u0006A"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/orders/OrderItem;", "", "orderId", "", "productId", ServicesConstants.NAME, "cost", "", ScanAndGoDeepLinks.DEEP_LINK_SKU_PARAM_KEY, "image", "quantity", "", "maxQuantity", "discounts", "", "Lcom/disney/wdpro/sag/data/datasource/database/orders/OrderItemDiscount;", "friendlyName", "", "originalTotal", "originalUnitCost", "unitCost", "total", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;FLjava/lang/String;Ljava/lang/String;ILjava/lang/Integer;Ljava/util/List;ZFFFF)V", "getOrderId", "()Ljava/lang/String;", "getProductId", "getName", "getCost", "()F", "getSku", "getImage", "getQuantity", "()I", "getMaxQuantity", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getDiscounts", "()Ljava/util/List;", "getFriendlyName", "()Z", "getOriginalTotal", "getOriginalUnitCost", "getUnitCost", "getTotal", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;FLjava/lang/String;Ljava/lang/String;ILjava/lang/Integer;Ljava/util/List;ZFFFF)Lcom/disney/wdpro/sag/data/datasource/database/orders/OrderItem;", "equals", "other", "hashCode", "toString", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class OrderItem {
    public static final int $stable = 8;
    private final float cost;

    @NotNull
    private final List<OrderItemDiscount> discounts;
    private final boolean friendlyName;

    @Nullable
    private final String image;

    @Nullable
    private final Integer maxQuantity;

    @NotNull
    private final String name;

    @NotNull
    private final String orderId;
    private final float originalTotal;
    private final float originalUnitCost;

    @NotNull
    private final String productId;
    private final int quantity;

    @NotNull
    private final String sku;
    private final float total;
    private final float unitCost;

    public OrderItem(@NotNull String str, @NotNull String str2, @NotNull String str3, float f, @NotNull String str4, @Nullable String str5, int i, @Nullable Integer num, @NotNull List<OrderItemDiscount> list, boolean z, float f2, float f3, float f4, float f5) {
        Intrinsics.checkNotNullParameter(str, "orderId");
        Intrinsics.checkNotNullParameter(str2, "productId");
        Intrinsics.checkNotNullParameter(str3, ServicesConstants.NAME);
        Intrinsics.checkNotNullParameter(str4, ScanAndGoDeepLinks.DEEP_LINK_SKU_PARAM_KEY);
        Intrinsics.checkNotNullParameter(list, "discounts");
        this.orderId = str;
        this.productId = str2;
        this.name = str3;
        this.cost = f;
        this.sku = str4;
        this.image = str5;
        this.quantity = i;
        this.maxQuantity = num;
        this.discounts = list;
        this.friendlyName = z;
        this.originalTotal = f2;
        this.originalUnitCost = f3;
        this.unitCost = f4;
        this.total = f5;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getFriendlyName() {
        return this.friendlyName;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final float getOriginalTotal() {
        return this.originalTotal;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final float getOriginalUnitCost() {
        return this.originalUnitCost;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final float getUnitCost() {
        return this.unitCost;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final float getTotal() {
        return this.total;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getCost() {
        return this.cost;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSku() {
        return this.sku;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getImage() {
        return this.image;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getQuantity() {
        return this.quantity;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Integer getMaxQuantity() {
        return this.maxQuantity;
    }

    @NotNull
    public final List<OrderItemDiscount> component9() {
        return this.discounts;
    }

    @NotNull
    public final OrderItem copy(@NotNull String orderId, @NotNull String productId, @NotNull String name, float cost, @NotNull String sku, @Nullable String image, int quantity, @Nullable Integer maxQuantity, @NotNull List<OrderItemDiscount> discounts, boolean friendlyName, float originalTotal, float originalUnitCost, float unitCost, float total) {
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(name, ServicesConstants.NAME);
        Intrinsics.checkNotNullParameter(sku, ScanAndGoDeepLinks.DEEP_LINK_SKU_PARAM_KEY);
        Intrinsics.checkNotNullParameter(discounts, "discounts");
        return new OrderItem(orderId, productId, name, cost, sku, image, quantity, maxQuantity, discounts, friendlyName, originalTotal, originalUnitCost, unitCost, total);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrderItem)) {
            return false;
        }
        OrderItem orderItem = (OrderItem) other;
        return Intrinsics.areEqual(this.orderId, orderItem.orderId) && Intrinsics.areEqual(this.productId, orderItem.productId) && Intrinsics.areEqual(this.name, orderItem.name) && Float.compare(this.cost, orderItem.cost) == 0 && Intrinsics.areEqual(this.sku, orderItem.sku) && Intrinsics.areEqual(this.image, orderItem.image) && this.quantity == orderItem.quantity && Intrinsics.areEqual(this.maxQuantity, orderItem.maxQuantity) && Intrinsics.areEqual(this.discounts, orderItem.discounts) && this.friendlyName == orderItem.friendlyName && Float.compare(this.originalTotal, orderItem.originalTotal) == 0 && Float.compare(this.originalUnitCost, orderItem.originalUnitCost) == 0 && Float.compare(this.unitCost, orderItem.unitCost) == 0 && Float.compare(this.total, orderItem.total) == 0;
    }

    public final float getCost() {
        return this.cost;
    }

    @NotNull
    public final List<OrderItemDiscount> getDiscounts() {
        return this.discounts;
    }

    public final boolean getFriendlyName() {
        return this.friendlyName;
    }

    @Nullable
    public final String getImage() {
        return this.image;
    }

    @Nullable
    public final Integer getMaxQuantity() {
        return this.maxQuantity;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final String getOrderId() {
        return this.orderId;
    }

    public final float getOriginalTotal() {
        return this.originalTotal;
    }

    public final float getOriginalUnitCost() {
        return this.originalUnitCost;
    }

    @NotNull
    public final String getProductId() {
        return this.productId;
    }

    public final int getQuantity() {
        return this.quantity;
    }

    @NotNull
    public final String getSku() {
        return this.sku;
    }

    public final float getTotal() {
        return this.total;
    }

    public final float getUnitCost() {
        return this.unitCost;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.orderId.hashCode() * 31) + this.productId.hashCode()) * 31) + this.name.hashCode()) * 31) + Float.hashCode(this.cost)) * 31) + this.sku.hashCode()) * 31;
        String str = this.image;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.quantity)) * 31;
        Integer num = this.maxQuantity;
        return ((((((((((((iHashCode2 + (num != null ? num.hashCode() : 0)) * 31) + this.discounts.hashCode()) * 31) + Boolean.hashCode(this.friendlyName)) * 31) + Float.hashCode(this.originalTotal)) * 31) + Float.hashCode(this.originalUnitCost)) * 31) + Float.hashCode(this.unitCost)) * 31) + Float.hashCode(this.total);
    }

    @NotNull
    public String toString() {
        return "OrderItem(orderId=" + this.orderId + ", productId=" + this.productId + ", name=" + this.name + ", cost=" + this.cost + ", sku=" + this.sku + ", image=" + this.image + ", quantity=" + this.quantity + ", maxQuantity=" + this.maxQuantity + ", discounts=" + this.discounts + ", friendlyName=" + this.friendlyName + ", originalTotal=" + this.originalTotal + ", originalUnitCost=" + this.originalUnitCost + ", unitCost=" + this.unitCost + ", total=" + this.total + ")";
    }
}
