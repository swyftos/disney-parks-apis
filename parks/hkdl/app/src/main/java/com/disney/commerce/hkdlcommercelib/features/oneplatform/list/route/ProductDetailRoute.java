package com.disney.commerce.hkdlcommercelib.features.oneplatform.list.route;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.views.bases.route.IRoute;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J=\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\f¨\u0006\u001d"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/oneplatform/list/route/ProductDetailRoute;", "Lcom/disney/hkdlcore/views/bases/route/IRoute;", "productId", C4Constants.LogDomain.DEFAULT, "listingsId", "isDirectEntry", C4Constants.LogDomain.DEFAULT, "asRoot", "basketIds", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;)V", "getProductId", "()Ljava/lang/String;", "getListingsId", "()Z", "getAsRoot", "getBasketIds", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", C4Constants.LogDomain.DEFAULT, "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class ProductDetailRoute implements IRoute {
    public static final int $stable = 0;
    private final boolean asRoot;
    private final String basketIds;
    private final boolean isDirectEntry;
    private final String listingsId;
    private final String productId;

    public ProductDetailRoute(String str, String str2, boolean z, boolean z2, String str3) {
        Intrinsics.checkNotNullParameter(str, "productId");
        Intrinsics.checkNotNullParameter(str2, "listingsId");
        this.productId = str;
        this.listingsId = str2;
        this.isDirectEntry = z;
        this.asRoot = z2;
        this.basketIds = str3;
    }

    public static /* synthetic */ ProductDetailRoute copy$default(ProductDetailRoute productDetailRoute, String str, String str2, boolean z, boolean z2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = productDetailRoute.productId;
        }
        if ((i & 2) != 0) {
            str2 = productDetailRoute.listingsId;
        }
        if ((i & 4) != 0) {
            z = productDetailRoute.isDirectEntry;
        }
        if ((i & 8) != 0) {
            z2 = productDetailRoute.asRoot;
        }
        if ((i & 16) != 0) {
            str3 = productDetailRoute.basketIds;
        }
        String str4 = str3;
        boolean z3 = z;
        return productDetailRoute.copy(str, str2, z3, z2, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getListingsId() {
        return this.listingsId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsDirectEntry() {
        return this.isDirectEntry;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getAsRoot() {
        return this.asRoot;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getBasketIds() {
        return this.basketIds;
    }

    public final ProductDetailRoute copy(String productId, String listingsId, boolean isDirectEntry, boolean asRoot, String basketIds) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(listingsId, "listingsId");
        return new ProductDetailRoute(productId, listingsId, isDirectEntry, asRoot, basketIds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductDetailRoute)) {
            return false;
        }
        ProductDetailRoute productDetailRoute = (ProductDetailRoute) other;
        return Intrinsics.areEqual(this.productId, productDetailRoute.productId) && Intrinsics.areEqual(this.listingsId, productDetailRoute.listingsId) && this.isDirectEntry == productDetailRoute.isDirectEntry && this.asRoot == productDetailRoute.asRoot && Intrinsics.areEqual(this.basketIds, productDetailRoute.basketIds);
    }

    public final boolean getAsRoot() {
        return this.asRoot;
    }

    public final String getBasketIds() {
        return this.basketIds;
    }

    public final String getListingsId() {
        return this.listingsId;
    }

    public final String getProductId() {
        return this.productId;
    }

    public int hashCode() {
        int iHashCode = ((((((this.productId.hashCode() * 31) + this.listingsId.hashCode()) * 31) + Boolean.hashCode(this.isDirectEntry)) * 31) + Boolean.hashCode(this.asRoot)) * 31;
        String str = this.basketIds;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final boolean isDirectEntry() {
        return this.isDirectEntry;
    }

    public String toString() {
        return "ProductDetailRoute(productId=" + this.productId + ", listingsId=" + this.listingsId + ", isDirectEntry=" + this.isDirectEntry + ", asRoot=" + this.asRoot + ", basketIds=" + this.basketIds + ")";
    }

    public /* synthetic */ ProductDetailRoute(String str, String str2, boolean z, boolean z2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? true : z, (i & 8) != 0 ? false : z2, (i & 16) != 0 ? null : str3);
    }
}
