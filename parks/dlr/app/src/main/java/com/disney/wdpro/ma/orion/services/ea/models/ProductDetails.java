package com.disney.wdpro.ma.orion.services.ea.models;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/ProductDetails;", "", "pricePer", "", "displayPricePer", "", "totalPrice", "displayTotalPrice", "<init>", "(FLjava/lang/String;FLjava/lang/String;)V", "getPricePer", "()F", "getDisplayPricePer", "()Ljava/lang/String;", "getTotalPrice", "getDisplayTotalPrice", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ProductDetails {

    @NotNull
    private final String displayPricePer;

    @NotNull
    private final String displayTotalPrice;
    private final float pricePer;
    private final float totalPrice;

    public ProductDetails(float f, @NotNull String str, float f2, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "displayPricePer");
        Intrinsics.checkNotNullParameter(str2, "displayTotalPrice");
        this.pricePer = f;
        this.displayPricePer = str;
        this.totalPrice = f2;
        this.displayTotalPrice = str2;
    }

    public static /* synthetic */ ProductDetails copy$default(ProductDetails productDetails, float f, String str, float f2, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            f = productDetails.pricePer;
        }
        if ((i & 2) != 0) {
            str = productDetails.displayPricePer;
        }
        if ((i & 4) != 0) {
            f2 = productDetails.totalPrice;
        }
        if ((i & 8) != 0) {
            str2 = productDetails.displayTotalPrice;
        }
        return productDetails.copy(f, str, f2, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final float getPricePer() {
        return this.pricePer;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDisplayPricePer() {
        return this.displayPricePer;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getTotalPrice() {
        return this.totalPrice;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDisplayTotalPrice() {
        return this.displayTotalPrice;
    }

    @NotNull
    public final ProductDetails copy(float pricePer, @NotNull String displayPricePer, float totalPrice, @NotNull String displayTotalPrice) {
        Intrinsics.checkNotNullParameter(displayPricePer, "displayPricePer");
        Intrinsics.checkNotNullParameter(displayTotalPrice, "displayTotalPrice");
        return new ProductDetails(pricePer, displayPricePer, totalPrice, displayTotalPrice);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductDetails)) {
            return false;
        }
        ProductDetails productDetails = (ProductDetails) other;
        return Float.compare(this.pricePer, productDetails.pricePer) == 0 && Intrinsics.areEqual(this.displayPricePer, productDetails.displayPricePer) && Float.compare(this.totalPrice, productDetails.totalPrice) == 0 && Intrinsics.areEqual(this.displayTotalPrice, productDetails.displayTotalPrice);
    }

    @NotNull
    public final String getDisplayPricePer() {
        return this.displayPricePer;
    }

    @NotNull
    public final String getDisplayTotalPrice() {
        return this.displayTotalPrice;
    }

    public final float getPricePer() {
        return this.pricePer;
    }

    public final float getTotalPrice() {
        return this.totalPrice;
    }

    public int hashCode() {
        return (((((Float.hashCode(this.pricePer) * 31) + this.displayPricePer.hashCode()) * 31) + Float.hashCode(this.totalPrice)) * 31) + this.displayTotalPrice.hashCode();
    }

    @NotNull
    public String toString() {
        return "ProductDetails(pricePer=" + this.pricePer + ", displayPricePer=" + this.displayPricePer + ", totalPrice=" + this.totalPrice + ", displayTotalPrice=" + this.displayTotalPrice + ")";
    }
}
