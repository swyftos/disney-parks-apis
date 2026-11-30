package com.disney.hkdlfulfillment.data.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.squareup.moshi.d;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001Be\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007\u0012\b\b\u0001\u0010\n\u001a\u00020\t\u0012\u000e\b\u0001\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0010\b\u0001\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u000b¢\u0006\u0004\b\u0010\u0010\u0011Jn\u0010\u0012\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00022\b\b\u0003\u0010\u0006\u001a\u00020\u00022\b\b\u0003\u0010\b\u001a\u00020\u00072\b\b\u0003\u0010\n\u001a\u00020\t2\u000e\b\u0003\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0010\b\u0003\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u000bHÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001a\u001a\u00020\t2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b \u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u001d\u001a\u0004\b\u001c\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001d\u001a\u0004\b\"\u0010\u0015R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b \u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001e\u0010&\u001a\u0004\b'\u0010(R\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006¢\u0006\f\n\u0004\b$\u0010)\u001a\u0004\b\u001f\u0010*R\u001f\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b'\u0010)\u001a\u0004\b!\u0010*¨\u0006+"}, d2 = {"Lcom/disney/hkdlfulfillment/data/model/FulfillmentOrderProductItem;", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "productType", "productSubType", "itemName", "productCode", C4Constants.LogDomain.DEFAULT, "unitPriceAdjustment", C4Constants.LogDomain.DEFAULT, "isOptional", C4Constants.LogDomain.DEFAULT, "Lcom/disney/hkdlfulfillment/data/model/ItemOptionGroupList;", "itemOptionGroupList", "Lcom/disney/hkdlfulfillment/data/model/FulfillmentOrderProductItemPoiDatas;", "poiDatas", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DZLjava/util/List;Ljava/util/List;)V", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DZLjava/util/List;Ljava/util/List;)Lcom/disney/hkdlfulfillment/data/model/FulfillmentOrderProductItem;", "toString", "()Ljava/lang/String;", C4Constants.LogDomain.DEFAULT, "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "f", "b", "e", "c", "d", "D", "g", "()D", "Z", "h", "()Z", "Ljava/util/List;", "()Ljava/util/List;", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class FulfillmentOrderProductItem {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final String productType;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final String productSubType;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final String itemName;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final String productCode;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private final double unitPriceAdjustment;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    private final boolean isOptional;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    private final List<ItemOptionGroupList> itemOptionGroupList;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    private final List<FulfillmentOrderProductItemPoiDatas> poiDatas;

    public FulfillmentOrderProductItem(@d(name = "productType") String str, @d(name = "productSubType") String str2, @d(name = "itemName") String str3, @d(name = "productCode") String str4, @d(name = "unitPriceAdjustment") double d, @d(name = "isOptional") boolean z, @d(name = "itemOptionGroupList") List<ItemOptionGroupList> list, @d(name = "poiDatas") List<FulfillmentOrderProductItemPoiDatas> list2) {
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

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getItemName() {
        return this.itemName;
    }

    public final List<ItemOptionGroupList> b() {
        return this.itemOptionGroupList;
    }

    public final List<FulfillmentOrderProductItemPoiDatas> c() {
        return this.poiDatas;
    }

    public final FulfillmentOrderProductItem copy(@d(name = "productType") String productType, @d(name = "productSubType") String productSubType, @d(name = "itemName") String itemName, @d(name = "productCode") String productCode, @d(name = "unitPriceAdjustment") double unitPriceAdjustment, @d(name = "isOptional") boolean isOptional, @d(name = "itemOptionGroupList") List<ItemOptionGroupList> itemOptionGroupList, @d(name = "poiDatas") List<FulfillmentOrderProductItemPoiDatas> poiDatas) {
        Intrinsics.checkNotNullParameter(productType, "productType");
        Intrinsics.checkNotNullParameter(productSubType, "productSubType");
        Intrinsics.checkNotNullParameter(itemName, "itemName");
        Intrinsics.checkNotNullParameter(productCode, "productCode");
        Intrinsics.checkNotNullParameter(itemOptionGroupList, "itemOptionGroupList");
        return new FulfillmentOrderProductItem(productType, productSubType, itemName, productCode, unitPriceAdjustment, isOptional, itemOptionGroupList, poiDatas);
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getProductCode() {
        return this.productCode;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getProductSubType() {
        return this.productSubType;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FulfillmentOrderProductItem)) {
            return false;
        }
        FulfillmentOrderProductItem fulfillmentOrderProductItem = (FulfillmentOrderProductItem) other;
        return Intrinsics.areEqual(this.productType, fulfillmentOrderProductItem.productType) && Intrinsics.areEqual(this.productSubType, fulfillmentOrderProductItem.productSubType) && Intrinsics.areEqual(this.itemName, fulfillmentOrderProductItem.itemName) && Intrinsics.areEqual(this.productCode, fulfillmentOrderProductItem.productCode) && Double.compare(this.unitPriceAdjustment, fulfillmentOrderProductItem.unitPriceAdjustment) == 0 && this.isOptional == fulfillmentOrderProductItem.isOptional && Intrinsics.areEqual(this.itemOptionGroupList, fulfillmentOrderProductItem.itemOptionGroupList) && Intrinsics.areEqual(this.poiDatas, fulfillmentOrderProductItem.poiDatas);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getProductType() {
        return this.productType;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final double getUnitPriceAdjustment() {
        return this.unitPriceAdjustment;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final boolean getIsOptional() {
        return this.isOptional;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((this.productType.hashCode() * 31) + this.productSubType.hashCode()) * 31) + this.itemName.hashCode()) * 31) + this.productCode.hashCode()) * 31) + Double.hashCode(this.unitPriceAdjustment)) * 31) + Boolean.hashCode(this.isOptional)) * 31) + this.itemOptionGroupList.hashCode()) * 31;
        List<FulfillmentOrderProductItemPoiDatas> list = this.poiDatas;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        return "FulfillmentOrderProductItem(productType=" + this.productType + ", productSubType=" + this.productSubType + ", itemName=" + this.itemName + ", productCode=" + this.productCode + ", unitPriceAdjustment=" + this.unitPriceAdjustment + ", isOptional=" + this.isOptional + ", itemOptionGroupList=" + this.itemOptionGroupList + ", poiDatas=" + this.poiDatas + ")";
    }
}
