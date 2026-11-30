package com.disney.wdpro.photopass.services.model.titus;

import com.disney.wdpro.photopass.services.utils.PhotoPassConstants;
import com.google.ar.core.ImageMetadata;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\n¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\bHÆ\u0003J\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003J\u0011\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\nHÆ\u0003JS\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\nHÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018¨\u0006'"}, d2 = {"Lcom/disney/wdpro/photopass/services/model/titus/TitusItem;", "", "orderItemId", "", PhotoPassConstants.COMMERCE_PRODUCT_PATH, "Lcom/disney/wdpro/photopass/services/model/titus/TitusItemProduct;", "productDate", "pricing", "Lcom/disney/wdpro/photopass/services/model/titus/TitusPricing;", "guests", "", "Lcom/disney/wdpro/photopass/services/model/titus/TitusGuest;", "entitlements", "Lcom/disney/wdpro/photopass/services/model/titus/TitusEntitlement;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/photopass/services/model/titus/TitusItemProduct;Ljava/lang/String;Lcom/disney/wdpro/photopass/services/model/titus/TitusPricing;Ljava/util/List;Ljava/util/List;)V", "getOrderItemId", "()Ljava/lang/String;", "getProduct", "()Lcom/disney/wdpro/photopass/services/model/titus/TitusItemProduct;", "getProductDate", "getPricing", "()Lcom/disney/wdpro/photopass/services/model/titus/TitusPricing;", "getGuests", "()Ljava/util/List;", "getEntitlements", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class TitusItem {

    @Nullable
    private final List<TitusEntitlement> entitlements;

    @NotNull
    private final List<TitusGuest> guests;

    @NotNull
    private final String orderItemId;

    @NotNull
    private final TitusPricing pricing;

    @NotNull
    private final TitusItemProduct product;

    @NotNull
    private final String productDate;

    public TitusItem(@NotNull String str, @NotNull TitusItemProduct titusItemProduct, @NotNull String str2, @NotNull TitusPricing titusPricing, @NotNull List<TitusGuest> list, @Nullable List<TitusEntitlement> list2) {
        Intrinsics.checkNotNullParameter(str, "orderItemId");
        Intrinsics.checkNotNullParameter(titusItemProduct, PhotoPassConstants.COMMERCE_PRODUCT_PATH);
        Intrinsics.checkNotNullParameter(str2, "productDate");
        Intrinsics.checkNotNullParameter(titusPricing, "pricing");
        Intrinsics.checkNotNullParameter(list, "guests");
        this.orderItemId = str;
        this.product = titusItemProduct;
        this.productDate = str2;
        this.pricing = titusPricing;
        this.guests = list;
        this.entitlements = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TitusItem copy$default(TitusItem titusItem, String str, TitusItemProduct titusItemProduct, String str2, TitusPricing titusPricing, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = titusItem.orderItemId;
        }
        if ((i & 2) != 0) {
            titusItemProduct = titusItem.product;
        }
        if ((i & 4) != 0) {
            str2 = titusItem.productDate;
        }
        if ((i & 8) != 0) {
            titusPricing = titusItem.pricing;
        }
        if ((i & 16) != 0) {
            list = titusItem.guests;
        }
        if ((i & 32) != 0) {
            list2 = titusItem.entitlements;
        }
        List list3 = list;
        List list4 = list2;
        return titusItem.copy(str, titusItemProduct, str2, titusPricing, list3, list4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOrderItemId() {
        return this.orderItemId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TitusItemProduct getProduct() {
        return this.product;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getProductDate() {
        return this.productDate;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final TitusPricing getPricing() {
        return this.pricing;
    }

    @NotNull
    public final List<TitusGuest> component5() {
        return this.guests;
    }

    @Nullable
    public final List<TitusEntitlement> component6() {
        return this.entitlements;
    }

    @NotNull
    public final TitusItem copy(@NotNull String orderItemId, @NotNull TitusItemProduct product, @NotNull String productDate, @NotNull TitusPricing pricing, @NotNull List<TitusGuest> guests, @Nullable List<TitusEntitlement> entitlements) {
        Intrinsics.checkNotNullParameter(orderItemId, "orderItemId");
        Intrinsics.checkNotNullParameter(product, PhotoPassConstants.COMMERCE_PRODUCT_PATH);
        Intrinsics.checkNotNullParameter(productDate, "productDate");
        Intrinsics.checkNotNullParameter(pricing, "pricing");
        Intrinsics.checkNotNullParameter(guests, "guests");
        return new TitusItem(orderItemId, product, productDate, pricing, guests, entitlements);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TitusItem)) {
            return false;
        }
        TitusItem titusItem = (TitusItem) other;
        return Intrinsics.areEqual(this.orderItemId, titusItem.orderItemId) && Intrinsics.areEqual(this.product, titusItem.product) && Intrinsics.areEqual(this.productDate, titusItem.productDate) && Intrinsics.areEqual(this.pricing, titusItem.pricing) && Intrinsics.areEqual(this.guests, titusItem.guests) && Intrinsics.areEqual(this.entitlements, titusItem.entitlements);
    }

    @Nullable
    public final List<TitusEntitlement> getEntitlements() {
        return this.entitlements;
    }

    @NotNull
    public final List<TitusGuest> getGuests() {
        return this.guests;
    }

    @NotNull
    public final String getOrderItemId() {
        return this.orderItemId;
    }

    @NotNull
    public final TitusPricing getPricing() {
        return this.pricing;
    }

    @NotNull
    public final TitusItemProduct getProduct() {
        return this.product;
    }

    @NotNull
    public final String getProductDate() {
        return this.productDate;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.orderItemId.hashCode() * 31) + this.product.hashCode()) * 31) + this.productDate.hashCode()) * 31) + this.pricing.hashCode()) * 31) + this.guests.hashCode()) * 31;
        List<TitusEntitlement> list = this.entitlements;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    @NotNull
    public String toString() {
        return "TitusItem(orderItemId=" + this.orderItemId + ", product=" + this.product + ", productDate=" + this.productDate + ", pricing=" + this.pricing + ", guests=" + this.guests + ", entitlements=" + this.entitlements + ")";
    }
}
