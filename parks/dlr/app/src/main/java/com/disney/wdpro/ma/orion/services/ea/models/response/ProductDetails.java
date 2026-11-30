package com.disney.wdpro.ma.orion.services.ea.models.response;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J>\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u000f\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000e¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/ProductDetails;", "", "pricePer", "", "displayPricePer", "", "totalPrice", "displayTotalPrice", "<init>", "(Ljava/lang/Float;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;)V", "getPricePer", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getDisplayPricePer", "()Ljava/lang/String;", "getTotalPrice", "getDisplayTotalPrice", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Float;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;)Lcom/disney/wdpro/ma/orion/services/ea/models/response/ProductDetails;", "equals", "", "other", "hashCode", "", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ProductDetails {

    @Nullable
    private final String displayPricePer;

    @Nullable
    private final String displayTotalPrice;

    @Nullable
    private final Float pricePer;

    @Nullable
    private final Float totalPrice;

    public ProductDetails(@Nullable Float f, @Nullable String str, @Nullable Float f2, @Nullable String str2) {
        this.pricePer = f;
        this.displayPricePer = str;
        this.totalPrice = f2;
        this.displayTotalPrice = str2;
    }

    public static /* synthetic */ ProductDetails copy$default(ProductDetails productDetails, Float f, String str, Float f2, String str2, int i, Object obj) {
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

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Float getPricePer() {
        return this.pricePer;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDisplayPricePer() {
        return this.displayPricePer;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Float getTotalPrice() {
        return this.totalPrice;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDisplayTotalPrice() {
        return this.displayTotalPrice;
    }

    @NotNull
    public final ProductDetails copy(@Nullable Float pricePer, @Nullable String displayPricePer, @Nullable Float totalPrice, @Nullable String displayTotalPrice) {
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
        return Intrinsics.areEqual(this.pricePer, productDetails.pricePer) && Intrinsics.areEqual(this.displayPricePer, productDetails.displayPricePer) && Intrinsics.areEqual(this.totalPrice, productDetails.totalPrice) && Intrinsics.areEqual(this.displayTotalPrice, productDetails.displayTotalPrice);
    }

    @Nullable
    public final String getDisplayPricePer() {
        return this.displayPricePer;
    }

    @Nullable
    public final String getDisplayTotalPrice() {
        return this.displayTotalPrice;
    }

    @Nullable
    public final Float getPricePer() {
        return this.pricePer;
    }

    @Nullable
    public final Float getTotalPrice() {
        return this.totalPrice;
    }

    public int hashCode() {
        Float f = this.pricePer;
        int iHashCode = (f == null ? 0 : f.hashCode()) * 31;
        String str = this.displayPricePer;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Float f2 = this.totalPrice;
        int iHashCode3 = (iHashCode2 + (f2 == null ? 0 : f2.hashCode())) * 31;
        String str2 = this.displayTotalPrice;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ProductDetails(pricePer=" + this.pricePer + ", displayPricePer=" + this.displayPricePer + ", totalPrice=" + this.totalPrice + ", displayTotalPrice=" + this.displayTotalPrice + ")";
    }
}
