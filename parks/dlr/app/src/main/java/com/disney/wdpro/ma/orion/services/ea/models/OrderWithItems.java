package com.disney.wdpro.ma.orion.services.ea.models;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0003J_\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00032\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006*"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/OrderWithItems;", "", "id", "", "subTotal", "", "displaySubTotal", "taxDue", "displayTaxDue", "total", "displayTotal", "items", "", "Lcom/disney/wdpro/ma/orion/services/ea/models/OrderItemResource;", "<init>", "(Ljava/lang/String;FLjava/lang/String;FLjava/lang/String;FLjava/lang/String;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "getSubTotal", "()F", "getDisplaySubTotal", "getTaxDue", "getDisplayTaxDue", "getTotal", "getDisplayTotal", "getItems", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrderWithItems {

    @NotNull
    private final String displaySubTotal;

    @NotNull
    private final String displayTaxDue;

    @NotNull
    private final String displayTotal;

    @NotNull
    private final String id;

    @NotNull
    private final List<OrderItemResource> items;
    private final float subTotal;
    private final float taxDue;
    private final float total;

    public OrderWithItems(@NotNull String str, float f, @NotNull String str2, float f2, @NotNull String str3, float f3, @NotNull String str4, @NotNull List<OrderItemResource> list) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, "displaySubTotal");
        Intrinsics.checkNotNullParameter(str3, "displayTaxDue");
        Intrinsics.checkNotNullParameter(str4, "displayTotal");
        Intrinsics.checkNotNullParameter(list, "items");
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
    public static /* synthetic */ OrderWithItems copy$default(OrderWithItems orderWithItems, String str, float f, String str2, float f2, String str3, float f3, String str4, List list, int i, Object obj) {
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
        float f4 = f3;
        return orderWithItems.copy(str, f, str2, f2, str6, f4, str5, list2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getSubTotal() {
        return this.subTotal;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDisplaySubTotal() {
        return this.displaySubTotal;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getTaxDue() {
        return this.taxDue;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDisplayTaxDue() {
        return this.displayTaxDue;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final float getTotal() {
        return this.total;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getDisplayTotal() {
        return this.displayTotal;
    }

    @NotNull
    public final List<OrderItemResource> component8() {
        return this.items;
    }

    @NotNull
    public final OrderWithItems copy(@NotNull String id, float subTotal, @NotNull String displaySubTotal, float taxDue, @NotNull String displayTaxDue, float total, @NotNull String displayTotal, @NotNull List<OrderItemResource> items) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(displaySubTotal, "displaySubTotal");
        Intrinsics.checkNotNullParameter(displayTaxDue, "displayTaxDue");
        Intrinsics.checkNotNullParameter(displayTotal, "displayTotal");
        Intrinsics.checkNotNullParameter(items, "items");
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
        return Intrinsics.areEqual(this.id, orderWithItems.id) && Float.compare(this.subTotal, orderWithItems.subTotal) == 0 && Intrinsics.areEqual(this.displaySubTotal, orderWithItems.displaySubTotal) && Float.compare(this.taxDue, orderWithItems.taxDue) == 0 && Intrinsics.areEqual(this.displayTaxDue, orderWithItems.displayTaxDue) && Float.compare(this.total, orderWithItems.total) == 0 && Intrinsics.areEqual(this.displayTotal, orderWithItems.displayTotal) && Intrinsics.areEqual(this.items, orderWithItems.items);
    }

    @NotNull
    public final String getDisplaySubTotal() {
        return this.displaySubTotal;
    }

    @NotNull
    public final String getDisplayTaxDue() {
        return this.displayTaxDue;
    }

    @NotNull
    public final String getDisplayTotal() {
        return this.displayTotal;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final List<OrderItemResource> getItems() {
        return this.items;
    }

    public final float getSubTotal() {
        return this.subTotal;
    }

    public final float getTaxDue() {
        return this.taxDue;
    }

    public final float getTotal() {
        return this.total;
    }

    public int hashCode() {
        return (((((((((((((this.id.hashCode() * 31) + Float.hashCode(this.subTotal)) * 31) + this.displaySubTotal.hashCode()) * 31) + Float.hashCode(this.taxDue)) * 31) + this.displayTaxDue.hashCode()) * 31) + Float.hashCode(this.total)) * 31) + this.displayTotal.hashCode()) * 31) + this.items.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrderWithItems(id=" + this.id + ", subTotal=" + this.subTotal + ", displaySubTotal=" + this.displaySubTotal + ", taxDue=" + this.taxDue + ", displayTaxDue=" + this.displayTaxDue + ", total=" + this.total + ", displayTotal=" + this.displayTotal + ", items=" + this.items + ")";
    }
}
