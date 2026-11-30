package com.disney.wdpro.sag.data.datasource.database.orders;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.metadata.util.ServicesConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/orders/OrderItemDiscount;", "", ServicesConstants.NAME, "", "shortDescription", "discountValue", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;F)V", "getName", "()Ljava/lang/String;", "getShortDescription", "getDiscountValue", "()F", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class OrderItemDiscount {
    public static final int $stable = 0;
    private final float discountValue;

    @NotNull
    private final String name;

    @NotNull
    private final String shortDescription;

    public OrderItemDiscount(@NotNull String str, @NotNull String str2, float f) {
        Intrinsics.checkNotNullParameter(str, ServicesConstants.NAME);
        Intrinsics.checkNotNullParameter(str2, "shortDescription");
        this.name = str;
        this.shortDescription = str2;
        this.discountValue = f;
    }

    public static /* synthetic */ OrderItemDiscount copy$default(OrderItemDiscount orderItemDiscount, String str, String str2, float f, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orderItemDiscount.name;
        }
        if ((i & 2) != 0) {
            str2 = orderItemDiscount.shortDescription;
        }
        if ((i & 4) != 0) {
            f = orderItemDiscount.discountValue;
        }
        return orderItemDiscount.copy(str, str2, f);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getShortDescription() {
        return this.shortDescription;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getDiscountValue() {
        return this.discountValue;
    }

    @NotNull
    public final OrderItemDiscount copy(@NotNull String name, @NotNull String shortDescription, float discountValue) {
        Intrinsics.checkNotNullParameter(name, ServicesConstants.NAME);
        Intrinsics.checkNotNullParameter(shortDescription, "shortDescription");
        return new OrderItemDiscount(name, shortDescription, discountValue);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrderItemDiscount)) {
            return false;
        }
        OrderItemDiscount orderItemDiscount = (OrderItemDiscount) other;
        return Intrinsics.areEqual(this.name, orderItemDiscount.name) && Intrinsics.areEqual(this.shortDescription, orderItemDiscount.shortDescription) && Float.compare(this.discountValue, orderItemDiscount.discountValue) == 0;
    }

    public final float getDiscountValue() {
        return this.discountValue;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final String getShortDescription() {
        return this.shortDescription;
    }

    public int hashCode() {
        return (((this.name.hashCode() * 31) + this.shortDescription.hashCode()) * 31) + Float.hashCode(this.discountValue);
    }

    @NotNull
    public String toString() {
        return "OrderItemDiscount(name=" + this.name + ", shortDescription=" + this.shortDescription + ", discountValue=" + this.discountValue + ")";
    }
}
