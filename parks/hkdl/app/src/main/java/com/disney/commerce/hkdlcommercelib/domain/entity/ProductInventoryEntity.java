package com.disney.commerce.hkdlcommercelib.domain.entity;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.features.productdetail.model.POIInventory;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001a"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/domain/entity/ProductInventoryEntity;", C4Constants.LogDomain.DEFAULT, "productId", C4Constants.LogDomain.DEFAULT, "available", C4Constants.LogDomain.DEFAULT, "poiList", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/features/productdetail/model/POIInventory;", "<init>", "(Ljava/lang/String;ZLjava/util/List;)V", "getProductId", "()Ljava/lang/String;", "getAvailable", "()Z", "getPoiList", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class ProductInventoryEntity {
    public static final int $stable = 8;
    private final boolean available;
    private final List<POIInventory> poiList;
    private final String productId;

    public ProductInventoryEntity(String str, boolean z, List<POIInventory> list) {
        Intrinsics.checkNotNullParameter(str, "productId");
        Intrinsics.checkNotNullParameter(list, "poiList");
        this.productId = str;
        this.available = z;
        this.poiList = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProductInventoryEntity copy$default(ProductInventoryEntity productInventoryEntity, String str, boolean z, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = productInventoryEntity.productId;
        }
        if ((i & 2) != 0) {
            z = productInventoryEntity.available;
        }
        if ((i & 4) != 0) {
            list = productInventoryEntity.poiList;
        }
        return productInventoryEntity.copy(str, z, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getAvailable() {
        return this.available;
    }

    public final List<POIInventory> component3() {
        return this.poiList;
    }

    public final ProductInventoryEntity copy(String productId, boolean available, List<POIInventory> poiList) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(poiList, "poiList");
        return new ProductInventoryEntity(productId, available, poiList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductInventoryEntity)) {
            return false;
        }
        ProductInventoryEntity productInventoryEntity = (ProductInventoryEntity) other;
        return Intrinsics.areEqual(this.productId, productInventoryEntity.productId) && this.available == productInventoryEntity.available && Intrinsics.areEqual(this.poiList, productInventoryEntity.poiList);
    }

    public final boolean getAvailable() {
        return this.available;
    }

    public final List<POIInventory> getPoiList() {
        return this.poiList;
    }

    public final String getProductId() {
        return this.productId;
    }

    public int hashCode() {
        return (((this.productId.hashCode() * 31) + Boolean.hashCode(this.available)) * 31) + this.poiList.hashCode();
    }

    public String toString() {
        return "ProductInventoryEntity(productId=" + this.productId + ", available=" + this.available + ", poiList=" + this.poiList + ")";
    }

    public /* synthetic */ ProductInventoryEntity(String str, boolean z, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? false : z, (i & 4) != 0 ? CollectionsKt.emptyList() : list);
    }
}
