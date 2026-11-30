package com.disney.wdpro.ma.orion.services.ea.models;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003JO\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006$"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/Order;", "", "id", "", "subTotal", "", "displaySubTotal", "taxDue", "displayTaxDue", "total", "displayTotal", "<init>", "(Ljava/lang/String;FLjava/lang/String;FLjava/lang/String;FLjava/lang/String;)V", "getId", "()Ljava/lang/String;", "getSubTotal", "()F", "getDisplaySubTotal", "getTaxDue", "getDisplayTaxDue", "getTotal", "getDisplayTotal", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Order {

    @NotNull
    private final String displaySubTotal;

    @NotNull
    private final String displayTaxDue;

    @NotNull
    private final String displayTotal;

    @NotNull
    private final String id;
    private final float subTotal;
    private final float taxDue;
    private final float total;

    public Order(@NotNull String str, float f, @NotNull String str2, float f2, @NotNull String str3, float f3, @NotNull String str4) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, "displaySubTotal");
        Intrinsics.checkNotNullParameter(str3, "displayTaxDue");
        Intrinsics.checkNotNullParameter(str4, "displayTotal");
        this.id = str;
        this.subTotal = f;
        this.displaySubTotal = str2;
        this.taxDue = f2;
        this.displayTaxDue = str3;
        this.total = f3;
        this.displayTotal = str4;
    }

    public static /* synthetic */ Order copy$default(Order order, String str, float f, String str2, float f2, String str3, float f3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = order.id;
        }
        if ((i & 2) != 0) {
            f = order.subTotal;
        }
        if ((i & 4) != 0) {
            str2 = order.displaySubTotal;
        }
        if ((i & 8) != 0) {
            f2 = order.taxDue;
        }
        if ((i & 16) != 0) {
            str3 = order.displayTaxDue;
        }
        if ((i & 32) != 0) {
            f3 = order.total;
        }
        if ((i & 64) != 0) {
            str4 = order.displayTotal;
        }
        float f4 = f3;
        String str5 = str4;
        String str6 = str3;
        String str7 = str2;
        return order.copy(str, f, str7, f2, str6, f4, str5);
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
    public final Order copy(@NotNull String id, float subTotal, @NotNull String displaySubTotal, float taxDue, @NotNull String displayTaxDue, float total, @NotNull String displayTotal) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(displaySubTotal, "displaySubTotal");
        Intrinsics.checkNotNullParameter(displayTaxDue, "displayTaxDue");
        Intrinsics.checkNotNullParameter(displayTotal, "displayTotal");
        return new Order(id, subTotal, displaySubTotal, taxDue, displayTaxDue, total, displayTotal);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Order)) {
            return false;
        }
        Order order = (Order) other;
        return Intrinsics.areEqual(this.id, order.id) && Float.compare(this.subTotal, order.subTotal) == 0 && Intrinsics.areEqual(this.displaySubTotal, order.displaySubTotal) && Float.compare(this.taxDue, order.taxDue) == 0 && Intrinsics.areEqual(this.displayTaxDue, order.displayTaxDue) && Float.compare(this.total, order.total) == 0 && Intrinsics.areEqual(this.displayTotal, order.displayTotal);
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
        return (((((((((((this.id.hashCode() * 31) + Float.hashCode(this.subTotal)) * 31) + this.displaySubTotal.hashCode()) * 31) + Float.hashCode(this.taxDue)) * 31) + this.displayTaxDue.hashCode()) * 31) + Float.hashCode(this.total)) * 31) + this.displayTotal.hashCode();
    }

    @NotNull
    public String toString() {
        return "Order(id=" + this.id + ", subTotal=" + this.subTotal + ", displaySubTotal=" + this.displaySubTotal + ", taxDue=" + this.taxDue + ", displayTaxDue=" + this.displayTaxDue + ", total=" + this.total + ", displayTotal=" + this.displayTotal + ")";
    }
}
