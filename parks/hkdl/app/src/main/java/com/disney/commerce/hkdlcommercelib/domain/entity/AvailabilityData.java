package com.disney.commerce.hkdlcommercelib.domain.entity;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\u0005HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\n0\u0005HÆ\u0003JC\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010¨\u0006\u001e"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/domain/entity/AvailabilityData;", C4Constants.LogDomain.DEFAULT, "status", C4Constants.LogDomain.DEFAULT, "products", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/domain/entity/AvailabilityProduct;", "items", "Lcom/disney/commerce/hkdlcommercelib/domain/entity/AvailabilityItem;", "itemOptionGroups", "Lcom/disney/commerce/hkdlcommercelib/domain/entity/AvailabilityItemOptionGroup;", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getStatus", "()Ljava/lang/String;", "getProducts", "()Ljava/util/List;", "getItems", "getItemOptionGroups", "component1", "component2", "component3", "component4", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class AvailabilityData {
    public static final int $stable = 8;
    private final List<AvailabilityItemOptionGroup> itemOptionGroups;
    private final List<AvailabilityItem> items;
    private final List<AvailabilityProduct> products;
    private final String status;

    public AvailabilityData(String str, List<AvailabilityProduct> list, List<AvailabilityItem> list2, List<AvailabilityItemOptionGroup> list3) {
        Intrinsics.checkNotNullParameter(str, "status");
        Intrinsics.checkNotNullParameter(list, "products");
        Intrinsics.checkNotNullParameter(list2, "items");
        Intrinsics.checkNotNullParameter(list3, "itemOptionGroups");
        this.status = str;
        this.products = list;
        this.items = list2;
        this.itemOptionGroups = list3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AvailabilityData copy$default(AvailabilityData availabilityData, String str, List list, List list2, List list3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = availabilityData.status;
        }
        if ((i & 2) != 0) {
            list = availabilityData.products;
        }
        if ((i & 4) != 0) {
            list2 = availabilityData.items;
        }
        if ((i & 8) != 0) {
            list3 = availabilityData.itemOptionGroups;
        }
        return availabilityData.copy(str, list, list2, list3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    public final List<AvailabilityProduct> component2() {
        return this.products;
    }

    public final List<AvailabilityItem> component3() {
        return this.items;
    }

    public final List<AvailabilityItemOptionGroup> component4() {
        return this.itemOptionGroups;
    }

    public final AvailabilityData copy(String status, List<AvailabilityProduct> products, List<AvailabilityItem> items, List<AvailabilityItemOptionGroup> itemOptionGroups) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(products, "products");
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(itemOptionGroups, "itemOptionGroups");
        return new AvailabilityData(status, products, items, itemOptionGroups);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AvailabilityData)) {
            return false;
        }
        AvailabilityData availabilityData = (AvailabilityData) other;
        return Intrinsics.areEqual(this.status, availabilityData.status) && Intrinsics.areEqual(this.products, availabilityData.products) && Intrinsics.areEqual(this.items, availabilityData.items) && Intrinsics.areEqual(this.itemOptionGroups, availabilityData.itemOptionGroups);
    }

    public final List<AvailabilityItemOptionGroup> getItemOptionGroups() {
        return this.itemOptionGroups;
    }

    public final List<AvailabilityItem> getItems() {
        return this.items;
    }

    public final List<AvailabilityProduct> getProducts() {
        return this.products;
    }

    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        return (((((this.status.hashCode() * 31) + this.products.hashCode()) * 31) + this.items.hashCode()) * 31) + this.itemOptionGroups.hashCode();
    }

    public String toString() {
        return "AvailabilityData(status=" + this.status + ", products=" + this.products + ", items=" + this.items + ", itemOptionGroups=" + this.itemOptionGroups + ")";
    }
}
