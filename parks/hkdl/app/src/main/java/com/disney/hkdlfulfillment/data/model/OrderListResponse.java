package com.disney.hkdlfulfillment.data.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.features.checkout.payment.webview.WebPaymentActivity;
import com.disney.commerce.hkdlcommercelib.features.membership.data.RemoteProfileRoleBenefitsDataSource;
import com.squareup.moshi.d;
import java.io.Serializable;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001Bi\u0012\u000e\b\u0001\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007\u0012\b\b\u0001\u0010\n\u001a\u00020\t\u0012\b\b\u0001\u0010\f\u001a\u00020\u000b\u0012\b\b\u0001\u0010\r\u001a\u00020\u0003\u0012\n\b\u0001\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0001\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0010\u0010\u0011Jr\u0010\u0012\u001a\u00020\u00002\u000e\b\u0003\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0003\u0010\b\u001a\u00020\u00072\b\b\u0003\u0010\n\u001a\u00020\t2\b\b\u0003\u0010\f\u001a\u00020\u000b2\b\b\u0003\u0010\r\u001a\u00020\u00032\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u00032\u0010\b\u0003\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b!\u0010\u0017R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b)\u0010+\u001a\u0004\b\u001d\u0010,R\u0017\u0010\r\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b%\u0010\u0015R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b#\u0010.\u001a\u0004\b-\u0010\u0015R\u001f\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001e\u001a\u0004\b'\u0010 ¨\u0006/"}, d2 = {"Lcom/disney/hkdlfulfillment/data/model/OrderListResponse;", "Ljava/io/Serializable;", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "thumbnailUrls", "Lcom/disney/hkdlfulfillment/data/model/OrderStatus;", "status", C4Constants.LogDomain.DEFAULT, "itemCount", C4Constants.LogDomain.DEFAULT, "price", "Ljava/util/Date;", "createdDatetime", WebPaymentActivity.INTENT_KEY_ORDER_ID, "salesChannel", RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_POI_CODE, "<init>", "(Ljava/util/List;Lcom/disney/hkdlfulfillment/data/model/OrderStatus;IDLjava/util/Date;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "copy", "(Ljava/util/List;Lcom/disney/hkdlfulfillment/data/model/OrderStatus;IDLjava/util/Date;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lcom/disney/hkdlfulfillment/data/model/OrderListResponse;", "toString", "()Ljava/lang/String;", "hashCode", "()I", C4Constants.LogDomain.DEFAULT, "other", C4Constants.LogDomain.DEFAULT, "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "h", "()Ljava/util/List;", "b", "Lcom/disney/hkdlfulfillment/data/model/OrderStatus;", "g", "()Lcom/disney/hkdlfulfillment/data/model/OrderStatus;", "c", "I", "d", "D", "e", "()D", "Ljava/util/Date;", "()Ljava/util/Date;", "f", "Ljava/lang/String;", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class OrderListResponse implements Serializable {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final List<String> thumbnailUrls;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final OrderStatus status;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final int itemCount;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final double price;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private final Date createdDatetime;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    private final String orderId;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    private final String salesChannel;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    private final List<String> poiCode;

    public OrderListResponse(@d(name = "thumbnailUrls") List<String> list, @d(name = "status") OrderStatus orderStatus, @d(name = "itemCount") int i, @d(name = "price") double d, @d(name = "createdDatetime") Date date, @d(name = WebPaymentActivity.INTENT_KEY_ORDER_ID) String str, @d(name = "salesChannel") String str2, @d(name = RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_POI_CODE) List<String> list2) {
        Intrinsics.checkNotNullParameter(list, "thumbnailUrls");
        Intrinsics.checkNotNullParameter(date, "createdDatetime");
        Intrinsics.checkNotNullParameter(str, WebPaymentActivity.INTENT_KEY_ORDER_ID);
        this.thumbnailUrls = list;
        this.status = orderStatus;
        this.itemCount = i;
        this.price = d;
        this.createdDatetime = date;
        this.orderId = str;
        this.salesChannel = str2;
        this.poiCode = list2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Date getCreatedDatetime() {
        return this.createdDatetime;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getItemCount() {
        return this.itemCount;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    public final OrderListResponse copy(@d(name = "thumbnailUrls") List<String> thumbnailUrls, @d(name = "status") OrderStatus status, @d(name = "itemCount") int itemCount, @d(name = "price") double price, @d(name = "createdDatetime") Date createdDatetime, @d(name = WebPaymentActivity.INTENT_KEY_ORDER_ID) String orderId, @d(name = "salesChannel") String salesChannel, @d(name = RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_POI_CODE) List<String> poiCode) {
        Intrinsics.checkNotNullParameter(thumbnailUrls, "thumbnailUrls");
        Intrinsics.checkNotNullParameter(createdDatetime, "createdDatetime");
        Intrinsics.checkNotNullParameter(orderId, WebPaymentActivity.INTENT_KEY_ORDER_ID);
        return new OrderListResponse(thumbnailUrls, status, itemCount, price, createdDatetime, orderId, salesChannel, poiCode);
    }

    public final List<String> d() {
        return this.poiCode;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final double getPrice() {
        return this.price;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrderListResponse)) {
            return false;
        }
        OrderListResponse orderListResponse = (OrderListResponse) other;
        return Intrinsics.areEqual(this.thumbnailUrls, orderListResponse.thumbnailUrls) && this.status == orderListResponse.status && this.itemCount == orderListResponse.itemCount && Double.compare(this.price, orderListResponse.price) == 0 && Intrinsics.areEqual(this.createdDatetime, orderListResponse.createdDatetime) && Intrinsics.areEqual(this.orderId, orderListResponse.orderId) && Intrinsics.areEqual(this.salesChannel, orderListResponse.salesChannel) && Intrinsics.areEqual(this.poiCode, orderListResponse.poiCode);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getSalesChannel() {
        return this.salesChannel;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final OrderStatus getStatus() {
        return this.status;
    }

    public final List<String> h() {
        return this.thumbnailUrls;
    }

    public int hashCode() {
        int iHashCode = this.thumbnailUrls.hashCode() * 31;
        OrderStatus orderStatus = this.status;
        int iHashCode2 = (((((((((iHashCode + (orderStatus == null ? 0 : orderStatus.hashCode())) * 31) + Integer.hashCode(this.itemCount)) * 31) + Double.hashCode(this.price)) * 31) + this.createdDatetime.hashCode()) * 31) + this.orderId.hashCode()) * 31;
        String str = this.salesChannel;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        List<String> list = this.poiCode;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "OrderListResponse(thumbnailUrls=" + this.thumbnailUrls + ", status=" + this.status + ", itemCount=" + this.itemCount + ", price=" + this.price + ", createdDatetime=" + this.createdDatetime + ", orderId=" + this.orderId + ", salesChannel=" + this.salesChannel + ", poiCode=" + this.poiCode + ")";
    }
}
