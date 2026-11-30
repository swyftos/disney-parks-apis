package com.disney.wdpro.sag.checkout.model;

import com.disney.wdpro.recommender.ui.itinerary.ItinerarySummaryParkAdapter;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.metadata.util.ServicesConstants;
import com.disney.wdpro.sag.data.service.model.CartItemWithDiscounts;
import com.disney.wdpro.sag.data.service.model.Prop65Warning;
import com.disney.wdpro.sag.deeplink.ScanAndGoDeepLinks;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001Bo\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\u0006\u0010\u000e\u001a\u00020\u0005\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\t¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010(\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\t\u0010)\u001a\u00020\u0005HÆ\u0003J\t\u0010*\u001a\u00020\u0005HÆ\u0003J\t\u0010+\u001a\u00020\u0005HÆ\u0003J\t\u0010,\u001a\u00020\u0005HÆ\u0003J\t\u0010-\u001a\u00020\u0010HÆ\u0003J\u000f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00120\tHÆ\u0003J\u0085\u0001\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00102\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\tHÆ\u0001J\u0013\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00103\u001a\u00020\u0010HÖ\u0001J\t\u00104\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0018R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0018R\u0011\u0010\r\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0018R\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0018R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\t¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001c¨\u00065"}, d2 = {"Lcom/disney/wdpro/sag/checkout/model/CheckoutItem;", "", ServicesConstants.NAME, "", "cost", "", ScanAndGoDeepLinks.DEEP_LINK_SKU_PARAM_KEY, "image", "discounts", "", "Lcom/disney/wdpro/sag/data/service/model/CartItemWithDiscounts$DiscountResponse;", "originalTotal", "originalUnitCost", "unitCost", "total", "quantity", "", "prop65Warnings", "Lcom/disney/wdpro/sag/data/service/model/Prop65Warning;", "<init>", "(Ljava/lang/String;FLjava/lang/String;Ljava/lang/String;Ljava/util/List;FFFFILjava/util/List;)V", "getName", "()Ljava/lang/String;", "getCost", "()F", "getSku", "getImage", "getDiscounts", "()Ljava/util/List;", "getOriginalTotal", "getOriginalUnitCost", "getUnitCost", "getTotal", "getQuantity", "()I", "getProp65Warnings", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "", "other", "hashCode", "toString", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class CheckoutItem {
    public static final int $stable = 8;
    private final float cost;

    @NotNull
    private final List<CartItemWithDiscounts.DiscountResponse> discounts;

    @Nullable
    private final String image;

    @NotNull
    private final String name;
    private final float originalTotal;
    private final float originalUnitCost;

    @NotNull
    private final List<Prop65Warning> prop65Warnings;
    private final int quantity;

    @NotNull
    private final String sku;
    private final float total;
    private final float unitCost;

    public CheckoutItem(@NotNull String str, float f, @NotNull String str2, @Nullable String str3, @NotNull List<CartItemWithDiscounts.DiscountResponse> list, float f2, float f3, float f4, float f5, int i, @NotNull List<Prop65Warning> list2) {
        Intrinsics.checkNotNullParameter(str, ServicesConstants.NAME);
        Intrinsics.checkNotNullParameter(str2, ScanAndGoDeepLinks.DEEP_LINK_SKU_PARAM_KEY);
        Intrinsics.checkNotNullParameter(list, "discounts");
        Intrinsics.checkNotNullParameter(list2, "prop65Warnings");
        this.name = str;
        this.cost = f;
        this.sku = str2;
        this.image = str3;
        this.discounts = list;
        this.originalTotal = f2;
        this.originalUnitCost = f3;
        this.unitCost = f4;
        this.total = f5;
        this.quantity = i;
        this.prop65Warnings = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CheckoutItem copy$default(CheckoutItem checkoutItem, String str, float f, String str2, String str3, List list, float f2, float f3, float f4, float f5, int i, List list2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = checkoutItem.name;
        }
        if ((i2 & 2) != 0) {
            f = checkoutItem.cost;
        }
        if ((i2 & 4) != 0) {
            str2 = checkoutItem.sku;
        }
        if ((i2 & 8) != 0) {
            str3 = checkoutItem.image;
        }
        if ((i2 & 16) != 0) {
            list = checkoutItem.discounts;
        }
        if ((i2 & 32) != 0) {
            f2 = checkoutItem.originalTotal;
        }
        if ((i2 & 64) != 0) {
            f3 = checkoutItem.originalUnitCost;
        }
        if ((i2 & 128) != 0) {
            f4 = checkoutItem.unitCost;
        }
        if ((i2 & 256) != 0) {
            f5 = checkoutItem.total;
        }
        if ((i2 & 512) != 0) {
            i = checkoutItem.quantity;
        }
        if ((i2 & ItinerarySummaryParkAdapter.ITINERARY_SUMMARY_PARK_VIEW_TYPE) != 0) {
            list2 = checkoutItem.prop65Warnings;
        }
        int i3 = i;
        List list3 = list2;
        float f6 = f4;
        float f7 = f5;
        float f8 = f2;
        float f9 = f3;
        List list4 = list;
        String str4 = str2;
        return checkoutItem.copy(str, f, str4, str3, list4, f8, f9, f6, f7, i3, list3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getQuantity() {
        return this.quantity;
    }

    @NotNull
    public final List<Prop65Warning> component11() {
        return this.prop65Warnings;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getCost() {
        return this.cost;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSku() {
        return this.sku;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getImage() {
        return this.image;
    }

    @NotNull
    public final List<CartItemWithDiscounts.DiscountResponse> component5() {
        return this.discounts;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final float getOriginalTotal() {
        return this.originalTotal;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final float getOriginalUnitCost() {
        return this.originalUnitCost;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final float getUnitCost() {
        return this.unitCost;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final float getTotal() {
        return this.total;
    }

    @NotNull
    public final CheckoutItem copy(@NotNull String name, float cost, @NotNull String sku, @Nullable String image, @NotNull List<CartItemWithDiscounts.DiscountResponse> discounts, float originalTotal, float originalUnitCost, float unitCost, float total, int quantity, @NotNull List<Prop65Warning> prop65Warnings) {
        Intrinsics.checkNotNullParameter(name, ServicesConstants.NAME);
        Intrinsics.checkNotNullParameter(sku, ScanAndGoDeepLinks.DEEP_LINK_SKU_PARAM_KEY);
        Intrinsics.checkNotNullParameter(discounts, "discounts");
        Intrinsics.checkNotNullParameter(prop65Warnings, "prop65Warnings");
        return new CheckoutItem(name, cost, sku, image, discounts, originalTotal, originalUnitCost, unitCost, total, quantity, prop65Warnings);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckoutItem)) {
            return false;
        }
        CheckoutItem checkoutItem = (CheckoutItem) other;
        return Intrinsics.areEqual(this.name, checkoutItem.name) && Float.compare(this.cost, checkoutItem.cost) == 0 && Intrinsics.areEqual(this.sku, checkoutItem.sku) && Intrinsics.areEqual(this.image, checkoutItem.image) && Intrinsics.areEqual(this.discounts, checkoutItem.discounts) && Float.compare(this.originalTotal, checkoutItem.originalTotal) == 0 && Float.compare(this.originalUnitCost, checkoutItem.originalUnitCost) == 0 && Float.compare(this.unitCost, checkoutItem.unitCost) == 0 && Float.compare(this.total, checkoutItem.total) == 0 && this.quantity == checkoutItem.quantity && Intrinsics.areEqual(this.prop65Warnings, checkoutItem.prop65Warnings);
    }

    public final float getCost() {
        return this.cost;
    }

    @NotNull
    public final List<CartItemWithDiscounts.DiscountResponse> getDiscounts() {
        return this.discounts;
    }

    @Nullable
    public final String getImage() {
        return this.image;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final float getOriginalTotal() {
        return this.originalTotal;
    }

    public final float getOriginalUnitCost() {
        return this.originalUnitCost;
    }

    @NotNull
    public final List<Prop65Warning> getProp65Warnings() {
        return this.prop65Warnings;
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
        int iHashCode = ((((this.name.hashCode() * 31) + Float.hashCode(this.cost)) * 31) + this.sku.hashCode()) * 31;
        String str = this.image;
        return ((((((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.discounts.hashCode()) * 31) + Float.hashCode(this.originalTotal)) * 31) + Float.hashCode(this.originalUnitCost)) * 31) + Float.hashCode(this.unitCost)) * 31) + Float.hashCode(this.total)) * 31) + Integer.hashCode(this.quantity)) * 31) + this.prop65Warnings.hashCode();
    }

    @NotNull
    public String toString() {
        return "CheckoutItem(name=" + this.name + ", cost=" + this.cost + ", sku=" + this.sku + ", image=" + this.image + ", discounts=" + this.discounts + ", originalTotal=" + this.originalTotal + ", originalUnitCost=" + this.originalUnitCost + ", unitCost=" + this.unitCost + ", total=" + this.total + ", quantity=" + this.quantity + ", prop65Warnings=" + this.prop65Warnings + ")";
    }

    public /* synthetic */ CheckoutItem(String str, float f, String str2, String str3, List list, float f2, float f3, float f4, float f5, int i, List list2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, f, str2, str3, list, f2, f3, f4, f5, i, (i2 & ItinerarySummaryParkAdapter.ITINERARY_SUMMARY_PARK_VIEW_TYPE) != 0 ? CollectionsKt.emptyList() : list2);
    }
}
