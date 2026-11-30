package com.disney.wdpro.ma.orion.services.ea.models.response;

import java.time.LocalDate;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bg\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0010\u0010%\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u001aJ\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010'\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u001aJ\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010)\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eHÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0080\u0001\u0010+\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010,J\u0013\u0010-\u001a\u00020.2\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00100\u001a\u000201HÖ\u0001J\t\u00102\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u001d\u0010\u001aR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0014R\u0019\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0014¨\u00063"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/OrderItemResource;", "", "orderItemId", "", "product", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/OrderItemProduct;", "productDate", "Ljava/time/LocalDate;", "totalPrice", "", "displayTotalPrice", "subTotal", "displaySubTotal", "guests", "", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/Guest;", "warningStatus", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/services/ea/models/response/OrderItemProduct;Ljava/time/LocalDate;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getOrderItemId", "()Ljava/lang/String;", "getProduct", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/OrderItemProduct;", "getProductDate", "()Ljava/time/LocalDate;", "getTotalPrice", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getDisplayTotalPrice", "getSubTotal", "getDisplaySubTotal", "getGuests", "()Ljava/util/List;", "getWarningStatus", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/services/ea/models/response/OrderItemProduct;Ljava/time/LocalDate;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)Lcom/disney/wdpro/ma/orion/services/ea/models/response/OrderItemResource;", "equals", "", "other", "hashCode", "", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrderItemResource {

    @Nullable
    private final String displaySubTotal;

    @Nullable
    private final String displayTotalPrice;

    @Nullable
    private final List<Guest> guests;

    @Nullable
    private final String orderItemId;

    @Nullable
    private final OrderItemProduct product;

    @Nullable
    private final LocalDate productDate;

    @Nullable
    private final Float subTotal;

    @Nullable
    private final Float totalPrice;

    @Nullable
    private final String warningStatus;

    public OrderItemResource(@Nullable String str, @Nullable OrderItemProduct orderItemProduct, @Nullable LocalDate localDate, @Nullable Float f, @Nullable String str2, @Nullable Float f2, @Nullable String str3, @Nullable List<Guest> list, @Nullable String str4) {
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
    public static /* synthetic */ OrderItemResource copy$default(OrderItemResource orderItemResource, String str, OrderItemProduct orderItemProduct, LocalDate localDate, Float f, String str2, Float f2, String str3, List list, String str4, int i, Object obj) {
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
        Float f3 = f2;
        String str6 = str3;
        String str7 = str2;
        LocalDate localDate2 = localDate;
        return orderItemResource.copy(str, orderItemProduct, localDate2, f, str7, f3, str6, list2, str5);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOrderItemId() {
        return this.orderItemId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final OrderItemProduct getProduct() {
        return this.product;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final LocalDate getProductDate() {
        return this.productDate;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Float getTotalPrice() {
        return this.totalPrice;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDisplayTotalPrice() {
        return this.displayTotalPrice;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Float getSubTotal() {
        return this.subTotal;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getDisplaySubTotal() {
        return this.displaySubTotal;
    }

    @Nullable
    public final List<Guest> component8() {
        return this.guests;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getWarningStatus() {
        return this.warningStatus;
    }

    @NotNull
    public final OrderItemResource copy(@Nullable String orderItemId, @Nullable OrderItemProduct product, @Nullable LocalDate productDate, @Nullable Float totalPrice, @Nullable String displayTotalPrice, @Nullable Float subTotal, @Nullable String displaySubTotal, @Nullable List<Guest> guests, @Nullable String warningStatus) {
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
        return Intrinsics.areEqual(this.orderItemId, orderItemResource.orderItemId) && Intrinsics.areEqual(this.product, orderItemResource.product) && Intrinsics.areEqual(this.productDate, orderItemResource.productDate) && Intrinsics.areEqual(this.totalPrice, orderItemResource.totalPrice) && Intrinsics.areEqual(this.displayTotalPrice, orderItemResource.displayTotalPrice) && Intrinsics.areEqual(this.subTotal, orderItemResource.subTotal) && Intrinsics.areEqual(this.displaySubTotal, orderItemResource.displaySubTotal) && Intrinsics.areEqual(this.guests, orderItemResource.guests) && Intrinsics.areEqual(this.warningStatus, orderItemResource.warningStatus);
    }

    @Nullable
    public final String getDisplaySubTotal() {
        return this.displaySubTotal;
    }

    @Nullable
    public final String getDisplayTotalPrice() {
        return this.displayTotalPrice;
    }

    @Nullable
    public final List<Guest> getGuests() {
        return this.guests;
    }

    @Nullable
    public final String getOrderItemId() {
        return this.orderItemId;
    }

    @Nullable
    public final OrderItemProduct getProduct() {
        return this.product;
    }

    @Nullable
    public final LocalDate getProductDate() {
        return this.productDate;
    }

    @Nullable
    public final Float getSubTotal() {
        return this.subTotal;
    }

    @Nullable
    public final Float getTotalPrice() {
        return this.totalPrice;
    }

    @Nullable
    public final String getWarningStatus() {
        return this.warningStatus;
    }

    public int hashCode() {
        String str = this.orderItemId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        OrderItemProduct orderItemProduct = this.product;
        int iHashCode2 = (iHashCode + (orderItemProduct == null ? 0 : orderItemProduct.hashCode())) * 31;
        LocalDate localDate = this.productDate;
        int iHashCode3 = (iHashCode2 + (localDate == null ? 0 : localDate.hashCode())) * 31;
        Float f = this.totalPrice;
        int iHashCode4 = (iHashCode3 + (f == null ? 0 : f.hashCode())) * 31;
        String str2 = this.displayTotalPrice;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Float f2 = this.subTotal;
        int iHashCode6 = (iHashCode5 + (f2 == null ? 0 : f2.hashCode())) * 31;
        String str3 = this.displaySubTotal;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<Guest> list = this.guests;
        int iHashCode8 = (iHashCode7 + (list == null ? 0 : list.hashCode())) * 31;
        String str4 = this.warningStatus;
        return iHashCode8 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OrderItemResource(orderItemId=" + this.orderItemId + ", product=" + this.product + ", productDate=" + this.productDate + ", totalPrice=" + this.totalPrice + ", displayTotalPrice=" + this.displayTotalPrice + ", subTotal=" + this.subTotal + ", displaySubTotal=" + this.displaySubTotal + ", guests=" + this.guests + ", warningStatus=" + this.warningStatus + ")";
    }
}
