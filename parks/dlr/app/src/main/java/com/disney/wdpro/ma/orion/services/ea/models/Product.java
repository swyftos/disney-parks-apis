package com.disney.wdpro.ma.orion.services.ea.models;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001d\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J\u0010\u0010!\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0017J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010#\u001a\u00020\fHÆ\u0003J\t\u0010$\u001a\u00020\fHÆ\u0003Jh\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\fHÆ\u0001¢\u0006\u0002\u0010&J\u0013\u0010'\u001a\u00020\f2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020*HÖ\u0001J\t\u0010+\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\r\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001b¨\u0006,"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/Product;", "", "productId", "", "productDisplayName", "productContentId", "parkIds", "", "pricePer", "", "displayPricePer", "available", "", "selected", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Float;Ljava/lang/String;ZZ)V", "getProductId", "()Ljava/lang/String;", "getProductDisplayName", "getProductContentId", "getParkIds", "()Ljava/util/List;", "getPricePer", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getDisplayPricePer", "getAvailable", "()Z", "getSelected", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Float;Ljava/lang/String;ZZ)Lcom/disney/wdpro/ma/orion/services/ea/models/Product;", "equals", "other", "hashCode", "", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Product {
    private final boolean available;

    @Nullable
    private final String displayPricePer;

    @NotNull
    private final List<String> parkIds;

    @Nullable
    private final Float pricePer;

    @NotNull
    private final String productContentId;

    @NotNull
    private final String productDisplayName;

    @NotNull
    private final String productId;
    private final boolean selected;

    public Product(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull List<String> list, @Nullable Float f, @Nullable String str4, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(str, "productId");
        Intrinsics.checkNotNullParameter(str2, "productDisplayName");
        Intrinsics.checkNotNullParameter(str3, "productContentId");
        Intrinsics.checkNotNullParameter(list, "parkIds");
        this.productId = str;
        this.productDisplayName = str2;
        this.productContentId = str3;
        this.parkIds = list;
        this.pricePer = f;
        this.displayPricePer = str4;
        this.available = z;
        this.selected = z2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Product copy$default(Product product, String str, String str2, String str3, List list, Float f, String str4, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = product.productId;
        }
        if ((i & 2) != 0) {
            str2 = product.productDisplayName;
        }
        if ((i & 4) != 0) {
            str3 = product.productContentId;
        }
        if ((i & 8) != 0) {
            list = product.parkIds;
        }
        if ((i & 16) != 0) {
            f = product.pricePer;
        }
        if ((i & 32) != 0) {
            str4 = product.displayPricePer;
        }
        if ((i & 64) != 0) {
            z = product.available;
        }
        if ((i & 128) != 0) {
            z2 = product.selected;
        }
        boolean z3 = z;
        boolean z4 = z2;
        Float f2 = f;
        String str5 = str4;
        return product.copy(str, str2, str3, list, f2, str5, z3, z4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getProductDisplayName() {
        return this.productDisplayName;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getProductContentId() {
        return this.productContentId;
    }

    @NotNull
    public final List<String> component4() {
        return this.parkIds;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Float getPricePer() {
        return this.pricePer;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getDisplayPricePer() {
        return this.displayPricePer;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getAvailable() {
        return this.available;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getSelected() {
        return this.selected;
    }

    @NotNull
    public final Product copy(@NotNull String productId, @NotNull String productDisplayName, @NotNull String productContentId, @NotNull List<String> parkIds, @Nullable Float pricePer, @Nullable String displayPricePer, boolean available, boolean selected) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(productDisplayName, "productDisplayName");
        Intrinsics.checkNotNullParameter(productContentId, "productContentId");
        Intrinsics.checkNotNullParameter(parkIds, "parkIds");
        return new Product(productId, productDisplayName, productContentId, parkIds, pricePer, displayPricePer, available, selected);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Product)) {
            return false;
        }
        Product product = (Product) other;
        return Intrinsics.areEqual(this.productId, product.productId) && Intrinsics.areEqual(this.productDisplayName, product.productDisplayName) && Intrinsics.areEqual(this.productContentId, product.productContentId) && Intrinsics.areEqual(this.parkIds, product.parkIds) && Intrinsics.areEqual(this.pricePer, product.pricePer) && Intrinsics.areEqual(this.displayPricePer, product.displayPricePer) && this.available == product.available && this.selected == product.selected;
    }

    public final boolean getAvailable() {
        return this.available;
    }

    @Nullable
    public final String getDisplayPricePer() {
        return this.displayPricePer;
    }

    @NotNull
    public final List<String> getParkIds() {
        return this.parkIds;
    }

    @Nullable
    public final Float getPricePer() {
        return this.pricePer;
    }

    @NotNull
    public final String getProductContentId() {
        return this.productContentId;
    }

    @NotNull
    public final String getProductDisplayName() {
        return this.productDisplayName;
    }

    @NotNull
    public final String getProductId() {
        return this.productId;
    }

    public final boolean getSelected() {
        return this.selected;
    }

    public int hashCode() {
        int iHashCode = ((((((this.productId.hashCode() * 31) + this.productDisplayName.hashCode()) * 31) + this.productContentId.hashCode()) * 31) + this.parkIds.hashCode()) * 31;
        Float f = this.pricePer;
        int iHashCode2 = (iHashCode + (f == null ? 0 : f.hashCode())) * 31;
        String str = this.displayPricePer;
        return ((((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + Boolean.hashCode(this.available)) * 31) + Boolean.hashCode(this.selected);
    }

    @NotNull
    public String toString() {
        return "Product(productId=" + this.productId + ", productDisplayName=" + this.productDisplayName + ", productContentId=" + this.productContentId + ", parkIds=" + this.parkIds + ", pricePer=" + this.pricePer + ", displayPricePer=" + this.displayPricePer + ", available=" + this.available + ", selected=" + this.selected + ")";
    }
}
