package com.disney.commerce.hkdlcommercelib.models.responses;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\f¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\bHÆ\u0003J\t\u0010\"\u001a\u00020\nHÆ\u0003J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0003J\u0011\u0010$\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\fHÆ\u0003Jg\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\fHÆ\u0001J\u0013\u0010&\u001a\u00020\n2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020)HÖ\u0001J\t\u0010*\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0019R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001b¨\u0006+"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/models/responses/OrderProductItem;", C4Constants.LogDomain.DEFAULT, "productType", C4Constants.LogDomain.DEFAULT, "productSubType", "itemName", "productCode", "unitPriceAdjustment", C4Constants.LogDomain.DEFAULT, "isOptional", C4Constants.LogDomain.DEFAULT, "itemOptionGroupList", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/models/responses/ItemOptionGroupList;", "poiDatas", "Lcom/disney/commerce/hkdlcommercelib/models/responses/OrderProductItemPoiDatas;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DZLjava/util/List;Ljava/util/List;)V", "getProductType", "()Ljava/lang/String;", "getProductSubType", "getItemName", "getProductCode", "getUnitPriceAdjustment", "()D", "()Z", "getItemOptionGroupList", "()Ljava/util/List;", "getPoiDatas", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class OrderProductItem {
    public static final int $stable = 8;
    private final boolean isOptional;
    private final String itemName;
    private final List<ItemOptionGroupList> itemOptionGroupList;
    private final List<OrderProductItemPoiDatas> poiDatas;
    private final String productCode;
    private final String productSubType;
    private final String productType;
    private final double unitPriceAdjustment;

    public OrderProductItem(String str, String str2, String str3, String str4, double d, boolean z, List<ItemOptionGroupList> list, List<OrderProductItemPoiDatas> list2) {
        Intrinsics.checkNotNullParameter(str, "productType");
        Intrinsics.checkNotNullParameter(str2, "productSubType");
        Intrinsics.checkNotNullParameter(str3, "itemName");
        Intrinsics.checkNotNullParameter(str4, "productCode");
        Intrinsics.checkNotNullParameter(list, "itemOptionGroupList");
        this.productType = str;
        this.productSubType = str2;
        this.itemName = str3;
        this.productCode = str4;
        this.unitPriceAdjustment = d;
        this.isOptional = z;
        this.itemOptionGroupList = list;
        this.poiDatas = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrderProductItem copy$default(OrderProductItem orderProductItem, String str, String str2, String str3, String str4, double d, boolean z, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orderProductItem.productType;
        }
        if ((i & 2) != 0) {
            str2 = orderProductItem.productSubType;
        }
        if ((i & 4) != 0) {
            str3 = orderProductItem.itemName;
        }
        if ((i & 8) != 0) {
            str4 = orderProductItem.productCode;
        }
        if ((i & 16) != 0) {
            d = orderProductItem.unitPriceAdjustment;
        }
        if ((i & 32) != 0) {
            z = orderProductItem.isOptional;
        }
        if ((i & 64) != 0) {
            list = orderProductItem.itemOptionGroupList;
        }
        if ((i & 128) != 0) {
            list2 = orderProductItem.poiDatas;
        }
        List list3 = list2;
        boolean z2 = z;
        double d2 = d;
        String str5 = str3;
        String str6 = str4;
        return orderProductItem.copy(str, str2, str5, str6, d2, z2, list, list3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getProductType() {
        return this.productType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getProductSubType() {
        return this.productSubType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getItemName() {
        return this.itemName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getProductCode() {
        return this.productCode;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final double getUnitPriceAdjustment() {
        return this.unitPriceAdjustment;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsOptional() {
        return this.isOptional;
    }

    public final List<ItemOptionGroupList> component7() {
        return this.itemOptionGroupList;
    }

    public final List<OrderProductItemPoiDatas> component8() {
        return this.poiDatas;
    }

    public final OrderProductItem copy(String productType, String productSubType, String itemName, String productCode, double unitPriceAdjustment, boolean isOptional, List<ItemOptionGroupList> itemOptionGroupList, List<OrderProductItemPoiDatas> poiDatas) {
        Intrinsics.checkNotNullParameter(productType, "productType");
        Intrinsics.checkNotNullParameter(productSubType, "productSubType");
        Intrinsics.checkNotNullParameter(itemName, "itemName");
        Intrinsics.checkNotNullParameter(productCode, "productCode");
        Intrinsics.checkNotNullParameter(itemOptionGroupList, "itemOptionGroupList");
        return new OrderProductItem(productType, productSubType, itemName, productCode, unitPriceAdjustment, isOptional, itemOptionGroupList, poiDatas);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrderProductItem)) {
            return false;
        }
        OrderProductItem orderProductItem = (OrderProductItem) other;
        return Intrinsics.areEqual(this.productType, orderProductItem.productType) && Intrinsics.areEqual(this.productSubType, orderProductItem.productSubType) && Intrinsics.areEqual(this.itemName, orderProductItem.itemName) && Intrinsics.areEqual(this.productCode, orderProductItem.productCode) && Double.compare(this.unitPriceAdjustment, orderProductItem.unitPriceAdjustment) == 0 && this.isOptional == orderProductItem.isOptional && Intrinsics.areEqual(this.itemOptionGroupList, orderProductItem.itemOptionGroupList) && Intrinsics.areEqual(this.poiDatas, orderProductItem.poiDatas);
    }

    public final String getItemName() {
        return this.itemName;
    }

    public final List<ItemOptionGroupList> getItemOptionGroupList() {
        return this.itemOptionGroupList;
    }

    public final List<OrderProductItemPoiDatas> getPoiDatas() {
        return this.poiDatas;
    }

    public final String getProductCode() {
        return this.productCode;
    }

    public final String getProductSubType() {
        return this.productSubType;
    }

    public final String getProductType() {
        return this.productType;
    }

    public final double getUnitPriceAdjustment() {
        return this.unitPriceAdjustment;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((this.productType.hashCode() * 31) + this.productSubType.hashCode()) * 31) + this.itemName.hashCode()) * 31) + this.productCode.hashCode()) * 31) + Double.hashCode(this.unitPriceAdjustment)) * 31) + Boolean.hashCode(this.isOptional)) * 31) + this.itemOptionGroupList.hashCode()) * 31;
        List<OrderProductItemPoiDatas> list = this.poiDatas;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public final boolean isOptional() {
        return this.isOptional;
    }

    public String toString() {
        return "OrderProductItem(productType=" + this.productType + ", productSubType=" + this.productSubType + ", itemName=" + this.itemName + ", productCode=" + this.productCode + ", unitPriceAdjustment=" + this.unitPriceAdjustment + ", isOptional=" + this.isOptional + ", itemOptionGroupList=" + this.itemOptionGroupList + ", poiDatas=" + this.poiDatas + ")";
    }
}
