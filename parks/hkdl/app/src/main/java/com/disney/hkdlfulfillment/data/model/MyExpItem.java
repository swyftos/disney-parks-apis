package com.disney.hkdlfulfillment.data.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.features.checkout.payment.webview.WebPaymentActivity;
import com.disney.commerce.hkdlcommercelib.features.membership.data.RemoteProfileRoleBenefitsDataSource;
import com.squareup.moshi.d;
import com.squareup.moshi.e;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@e(generateAdapter = true)
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0089\u0001\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0003\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\b\u0001\u0010\b\u001a\u00020\u0003\u0012\u0010\b\u0003\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006\u0012\u0010\b\u0003\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006\u0012\b\b\u0001\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0001\u0010\f\u001a\u00020\u0003\u0012\b\b\u0001\u0010\r\u001a\u00020\u0003\u0012\u000e\b\u0001\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0006¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\u0011\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0003J\u0011\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\u000f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0006HÆ\u0003J\u008b\u0001\u0010(\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\u0010\b\u0003\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\b\b\u0003\u0010\b\u001a\u00020\u00032\u0010\b\u0003\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00062\u0010\b\u0003\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00062\b\b\u0003\u0010\u000b\u001a\u00020\u00032\b\b\u0003\u0010\f\u001a\u00020\u00032\b\b\u0003\u0010\r\u001a\u00020\u00032\u000e\b\u0003\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0006HÆ\u0001J\u0013\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010,\u001a\u00020-HÖ\u0001J\t\u0010.\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0013R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0016¨\u0006/"}, d2 = {"Lcom/disney/hkdlfulfillment/data/model/MyExpItem;", C4Constants.LogDomain.DEFAULT, "txnhubId", C4Constants.LogDomain.DEFAULT, WebPaymentActivity.INTENT_KEY_ORDER_ID, "redemptionOrders", C4Constants.LogDomain.DEFAULT, "Lcom/disney/hkdlfulfillment/data/model/RedemptionOrder;", RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_POI_CODE, "serveMethod", "pickupMethod", "type", "createdDatetime", "qrCodeImageUrl", "myExpOrderItems", "Lcom/disney/hkdlfulfillment/data/model/MyExpOrderItem;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getTxnhubId", "()Ljava/lang/String;", "getOrderId", "getRedemptionOrders", "()Ljava/util/List;", "getPoiCode", "getServeMethod", "getPickupMethod", "getType", "getCreatedDatetime", "getQrCodeImageUrl", "getMyExpOrderItems", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class MyExpItem {
    public static final int $stable = 8;
    private final String createdDatetime;
    private final List<MyExpOrderItem> myExpOrderItems;
    private final String orderId;
    private final List<String> pickupMethod;
    private final String poiCode;
    private final String qrCodeImageUrl;
    private final List<RedemptionOrder> redemptionOrders;
    private final List<String> serveMethod;
    private final String txnhubId;
    private final String type;

    public MyExpItem(@d(name = "txnhubId") String str, @d(name = WebPaymentActivity.INTENT_KEY_ORDER_ID) String str2, @d(name = "redemptionOrders") List<RedemptionOrder> list, @d(name = RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_POI_CODE) String str3, @d(name = "serveMethod") List<String> list2, @d(name = "pickupMethod") List<String> list3, @d(name = "type") String str4, @d(name = "createdDatetime") String str5, @d(name = "qrCodeImageUrl") String str6, @d(name = "orderItems") List<MyExpOrderItem> list4) {
        Intrinsics.checkNotNullParameter(str, "txnhubId");
        Intrinsics.checkNotNullParameter(str2, WebPaymentActivity.INTENT_KEY_ORDER_ID);
        Intrinsics.checkNotNullParameter(str3, RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_POI_CODE);
        Intrinsics.checkNotNullParameter(str4, "type");
        Intrinsics.checkNotNullParameter(str5, "createdDatetime");
        Intrinsics.checkNotNullParameter(str6, "qrCodeImageUrl");
        Intrinsics.checkNotNullParameter(list4, "myExpOrderItems");
        this.txnhubId = str;
        this.orderId = str2;
        this.redemptionOrders = list;
        this.poiCode = str3;
        this.serveMethod = list2;
        this.pickupMethod = list3;
        this.type = str4;
        this.createdDatetime = str5;
        this.qrCodeImageUrl = str6;
        this.myExpOrderItems = list4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MyExpItem copy$default(MyExpItem myExpItem, String str, String str2, List list, String str3, List list2, List list3, String str4, String str5, String str6, List list4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = myExpItem.txnhubId;
        }
        if ((i & 2) != 0) {
            str2 = myExpItem.orderId;
        }
        if ((i & 4) != 0) {
            list = myExpItem.redemptionOrders;
        }
        if ((i & 8) != 0) {
            str3 = myExpItem.poiCode;
        }
        if ((i & 16) != 0) {
            list2 = myExpItem.serveMethod;
        }
        if ((i & 32) != 0) {
            list3 = myExpItem.pickupMethod;
        }
        if ((i & 64) != 0) {
            str4 = myExpItem.type;
        }
        if ((i & 128) != 0) {
            str5 = myExpItem.createdDatetime;
        }
        if ((i & 256) != 0) {
            str6 = myExpItem.qrCodeImageUrl;
        }
        if ((i & 512) != 0) {
            list4 = myExpItem.myExpOrderItems;
        }
        String str7 = str6;
        List list5 = list4;
        String str8 = str4;
        String str9 = str5;
        List list6 = list2;
        List list7 = list3;
        return myExpItem.copy(str, str2, list, str3, list6, list7, str8, str9, str7, list5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTxnhubId() {
        return this.txnhubId;
    }

    public final List<MyExpOrderItem> component10() {
        return this.myExpOrderItems;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    public final List<RedemptionOrder> component3() {
        return this.redemptionOrders;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPoiCode() {
        return this.poiCode;
    }

    public final List<String> component5() {
        return this.serveMethod;
    }

    public final List<String> component6() {
        return this.pickupMethod;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getCreatedDatetime() {
        return this.createdDatetime;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getQrCodeImageUrl() {
        return this.qrCodeImageUrl;
    }

    public final MyExpItem copy(@d(name = "txnhubId") String txnhubId, @d(name = WebPaymentActivity.INTENT_KEY_ORDER_ID) String orderId, @d(name = "redemptionOrders") List<RedemptionOrder> redemptionOrders, @d(name = RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_POI_CODE) String poiCode, @d(name = "serveMethod") List<String> serveMethod, @d(name = "pickupMethod") List<String> pickupMethod, @d(name = "type") String type, @d(name = "createdDatetime") String createdDatetime, @d(name = "qrCodeImageUrl") String qrCodeImageUrl, @d(name = "orderItems") List<MyExpOrderItem> myExpOrderItems) {
        Intrinsics.checkNotNullParameter(txnhubId, "txnhubId");
        Intrinsics.checkNotNullParameter(orderId, WebPaymentActivity.INTENT_KEY_ORDER_ID);
        Intrinsics.checkNotNullParameter(poiCode, RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_POI_CODE);
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(createdDatetime, "createdDatetime");
        Intrinsics.checkNotNullParameter(qrCodeImageUrl, "qrCodeImageUrl");
        Intrinsics.checkNotNullParameter(myExpOrderItems, "myExpOrderItems");
        return new MyExpItem(txnhubId, orderId, redemptionOrders, poiCode, serveMethod, pickupMethod, type, createdDatetime, qrCodeImageUrl, myExpOrderItems);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MyExpItem)) {
            return false;
        }
        MyExpItem myExpItem = (MyExpItem) other;
        return Intrinsics.areEqual(this.txnhubId, myExpItem.txnhubId) && Intrinsics.areEqual(this.orderId, myExpItem.orderId) && Intrinsics.areEqual(this.redemptionOrders, myExpItem.redemptionOrders) && Intrinsics.areEqual(this.poiCode, myExpItem.poiCode) && Intrinsics.areEqual(this.serveMethod, myExpItem.serveMethod) && Intrinsics.areEqual(this.pickupMethod, myExpItem.pickupMethod) && Intrinsics.areEqual(this.type, myExpItem.type) && Intrinsics.areEqual(this.createdDatetime, myExpItem.createdDatetime) && Intrinsics.areEqual(this.qrCodeImageUrl, myExpItem.qrCodeImageUrl) && Intrinsics.areEqual(this.myExpOrderItems, myExpItem.myExpOrderItems);
    }

    public final String getCreatedDatetime() {
        return this.createdDatetime;
    }

    public final List<MyExpOrderItem> getMyExpOrderItems() {
        return this.myExpOrderItems;
    }

    public final String getOrderId() {
        return this.orderId;
    }

    public final List<String> getPickupMethod() {
        return this.pickupMethod;
    }

    public final String getPoiCode() {
        return this.poiCode;
    }

    public final String getQrCodeImageUrl() {
        return this.qrCodeImageUrl;
    }

    public final List<RedemptionOrder> getRedemptionOrders() {
        return this.redemptionOrders;
    }

    public final List<String> getServeMethod() {
        return this.serveMethod;
    }

    public final String getTxnhubId() {
        return this.txnhubId;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = ((this.txnhubId.hashCode() * 31) + this.orderId.hashCode()) * 31;
        List<RedemptionOrder> list = this.redemptionOrders;
        int iHashCode2 = (((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.poiCode.hashCode()) * 31;
        List<String> list2 = this.serveMethod;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.pickupMethod;
        return ((((((((iHashCode3 + (list3 != null ? list3.hashCode() : 0)) * 31) + this.type.hashCode()) * 31) + this.createdDatetime.hashCode()) * 31) + this.qrCodeImageUrl.hashCode()) * 31) + this.myExpOrderItems.hashCode();
    }

    public String toString() {
        return "MyExpItem(txnhubId=" + this.txnhubId + ", orderId=" + this.orderId + ", redemptionOrders=" + this.redemptionOrders + ", poiCode=" + this.poiCode + ", serveMethod=" + this.serveMethod + ", pickupMethod=" + this.pickupMethod + ", type=" + this.type + ", createdDatetime=" + this.createdDatetime + ", qrCodeImageUrl=" + this.qrCodeImageUrl + ", myExpOrderItems=" + this.myExpOrderItems + ")";
    }

    public /* synthetic */ MyExpItem(String str, String str2, List list, String str3, List list2, List list3, String str4, String str5, String str6, List list4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? null : list, str3, (i & 16) != 0 ? null : list2, (i & 32) != 0 ? null : list3, str4, str5, str6, list4);
    }
}
