package com.disney.wdpro.sag.data.datasource.database.orders;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.confirmation.OrderConfirmationFragment;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0093\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\u0006\u0010\u000e\u001a\u00020\u0005\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u000b\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0003\u0012\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u000b\u0012\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u000b¢\u0006\u0004\b\u0019\u0010\u001aJ\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0005HÆ\u0003J\t\u00100\u001a\u00020\u0005HÆ\u0003J\t\u00101\u001a\u00020\u0005HÆ\u0003J\t\u00102\u001a\u00020\tHÆ\u0003J\u000f\u00103\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003J\t\u00104\u001a\u00020\u0005HÆ\u0003J\t\u00105\u001a\u00020\u0005HÆ\u0003J\u000f\u00106\u001a\b\u0012\u0004\u0012\u00020\u00100\u000bHÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0013HÆ\u0003J\t\u00109\u001a\u00020\u0003HÆ\u0003J\u0011\u0010:\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u000bHÆ\u0003J\u0011\u0010;\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u000bHÆ\u0003J±\u0001\u0010<\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u00052\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u000b2\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00032\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u000b2\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u000bHÆ\u0001J\u0013\u0010=\u001a\u00020>2\b\u0010?\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010@\u001a\u00020AHÖ\u0001J\t\u0010B\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001eR\u0016\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\r\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001eR\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001eR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u000b¢\u0006\b\n\u0000\u001a\u0004\b'\u0010$R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001cR\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\u0014\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001cR\u0019\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b,\u0010$R\u0019\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b-\u0010$¨\u0006C"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/orders/Order;", "", "orderId", "", "total", "", "subTotal", "taxes", OrderConfirmationFragment.PURCHASE_DATE, "", "items", "", "Lcom/disney/wdpro/sag/data/datasource/database/orders/OrderItem;", "totalDiscount", "originalPrice", "paymentMethods", "Lcom/disney/wdpro/sag/data/datasource/database/orders/OrderPaymentMethod;", "confirmationId", "orderStore", "Lcom/disney/wdpro/sag/data/datasource/database/orders/OrderStore;", "swidUser", "discounts", "Lcom/disney/wdpro/sag/data/datasource/database/orders/OrderDiscount;", "fees", "Lcom/disney/wdpro/sag/data/datasource/database/orders/OrderFee;", "<init>", "(Ljava/lang/String;FFFJLjava/util/List;FFLjava/util/List;Ljava/lang/String;Lcom/disney/wdpro/sag/data/datasource/database/orders/OrderStore;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getOrderId", "()Ljava/lang/String;", "getTotal", "()F", "getSubTotal", "getTaxes", "getPurchaseDate", "()J", "getItems", "()Ljava/util/List;", "getTotalDiscount", "getOriginalPrice", "getPaymentMethods", "getConfirmationId", "getOrderStore", "()Lcom/disney/wdpro/sag/data/datasource/database/orders/OrderStore;", "getSwidUser", "getDiscounts", "getFees", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "equals", "", "other", "hashCode", "", "toString", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class Order {
    public static final int $stable = 8;

    @NotNull
    private final String confirmationId;

    @Nullable
    private final List<OrderDiscount> discounts;

    @Nullable
    private final List<OrderFee> fees;

    @NotNull
    private final List<OrderItem> items;

    @NotNull
    private final String orderId;

    @NotNull
    private final OrderStore orderStore;
    private final float originalPrice;

    @NotNull
    private final List<OrderPaymentMethod> paymentMethods;
    private final long purchaseDate;
    private final float subTotal;

    @NotNull
    private final String swidUser;
    private final float taxes;
    private final float total;
    private final float totalDiscount;

    public Order(@NotNull String str, float f, float f2, float f3, long j, @NotNull List<OrderItem> list, float f4, float f5, @NotNull List<OrderPaymentMethod> list2, @NotNull String str2, @NotNull OrderStore orderStore, @NotNull String str3, @Nullable List<OrderDiscount> list3, @Nullable List<OrderFee> list4) {
        Intrinsics.checkNotNullParameter(str, "orderId");
        Intrinsics.checkNotNullParameter(list, "items");
        Intrinsics.checkNotNullParameter(list2, "paymentMethods");
        Intrinsics.checkNotNullParameter(str2, "confirmationId");
        Intrinsics.checkNotNullParameter(orderStore, "orderStore");
        Intrinsics.checkNotNullParameter(str3, "swidUser");
        this.orderId = str;
        this.total = f;
        this.subTotal = f2;
        this.taxes = f3;
        this.purchaseDate = j;
        this.items = list;
        this.totalDiscount = f4;
        this.originalPrice = f5;
        this.paymentMethods = list2;
        this.confirmationId = str2;
        this.orderStore = orderStore;
        this.swidUser = str3;
        this.discounts = list3;
        this.fees = list4;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getConfirmationId() {
        return this.confirmationId;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final OrderStore getOrderStore() {
        return this.orderStore;
    }

    @NotNull
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getSwidUser() {
        return this.swidUser;
    }

    @Nullable
    public final List<OrderDiscount> component13() {
        return this.discounts;
    }

    @Nullable
    public final List<OrderFee> component14() {
        return this.fees;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getTotal() {
        return this.total;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getSubTotal() {
        return this.subTotal;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getTaxes() {
        return this.taxes;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getPurchaseDate() {
        return this.purchaseDate;
    }

    @NotNull
    public final List<OrderItem> component6() {
        return this.items;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final float getTotalDiscount() {
        return this.totalDiscount;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final float getOriginalPrice() {
        return this.originalPrice;
    }

    @NotNull
    public final List<OrderPaymentMethod> component9() {
        return this.paymentMethods;
    }

    @NotNull
    public final Order copy(@NotNull String orderId, float total, float subTotal, float taxes, long purchaseDate, @NotNull List<OrderItem> items, float totalDiscount, float originalPrice, @NotNull List<OrderPaymentMethod> paymentMethods, @NotNull String confirmationId, @NotNull OrderStore orderStore, @NotNull String swidUser, @Nullable List<OrderDiscount> discounts, @Nullable List<OrderFee> fees) {
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(paymentMethods, "paymentMethods");
        Intrinsics.checkNotNullParameter(confirmationId, "confirmationId");
        Intrinsics.checkNotNullParameter(orderStore, "orderStore");
        Intrinsics.checkNotNullParameter(swidUser, "swidUser");
        return new Order(orderId, total, subTotal, taxes, purchaseDate, items, totalDiscount, originalPrice, paymentMethods, confirmationId, orderStore, swidUser, discounts, fees);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Order)) {
            return false;
        }
        Order order = (Order) other;
        return Intrinsics.areEqual(this.orderId, order.orderId) && Float.compare(this.total, order.total) == 0 && Float.compare(this.subTotal, order.subTotal) == 0 && Float.compare(this.taxes, order.taxes) == 0 && this.purchaseDate == order.purchaseDate && Intrinsics.areEqual(this.items, order.items) && Float.compare(this.totalDiscount, order.totalDiscount) == 0 && Float.compare(this.originalPrice, order.originalPrice) == 0 && Intrinsics.areEqual(this.paymentMethods, order.paymentMethods) && Intrinsics.areEqual(this.confirmationId, order.confirmationId) && Intrinsics.areEqual(this.orderStore, order.orderStore) && Intrinsics.areEqual(this.swidUser, order.swidUser) && Intrinsics.areEqual(this.discounts, order.discounts) && Intrinsics.areEqual(this.fees, order.fees);
    }

    @NotNull
    public final String getConfirmationId() {
        return this.confirmationId;
    }

    @Nullable
    public final List<OrderDiscount> getDiscounts() {
        return this.discounts;
    }

    @Nullable
    public final List<OrderFee> getFees() {
        return this.fees;
    }

    @NotNull
    public final List<OrderItem> getItems() {
        return this.items;
    }

    @NotNull
    public final String getOrderId() {
        return this.orderId;
    }

    @NotNull
    public final OrderStore getOrderStore() {
        return this.orderStore;
    }

    public final float getOriginalPrice() {
        return this.originalPrice;
    }

    @NotNull
    public final List<OrderPaymentMethod> getPaymentMethods() {
        return this.paymentMethods;
    }

    public final long getPurchaseDate() {
        return this.purchaseDate;
    }

    public final float getSubTotal() {
        return this.subTotal;
    }

    @NotNull
    public final String getSwidUser() {
        return this.swidUser;
    }

    public final float getTaxes() {
        return this.taxes;
    }

    public final float getTotal() {
        return this.total;
    }

    public final float getTotalDiscount() {
        return this.totalDiscount;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((((((this.orderId.hashCode() * 31) + Float.hashCode(this.total)) * 31) + Float.hashCode(this.subTotal)) * 31) + Float.hashCode(this.taxes)) * 31) + Long.hashCode(this.purchaseDate)) * 31) + this.items.hashCode()) * 31) + Float.hashCode(this.totalDiscount)) * 31) + Float.hashCode(this.originalPrice)) * 31) + this.paymentMethods.hashCode()) * 31) + this.confirmationId.hashCode()) * 31) + this.orderStore.hashCode()) * 31) + this.swidUser.hashCode()) * 31;
        List<OrderDiscount> list = this.discounts;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<OrderFee> list2 = this.fees;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Order(orderId=" + this.orderId + ", total=" + this.total + ", subTotal=" + this.subTotal + ", taxes=" + this.taxes + ", purchaseDate=" + this.purchaseDate + ", items=" + this.items + ", totalDiscount=" + this.totalDiscount + ", originalPrice=" + this.originalPrice + ", paymentMethods=" + this.paymentMethods + ", confirmationId=" + this.confirmationId + ", orderStore=" + this.orderStore + ", swidUser=" + this.swidUser + ", discounts=" + this.discounts + ", fees=" + this.fees + ")";
    }
}
