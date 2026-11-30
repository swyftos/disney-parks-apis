package com.disney.wdpro.ma.orion.services.ea.models.response;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0010J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0010J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0010J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jb\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u001fJ\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0013\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0015\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0015\u0010\u0010R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000e¨\u0006&"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/Order;", "", "id", "", "subTotal", "", "displaySubTotal", "taxDue", "displayTaxDue", "total", "displayTotal", "<init>", "(Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getSubTotal", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getDisplaySubTotal", "getTaxDue", "getDisplayTaxDue", "getTotal", "getDisplayTotal", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;)Lcom/disney/wdpro/ma/orion/services/ea/models/response/Order;", "equals", "", "other", "hashCode", "", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Order {

    @Nullable
    private final String displaySubTotal;

    @Nullable
    private final String displayTaxDue;

    @Nullable
    private final String displayTotal;

    @Nullable
    private final String id;

    @Nullable
    private final Float subTotal;

    @Nullable
    private final Float taxDue;

    @Nullable
    private final Float total;

    public Order(@Nullable String str, @Nullable Float f, @Nullable String str2, @Nullable Float f2, @Nullable String str3, @Nullable Float f3, @Nullable String str4) {
        this.id = str;
        this.subTotal = f;
        this.displaySubTotal = str2;
        this.taxDue = f2;
        this.displayTaxDue = str3;
        this.total = f3;
        this.displayTotal = str4;
    }

    public static /* synthetic */ Order copy$default(Order order, String str, Float f, String str2, Float f2, String str3, Float f3, String str4, int i, Object obj) {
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
        Float f4 = f3;
        String str5 = str4;
        String str6 = str3;
        String str7 = str2;
        return order.copy(str, f, str7, f2, str6, f4, str5);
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

    @NotNull
    public final Order copy(@Nullable String id, @Nullable Float subTotal, @Nullable String displaySubTotal, @Nullable Float taxDue, @Nullable String displayTaxDue, @Nullable Float total, @Nullable String displayTotal) {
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
        return Intrinsics.areEqual(this.id, order.id) && Intrinsics.areEqual(this.subTotal, order.subTotal) && Intrinsics.areEqual(this.displaySubTotal, order.displaySubTotal) && Intrinsics.areEqual(this.taxDue, order.taxDue) && Intrinsics.areEqual(this.displayTaxDue, order.displayTaxDue) && Intrinsics.areEqual(this.total, order.total) && Intrinsics.areEqual(this.displayTotal, order.displayTotal);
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
        return iHashCode6 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Order(id=" + this.id + ", subTotal=" + this.subTotal + ", displaySubTotal=" + this.displaySubTotal + ", taxDue=" + this.taxDue + ", displayTaxDue=" + this.displayTaxDue + ", total=" + this.total + ", displayTotal=" + this.displayTotal + ")";
    }
}
