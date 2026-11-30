package com.disney.hkdlfulfillment.data.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.features.membership.data.RemoteProfileRoleBenefitsDataSource;
import com.squareup.moshi.d;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001BY\u0012\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0001\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0010\b\u0001\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007¢\u0006\u0004\b\f\u0010\rJb\u0010\u000e\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u000e\b\u0003\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0010\b\u0003\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0011R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u0019\u0010\u0011R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001e\u0010\u0011R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001a\u001a\u0004\b\u001f\u0010\u0011R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001d\u0010!R\u001f\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001b\u0010 \u001a\u0004\b\u001c\u0010!¨\u0006\""}, d2 = {"Lcom/disney/hkdlfulfillment/data/model/FulfillmentOrderProductDetails;", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "tncURL", "cancelPolicyURL", RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_POI_CODE, "ticketAlias", C4Constants.LogDomain.DEFAULT, "Lcom/disney/hkdlfulfillment/data/model/FulfillmentOrderProductItem;", "itemList", "Lcom/disney/hkdlfulfillment/data/model/FulfillmentOrderDiscount;", "discounts", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)Lcom/disney/hkdlfulfillment/data/model/FulfillmentOrderProductDetails;", "toString", "()Ljava/lang/String;", C4Constants.LogDomain.DEFAULT, "hashCode", "()I", "other", C4Constants.LogDomain.DEFAULT, "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "f", "b", "c", "d", "e", "Ljava/util/List;", "()Ljava/util/List;", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class FulfillmentOrderProductDetails {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final String tncURL;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final String cancelPolicyURL;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final String poiCode;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final String ticketAlias;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private final List<FulfillmentOrderProductItem> itemList;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    private final List<FulfillmentOrderDiscount> discounts;

    public FulfillmentOrderProductDetails(@d(name = "tncURL") String str, @d(name = "cancelPolicyURL") String str2, @d(name = RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_POI_CODE) String str3, @d(name = "ticketAlias") String str4, @d(name = "itemList") List<FulfillmentOrderProductItem> list, @d(name = "discounts") List<FulfillmentOrderDiscount> list2) {
        Intrinsics.checkNotNullParameter(list, "itemList");
        this.tncURL = str;
        this.cancelPolicyURL = str2;
        this.poiCode = str3;
        this.ticketAlias = str4;
        this.itemList = list;
        this.discounts = list2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getCancelPolicyURL() {
        return this.cancelPolicyURL;
    }

    public final List<FulfillmentOrderDiscount> b() {
        return this.discounts;
    }

    public final List<FulfillmentOrderProductItem> c() {
        return this.itemList;
    }

    public final FulfillmentOrderProductDetails copy(@d(name = "tncURL") String tncURL, @d(name = "cancelPolicyURL") String cancelPolicyURL, @d(name = RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_POI_CODE) String poiCode, @d(name = "ticketAlias") String ticketAlias, @d(name = "itemList") List<FulfillmentOrderProductItem> itemList, @d(name = "discounts") List<FulfillmentOrderDiscount> discounts) {
        Intrinsics.checkNotNullParameter(itemList, "itemList");
        return new FulfillmentOrderProductDetails(tncURL, cancelPolicyURL, poiCode, ticketAlias, itemList, discounts);
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getPoiCode() {
        return this.poiCode;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getTicketAlias() {
        return this.ticketAlias;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FulfillmentOrderProductDetails)) {
            return false;
        }
        FulfillmentOrderProductDetails fulfillmentOrderProductDetails = (FulfillmentOrderProductDetails) other;
        return Intrinsics.areEqual(this.tncURL, fulfillmentOrderProductDetails.tncURL) && Intrinsics.areEqual(this.cancelPolicyURL, fulfillmentOrderProductDetails.cancelPolicyURL) && Intrinsics.areEqual(this.poiCode, fulfillmentOrderProductDetails.poiCode) && Intrinsics.areEqual(this.ticketAlias, fulfillmentOrderProductDetails.ticketAlias) && Intrinsics.areEqual(this.itemList, fulfillmentOrderProductDetails.itemList) && Intrinsics.areEqual(this.discounts, fulfillmentOrderProductDetails.discounts);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getTncURL() {
        return this.tncURL;
    }

    public int hashCode() {
        String str = this.tncURL;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.cancelPolicyURL;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.poiCode;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.ticketAlias;
        int iHashCode4 = (((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.itemList.hashCode()) * 31;
        List<FulfillmentOrderDiscount> list = this.discounts;
        return iHashCode4 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "FulfillmentOrderProductDetails(tncURL=" + this.tncURL + ", cancelPolicyURL=" + this.cancelPolicyURL + ", poiCode=" + this.poiCode + ", ticketAlias=" + this.ticketAlias + ", itemList=" + this.itemList + ", discounts=" + this.discounts + ")";
    }
}
