package com.disney.hkdlfulfillment.data.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.squareup.moshi.d;
import com.squareup.moshi.e;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@e(generateAdapter = true)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BS\u0012\u0014\b\u0001\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0010\b\u0001\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0007\u0012\b\b\u0001\u0010\b\u001a\u00020\t\u0012\u000e\b\u0001\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0007¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0004HÆ\u0003J\u0011\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\u001a\u001a\u00020\tHÆ\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0007HÆ\u0003JU\u0010\u001c\u001a\u00020\u00002\u0014\b\u0003\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00042\u0010\b\u0003\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00072\b\b\u0003\u0010\b\u001a\u00020\t2\u000e\b\u0003\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0007HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\tHÖ\u0001J\t\u0010!\u001a\u00020\u0004HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013¨\u0006\""}, d2 = {"Lcom/disney/hkdlfulfillment/data/model/MyExpOrderItem;", C4Constants.LogDomain.DEFAULT, "productName", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "thumbnailUrl", "fulfillmentLocations", C4Constants.LogDomain.DEFAULT, "quantity", C4Constants.LogDomain.DEFAULT, "myExpOrderItemList", "Lcom/disney/hkdlfulfillment/data/model/MyExpOrderItemListItem;", "<init>", "(Ljava/util/Map;Ljava/lang/String;Ljava/util/List;ILjava/util/List;)V", "getProductName", "()Ljava/util/Map;", "getThumbnailUrl", "()Ljava/lang/String;", "getFulfillmentLocations", "()Ljava/util/List;", "getQuantity", "()I", "getMyExpOrderItemList", "component1", "component2", "component3", "component4", "component5", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", "toString", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class MyExpOrderItem {
    public static final int $stable = 8;
    private final List<String> fulfillmentLocations;
    private final List<MyExpOrderItemListItem> myExpOrderItemList;
    private final Map<String, String> productName;
    private final int quantity;
    private final String thumbnailUrl;

    public MyExpOrderItem(@d(name = "productName") Map<String, String> map, @d(name = "thumbnailUrl") String str, @d(name = "fulfillmentLocations") List<String> list, @d(name = "quantity") int i, @d(name = "itemList") List<MyExpOrderItemListItem> list2) {
        Intrinsics.checkNotNullParameter(map, "productName");
        Intrinsics.checkNotNullParameter(str, "thumbnailUrl");
        Intrinsics.checkNotNullParameter(list2, "myExpOrderItemList");
        this.productName = map;
        this.thumbnailUrl = str;
        this.fulfillmentLocations = list;
        this.quantity = i;
        this.myExpOrderItemList = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MyExpOrderItem copy$default(MyExpOrderItem myExpOrderItem, Map map, String str, List list, int i, List list2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            map = myExpOrderItem.productName;
        }
        if ((i2 & 2) != 0) {
            str = myExpOrderItem.thumbnailUrl;
        }
        if ((i2 & 4) != 0) {
            list = myExpOrderItem.fulfillmentLocations;
        }
        if ((i2 & 8) != 0) {
            i = myExpOrderItem.quantity;
        }
        if ((i2 & 16) != 0) {
            list2 = myExpOrderItem.myExpOrderItemList;
        }
        List list3 = list2;
        List list4 = list;
        return myExpOrderItem.copy(map, str, list4, i, list3);
    }

    public final Map<String, String> component1() {
        return this.productName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getThumbnailUrl() {
        return this.thumbnailUrl;
    }

    public final List<String> component3() {
        return this.fulfillmentLocations;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getQuantity() {
        return this.quantity;
    }

    public final List<MyExpOrderItemListItem> component5() {
        return this.myExpOrderItemList;
    }

    public final MyExpOrderItem copy(@d(name = "productName") Map<String, String> productName, @d(name = "thumbnailUrl") String thumbnailUrl, @d(name = "fulfillmentLocations") List<String> fulfillmentLocations, @d(name = "quantity") int quantity, @d(name = "itemList") List<MyExpOrderItemListItem> myExpOrderItemList) {
        Intrinsics.checkNotNullParameter(productName, "productName");
        Intrinsics.checkNotNullParameter(thumbnailUrl, "thumbnailUrl");
        Intrinsics.checkNotNullParameter(myExpOrderItemList, "myExpOrderItemList");
        return new MyExpOrderItem(productName, thumbnailUrl, fulfillmentLocations, quantity, myExpOrderItemList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MyExpOrderItem)) {
            return false;
        }
        MyExpOrderItem myExpOrderItem = (MyExpOrderItem) other;
        return Intrinsics.areEqual(this.productName, myExpOrderItem.productName) && Intrinsics.areEqual(this.thumbnailUrl, myExpOrderItem.thumbnailUrl) && Intrinsics.areEqual(this.fulfillmentLocations, myExpOrderItem.fulfillmentLocations) && this.quantity == myExpOrderItem.quantity && Intrinsics.areEqual(this.myExpOrderItemList, myExpOrderItem.myExpOrderItemList);
    }

    public final List<String> getFulfillmentLocations() {
        return this.fulfillmentLocations;
    }

    public final List<MyExpOrderItemListItem> getMyExpOrderItemList() {
        return this.myExpOrderItemList;
    }

    public final Map<String, String> getProductName() {
        return this.productName;
    }

    public final int getQuantity() {
        return this.quantity;
    }

    public final String getThumbnailUrl() {
        return this.thumbnailUrl;
    }

    public int hashCode() {
        int iHashCode = ((this.productName.hashCode() * 31) + this.thumbnailUrl.hashCode()) * 31;
        List<String> list = this.fulfillmentLocations;
        return ((((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + Integer.hashCode(this.quantity)) * 31) + this.myExpOrderItemList.hashCode();
    }

    public String toString() {
        return "MyExpOrderItem(productName=" + this.productName + ", thumbnailUrl=" + this.thumbnailUrl + ", fulfillmentLocations=" + this.fulfillmentLocations + ", quantity=" + this.quantity + ", myExpOrderItemList=" + this.myExpOrderItemList + ")";
    }
}
