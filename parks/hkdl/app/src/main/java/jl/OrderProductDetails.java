package jl;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.features.membership.data.RemoteProfileRoleBenefitsDataSource;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: jl.i, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u0013\u0010\u000b¨\u0006\u001b"}, d2 = {"Ljl/i;", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "Ljl/j;", "itemList", C4Constants.LogDomain.DEFAULT, RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_POI_CODE, "ticketAlias", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", C4Constants.LogDomain.DEFAULT, "hashCode", "()I", "other", C4Constants.LogDomain.DEFAULT, "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "getItemList", "()Ljava/util/List;", "b", "Ljava/lang/String;", "getPoiCode", "c", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class OrderProductDetails {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final List<OrderProductItem> itemList;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final String poiCode;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final String ticketAlias;

    public OrderProductDetails(List<OrderProductItem> list, String str, String str2) {
        Intrinsics.checkNotNullParameter(list, "itemList");
        this.itemList = list;
        this.poiCode = str;
        this.ticketAlias = str2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getTicketAlias() {
        return this.ticketAlias;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrderProductDetails)) {
            return false;
        }
        OrderProductDetails orderProductDetails = (OrderProductDetails) other;
        return Intrinsics.areEqual(this.itemList, orderProductDetails.itemList) && Intrinsics.areEqual(this.poiCode, orderProductDetails.poiCode) && Intrinsics.areEqual(this.ticketAlias, orderProductDetails.ticketAlias);
    }

    public int hashCode() {
        int iHashCode = this.itemList.hashCode() * 31;
        String str = this.poiCode;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.ticketAlias;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "OrderProductDetails(itemList=" + this.itemList + ", poiCode=" + this.poiCode + ", ticketAlias=" + this.ticketAlias + ")";
    }
}
