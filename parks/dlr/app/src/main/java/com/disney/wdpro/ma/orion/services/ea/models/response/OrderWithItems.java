package com.disney.wdpro.ma.orion.services.ea.models.response;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B]\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0013J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0013J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0013J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010#\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fHÆ\u0003Jt\u0010$\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fHÆ\u0001¢\u0006\u0002\u0010%J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020*HÖ\u0001J\t\u0010+\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0016\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0015\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0018\u0010\u0013R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0019\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006,"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/OrderWithItems;", "", "id", "", "subTotal", "", "displaySubTotal", "taxDue", "displayTaxDue", "total", "displayTotal", "items", "", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/OrderItemResource;", "<init>", "(Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "getSubTotal", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getDisplaySubTotal", "getTaxDue", "getDisplayTaxDue", "getTotal", "getDisplayTotal", "getItems", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/util/List;)Lcom/disney/wdpro/ma/orion/services/ea/models/response/OrderWithItems;", "equals", "", "other", "hashCode", "", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrderWithItems {

    @Nullable
    private final String displaySubTotal;

    @Nullable
    private final String displayTaxDue;

    @Nullable
    private final String displayTotal;

    @Nullable
    private final String id;

    @Nullable
    private final List<OrderItemResource> items;

    @Nullable
    private final Float subTotal;

    @Nullable
    private final Float taxDue;

    @Nullable
    private final Float total;

    public OrderWithItems(@Nullable String str, @Nullable Float f, @Nullable String str2, @Nullable Float f2, @Nullable String str3, @Nullable Float f3, @Nullable String str4, @Nullable List<OrderItemResource> list) {
        this.id = str;
        this.subTotal = f;
        this.displaySubTotal = str2;
        this.taxDue = f2;
        this.displayTaxDue = str3;
        this.total = f3;
        this.displayTotal = str4;
        this.items = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrderWithItems copy$default(OrderWithItems orderWithItems, String str, Float f, String str2, Float f2, String str3, Float f3, String str4, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orderWithItems.id;
        }
        if ((i & 2) != 0) {
            f = orderWithItems.subTotal;
        }
        if ((i & 4) != 0) {
            str2 = orderWithItems.displaySubTotal;
        }
        if ((i & 8) != 0) {
            f2 = orderWithItems.taxDue;
        }
        if ((i & 16) != 0) {
            str3 = orderWithItems.displayTaxDue;
        }
        if ((i & 32) != 0) {
            f3 = orderWithItems.total;
        }
        if ((i & 64) != 0) {
            str4 = orderWithItems.displayTotal;
        }
        if ((i & 128) != 0) {
            list = orderWithItems.items;
        }
        String str5 = str4;
        List list2 = list;
        String str6 = str3;
        Float f4 = f3;
        return orderWithItems.copy(str, f, str2, f2, str6, f4, str5, list2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Float getSubTotal() {
        return this.subTotal;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDisplaySubTotal() {
        return this.displaySubTotal;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Float getTaxDue() {
        return this.taxDue;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDisplayTaxDue() {
        return this.displayTaxDue;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Float getTotal() {
        return this.total;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getDisplayTotal() {
        return this.displayTotal;
    }

    @Nullable
    public final List<OrderItemResource> component8() {
        return this.items;
    }

    @NotNull
    public final OrderWithItems copy(@Nullable String id, @Nullable Float subTotal, @Nullable String displaySubTotal, @Nullable Float taxDue, @Nullable String displayTaxDue, @Nullable Float total, @Nullable String displayTotal, @Nullable List<OrderItemResource> items) {
        return new OrderWithItems(id, subTotal, displaySubTotal, taxDue, displayTaxDue, total, displayTotal, items);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrderWithItems)) {
            return false;
        }
        OrderWithItems orderWithItems = (OrderWithItems) other;
        return Intrinsics.areEqual(this.id, orderWithItems.id) && Intrinsics.areEqual(this.subTotal, orderWithItems.subTotal) && Intrinsics.areEqual(this.displaySubTotal, orderWithItems.displaySubTotal) && Intrinsics.areEqual(this.taxDue, orderWithItems.taxDue) && Intrinsics.areEqual(this.displayTaxDue, orderWithItems.displayTaxDue) && Intrinsics.areEqual(this.total, orderWithItems.total) && Intrinsics.areEqual(this.displayTotal, orderWithItems.displayTotal) && Intrinsics.areEqual(this.items, orderWithItems.items);
    }

    @Nullable
    public final String getDisplaySubTotal() {
        return this.displaySubTotal;
    }

    @Nullable
    public final String getDisplayTaxDue() {
        return this.displayTaxDue;
    }

    @Nullable
    public final String getDisplayTotal() {
        return this.displayTotal;
    }

    @Nullable
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final List<OrderItemResource> getItems() {
        return this.items;
    }

    @Nullable
    public final Float getSubTotal() {
        return this.subTotal;
    }

    @Nullable
    public final Float getTaxDue() {
        return this.taxDue;
    }

    @Nullable
    public final Float getTotal() {
        return this.total;
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Float f = this.subTotal;
        int iHashCode2 = (iHashCode + (f == null ? 0 : f.hashCode())) * 31;
        String str2 = this.displaySubTotal;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Float f2 = this.taxDue;
        int iHashCode4 = (iHashCode3 + (f2 == null ? 0 : f2.hashCode())) * 31;
        String str3 = this.displayTaxDue;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Float f3 = this.total;
        int iHashCode6 = (iHashCode5 + (f3 == null ? 0 : f3.hashCode())) * 31;
        String str4 = this.displayTotal;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<OrderItemResource> list = this.items;
        return iHashCode7 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OrderWithItems(id=" + this.id + ", subTotal=" + this.subTotal + ", displaySubTotal=" + this.displaySubTotal + ", taxDue=" + this.taxDue + ", displayTaxDue=" + this.displayTaxDue + ", total=" + this.total + ", displayTotal=" + this.displayTotal + ", items=" + this.items + ")";
    }
}
