package com.disney.commerce.hkdlcommercelib.models.responses;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.features.membership.data.RemoteProfileRoleBenefitsDataSource;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u0011\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007HÆ\u0003JO\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012¨\u0006 "}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/models/responses/OrderProductDetails;", C4Constants.LogDomain.DEFAULT, "tncURL", C4Constants.LogDomain.DEFAULT, "cancelPolicyURL", RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_POI_CODE, "itemList", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/models/responses/OrderProductItem;", "discounts", "Lcom/disney/commerce/hkdlcommercelib/models/responses/OrderDiscount;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getTncURL", "()Ljava/lang/String;", "getCancelPolicyURL", "getPoiCode", "getItemList", "()Ljava/util/List;", "getDiscounts", "component1", "component2", "component3", "component4", "component5", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class OrderProductDetails {
    public static final int $stable = 8;
    private final String cancelPolicyURL;
    private final List<OrderDiscount> discounts;
    private final List<OrderProductItem> itemList;
    private final String poiCode;
    private final String tncURL;

    public OrderProductDetails(String str, String str2, String str3, List<OrderProductItem> list, List<OrderDiscount> list2) {
        Intrinsics.checkNotNullParameter(list, "itemList");
        this.tncURL = str;
        this.cancelPolicyURL = str2;
        this.poiCode = str3;
        this.itemList = list;
        this.discounts = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrderProductDetails copy$default(OrderProductDetails orderProductDetails, String str, String str2, String str3, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orderProductDetails.tncURL;
        }
        if ((i & 2) != 0) {
            str2 = orderProductDetails.cancelPolicyURL;
        }
        if ((i & 4) != 0) {
            str3 = orderProductDetails.poiCode;
        }
        if ((i & 8) != 0) {
            list = orderProductDetails.itemList;
        }
        if ((i & 16) != 0) {
            list2 = orderProductDetails.discounts;
        }
        List list3 = list2;
        String str4 = str3;
        return orderProductDetails.copy(str, str2, str4, list, list3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTncURL() {
        return this.tncURL;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCancelPolicyURL() {
        return this.cancelPolicyURL;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPoiCode() {
        return this.poiCode;
    }

    public final List<OrderProductItem> component4() {
        return this.itemList;
    }

    public final List<OrderDiscount> component5() {
        return this.discounts;
    }

    public final OrderProductDetails copy(String tncURL, String cancelPolicyURL, String poiCode, List<OrderProductItem> itemList, List<OrderDiscount> discounts) {
        Intrinsics.checkNotNullParameter(itemList, "itemList");
        return new OrderProductDetails(tncURL, cancelPolicyURL, poiCode, itemList, discounts);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrderProductDetails)) {
            return false;
        }
        OrderProductDetails orderProductDetails = (OrderProductDetails) other;
        return Intrinsics.areEqual(this.tncURL, orderProductDetails.tncURL) && Intrinsics.areEqual(this.cancelPolicyURL, orderProductDetails.cancelPolicyURL) && Intrinsics.areEqual(this.poiCode, orderProductDetails.poiCode) && Intrinsics.areEqual(this.itemList, orderProductDetails.itemList) && Intrinsics.areEqual(this.discounts, orderProductDetails.discounts);
    }

    public final String getCancelPolicyURL() {
        return this.cancelPolicyURL;
    }

    public final List<OrderDiscount> getDiscounts() {
        return this.discounts;
    }

    public final List<OrderProductItem> getItemList() {
        return this.itemList;
    }

    public final String getPoiCode() {
        return this.poiCode;
    }

    public final String getTncURL() {
        return this.tncURL;
    }

    public int hashCode() {
        String str = this.tncURL;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.cancelPolicyURL;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.poiCode;
        int iHashCode3 = (((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.itemList.hashCode()) * 31;
        List<OrderDiscount> list = this.discounts;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "OrderProductDetails(tncURL=" + this.tncURL + ", cancelPolicyURL=" + this.cancelPolicyURL + ", poiCode=" + this.poiCode + ", itemList=" + this.itemList + ", discounts=" + this.discounts + ")";
    }
}
