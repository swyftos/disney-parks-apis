package com.disney.wdpro.ma.orion.services.ea.models;

import java.time.LocalDate;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BY\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010$\u001a\u00020\tHÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\tHÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\u000f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eHÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jm\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u00032\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010.\u001a\u00020/HÖ\u0001J\t\u00100\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0011\u0010\u000b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001aR\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0014R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0014¨\u00061"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/OrderItemResource;", "", "orderItemId", "", "product", "Lcom/disney/wdpro/ma/orion/services/ea/models/OrderItemProduct;", "productDate", "Ljava/time/LocalDate;", "totalPrice", "", "displayTotalPrice", "subTotal", "displaySubTotal", "guests", "", "Lcom/disney/wdpro/ma/orion/services/ea/models/Guest;", "warningStatus", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/services/ea/models/OrderItemProduct;Ljava/time/LocalDate;FLjava/lang/String;FLjava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getOrderItemId", "()Ljava/lang/String;", "getProduct", "()Lcom/disney/wdpro/ma/orion/services/ea/models/OrderItemProduct;", "getProductDate", "()Ljava/time/LocalDate;", "getTotalPrice", "()F", "getDisplayTotalPrice", "getSubTotal", "getDisplaySubTotal", "getGuests", "()Ljava/util/List;", "getWarningStatus", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrderItemResource {

    @NotNull
    private final String displaySubTotal;

    @NotNull
    private final String displayTotalPrice;

    @NotNull
    private final List<Guest> guests;

    @NotNull
    private final String orderItemId;

    @NotNull
    private final OrderItemProduct product;

    @Nullable
    private final LocalDate productDate;
    private final float subTotal;
    private final float totalPrice;

    @Nullable
    private final String warningStatus;

    public OrderItemResource(@NotNull String str, @NotNull OrderItemProduct orderItemProduct, @Nullable LocalDate localDate, float f, @NotNull String str2, float f2, @NotNull String str3, @NotNull List<Guest> list, @Nullable String str4) {
        Intrinsics.checkNotNullParameter(str, "orderItemId");
        Intrinsics.checkNotNullParameter(orderItemProduct, "product");
        Intrinsics.checkNotNullParameter(str2, "displayTotalPrice");
        Intrinsics.checkNotNullParameter(str3, "displaySubTotal");
        Intrinsics.checkNotNullParameter(list, "guests");
        this.orderItemId = str;
        this.product = orderItemProduct;
        this.productDate = localDate;
        this.totalPrice = f;
        this.displayTotalPrice = str2;
        this.subTotal = f2;
        this.displaySubTotal = str3;
        this.guests = list;
        this.warningStatus = str4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrderItemResource copy$default(OrderItemResource orderItemResource, String str, OrderItemProduct orderItemProduct, LocalDate localDate, float f, String str2, float f2, String str3, List list, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orderItemResource.orderItemId;
        }
        if ((i & 2) != 0) {
            orderItemProduct = orderItemResource.product;
        }
        if ((i & 4) != 0) {
            localDate = orderItemResource.productDate;
        }
        if ((i & 8) != 0) {
            f = orderItemResource.totalPrice;
        }
        if ((i & 16) != 0) {
            str2 = orderItemResource.displayTotalPrice;
        }
        if ((i & 32) != 0) {
            f2 = orderItemResource.subTotal;
        }
        if ((i & 64) != 0) {
            str3 = orderItemResource.displaySubTotal;
        }
        if ((i & 128) != 0) {
            list = orderItemResource.guests;
        }
        if ((i & 256) != 0) {
            str4 = orderItemResource.warningStatus;
        }
        List list2 = list;
        String str5 = str4;
        float f3 = f2;
        String str6 = str3;
        String str7 = str2;
        LocalDate localDate2 = localDate;
        return orderItemResource.copy(str, orderItemProduct, localDate2, f, str7, f3, str6, list2, str5);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOrderItemId() {
        return this.orderItemId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final OrderItemProduct getProduct() {
        return this.product;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final LocalDate getProductDate() {
        return this.productDate;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getTotalPrice() {
        return this.totalPrice;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDisplayTotalPrice() {
        return this.displayTotalPrice;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final float getSubTotal() {
        return this.subTotal;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getDisplaySubTotal() {
        return this.displaySubTotal;
    }

    @NotNull
    public final List<Guest> component8() {
        return this.guests;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getWarningStatus() {
        return this.warningStatus;
    }

    @NotNull
    public final OrderItemResource copy(@NotNull String orderItemId, @NotNull OrderItemProduct product, @Nullable LocalDate productDate, float totalPrice, @NotNull String displayTotalPrice, float subTotal, @NotNull String displaySubTotal, @NotNull List<Guest> guests, @Nullable String warningStatus) {
        Intrinsics.checkNotNullParameter(orderItemId, "orderItemId");
        Intrinsics.checkNotNullParameter(product, "product");
        Intrinsics.checkNotNullParameter(displayTotalPrice, "displayTotalPrice");
        Intrinsics.checkNotNullParameter(displaySubTotal, "displaySubTotal");
        Intrinsics.checkNotNullParameter(guests, "guests");
        return new OrderItemResource(orderItemId, product, productDate, totalPrice, displayTotalPrice, subTotal, displaySubTotal, guests, warningStatus);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrderItemResource)) {
            return false;
        }
        OrderItemResource orderItemResource = (OrderItemResource) other;
        return Intrinsics.areEqual(this.orderItemId, orderItemResource.orderItemId) && Intrinsics.areEqual(this.product, orderItemResource.product) && Intrinsics.areEqual(this.productDate, orderItemResource.productDate) && Float.compare(this.totalPrice, orderItemResource.totalPrice) == 0 && Intrinsics.areEqual(this.displayTotalPrice, orderItemResource.displayTotalPrice) && Float.compare(this.subTotal, orderItemResource.subTotal) == 0 && Intrinsics.areEqual(this.displaySubTotal, orderItemResource.displaySubTotal) && Intrinsics.areEqual(this.guests, orderItemResource.guests) && Intrinsics.areEqual(this.warningStatus, orderItemResource.warningStatus);
    }

    @NotNull
    public final String getDisplaySubTotal() {
        return this.displaySubTotal;
    }

    @NotNull
    public final String getDisplayTotalPrice() {
        return this.displayTotalPrice;
    }

    @NotNull
    public final List<Guest> getGuests() {
        return this.guests;
    }

    @NotNull
    public final String getOrderItemId() {
        return this.orderItemId;
    }

    @NotNull
    public final OrderItemProduct getProduct() {
        return this.product;
    }

    @Nullable
    public final LocalDate getProductDate() {
        return this.productDate;
    }

    public final float getSubTotal() {
        return this.subTotal;
    }

    public final float getTotalPrice() {
        return this.totalPrice;
    }

    @Nullable
    public final String getWarningStatus() {
        return this.warningStatus;
    }

    public int hashCode() {
        int iHashCode = ((this.orderItemId.hashCode() * 31) + this.product.hashCode()) * 31;
        LocalDate localDate = this.productDate;
        int iHashCode2 = (((((((((((iHashCode + (localDate == null ? 0 : localDate.hashCode())) * 31) + Float.hashCode(this.totalPrice)) * 31) + this.displayTotalPrice.hashCode()) * 31) + Float.hashCode(this.subTotal)) * 31) + this.displaySubTotal.hashCode()) * 31) + this.guests.hashCode()) * 31;
        String str = this.warningStatus;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OrderItemResource(orderItemId=" + this.orderItemId + ", product=" + this.product + ", productDate=" + this.productDate + ", totalPrice=" + this.totalPrice + ", displayTotalPrice=" + this.displayTotalPrice + ", subTotal=" + this.subTotal + ", displaySubTotal=" + this.displaySubTotal + ", guests=" + this.guests + ", warningStatus=" + this.warningStatus + ")";
    }
}
