package com.disney.commerce.hkdlcommercelib.domain.entity.request;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.features.membership.data.RemoteProfileRoleBenefitsDataSource;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005HÆ\u0003J9\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/domain/entity/request/ProductDetail;", C4Constants.LogDomain.DEFAULT, RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_POI_CODE, C4Constants.LogDomain.DEFAULT, "selectedItems", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/domain/entity/request/SelectedItemList;", "selectedItemOptions", "Lcom/disney/commerce/hkdlcommercelib/domain/entity/request/SelectedItemOptionList;", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getPoiCode", "()Ljava/lang/String;", "getSelectedItems", "()Ljava/util/List;", "getSelectedItemOptions", "component1", "component2", "component3", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class ProductDetail {
    public static final int $stable = 8;
    private final String poiCode;
    private final List<SelectedItemOptionList> selectedItemOptions;
    private final List<SelectedItemList> selectedItems;

    public ProductDetail(String str, List<SelectedItemList> list, List<SelectedItemOptionList> list2) {
        this.poiCode = str;
        this.selectedItems = list;
        this.selectedItemOptions = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProductDetail copy$default(ProductDetail productDetail, String str, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = productDetail.poiCode;
        }
        if ((i & 2) != 0) {
            list = productDetail.selectedItems;
        }
        if ((i & 4) != 0) {
            list2 = productDetail.selectedItemOptions;
        }
        return productDetail.copy(str, list, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPoiCode() {
        return this.poiCode;
    }

    public final List<SelectedItemList> component2() {
        return this.selectedItems;
    }

    public final List<SelectedItemOptionList> component3() {
        return this.selectedItemOptions;
    }

    public final ProductDetail copy(String poiCode, List<SelectedItemList> selectedItems, List<SelectedItemOptionList> selectedItemOptions) {
        return new ProductDetail(poiCode, selectedItems, selectedItemOptions);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductDetail)) {
            return false;
        }
        ProductDetail productDetail = (ProductDetail) other;
        return Intrinsics.areEqual(this.poiCode, productDetail.poiCode) && Intrinsics.areEqual(this.selectedItems, productDetail.selectedItems) && Intrinsics.areEqual(this.selectedItemOptions, productDetail.selectedItemOptions);
    }

    public final String getPoiCode() {
        return this.poiCode;
    }

    public final List<SelectedItemOptionList> getSelectedItemOptions() {
        return this.selectedItemOptions;
    }

    public final List<SelectedItemList> getSelectedItems() {
        return this.selectedItems;
    }

    public int hashCode() {
        String str = this.poiCode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<SelectedItemList> list = this.selectedItems;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<SelectedItemOptionList> list2 = this.selectedItemOptions;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        return "ProductDetail(poiCode=" + this.poiCode + ", selectedItems=" + this.selectedItems + ", selectedItemOptions=" + this.selectedItemOptions + ")";
    }

    public /* synthetic */ ProductDetail(String str, List list, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? CollectionsKt.emptyList() : list, (i & 4) != 0 ? CollectionsKt.emptyList() : list2);
    }
}
