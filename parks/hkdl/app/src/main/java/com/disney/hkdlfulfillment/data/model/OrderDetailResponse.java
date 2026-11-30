package com.disney.hkdlfulfillment.data.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.features.checkout.payment.webview.WebPaymentActivity;
import com.squareup.moshi.d;
import java.io.Serializable;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b&\b\u0087\b\u0018\u00002\u00020\u0001Bï\u0001\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007\u0012\b\b\u0001\u0010\n\u001a\u00020\t\u0012\b\b\u0001\u0010\f\u001a\u00020\u000b\u0012\b\b\u0001\u0010\r\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u000e\u001a\u00020\u0002\u0012\n\b\u0001\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0001\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\n\b\u0001\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\u000e\b\u0001\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0010\u0012\b\b\u0001\u0010\u0017\u001a\u00020\t\u0012\u0010\b\u0001\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0010\u0012\b\b\u0001\u0010\u001a\u001a\u00020\t\u0012\n\b\u0001\u0010\u001b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\u001c\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0001\u0010\u001d\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!Jø\u0001\u0010\"\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\b\u0003\u0010\b\u001a\u00020\u00072\b\b\u0003\u0010\n\u001a\u00020\t2\b\b\u0003\u0010\f\u001a\u00020\u000b2\b\b\u0003\u0010\r\u001a\u00020\u00022\b\b\u0003\u0010\u000e\u001a\u00020\u00022\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u000e\b\u0003\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u000e\b\u0003\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00102\b\b\u0003\u0010\u0017\u001a\u00020\t2\u0010\b\u0003\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00102\b\b\u0003\u0010\u001a\u001a\u00020\t2\n\b\u0003\u0010\u001b\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u001c\u001a\u0004\u0018\u00010\u00022\b\b\u0003\u0010\u001d\u001a\u00020\u00022\b\b\u0003\u0010\u001f\u001a\u00020\u001eHÆ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b&\u0010'J\u001a\u0010+\u001a\u00020*2\b\u0010)\u001a\u0004\u0018\u00010(HÖ\u0003¢\u0006\u0004\b+\u0010,R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u0010%R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b0\u0010.\u001a\u0004\b1\u0010%R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b2\u0010.\u001a\u0004\b3\u0010%R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b4\u0010.\u001a\u0004\b5\u0010%R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b5\u0010:\u001a\u0004\b;\u0010<R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b=\u0010'R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b?\u0010.\u001a\u0004\b6\u0010%R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b3\u0010.\u001a\u0004\b?\u0010%R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b1\u0010.\u001a\u0004\b4\u0010%R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\b@\u0010BR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00108\u0006¢\u0006\f\n\u0004\b;\u0010A\u001a\u0004\b2\u0010BR\u0017\u0010\u0017\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\bE\u0010:\u001a\u0004\bC\u0010<R\u001f\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\bG\u0010A\u001a\u0004\b-\u0010BR\u0017\u0010\u001a\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b/\u0010:\u001a\u0004\bH\u0010<R\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b8\u0010.\u001a\u0004\bI\u0010%R\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bJ\u0010.\u001a\u0004\bK\u0010%R\u0017\u0010\u001d\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bL\u0010.\u001a\u0004\bG\u0010%R\u0017\u0010\u001f\u001a\u00020\u001e8\u0006¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\b0\u0010O¨\u0006P"}, d2 = {"Lcom/disney/hkdlfulfillment/data/model/OrderDetailResponse;", "Ljava/io/Serializable;", C4Constants.LogDomain.DEFAULT, "salesChannel", WebPaymentActivity.INTENT_KEY_ORDER_ID, "orderCode", "galaxyOrderId", "Lcom/disney/hkdlfulfillment/data/model/OrderStatus;", "status", C4Constants.LogDomain.DEFAULT, "price", C4Constants.LogDomain.DEFAULT, "itemCount", "firstName", "lastName", "email", C4Constants.LogDomain.DEFAULT, "Lcom/disney/hkdlfulfillment/data/model/FulfillmentOrderProduct;", "orderItems", "Lcom/disney/hkdlfulfillment/data/model/FulfillmentQRCode;", "qrCode", "Lcom/disney/hkdlfulfillment/data/model/FulfillmentOrderDiscount;", "discounts", "originalPrice", "Lcom/disney/hkdlfulfillment/data/model/FulfillmentOrderCharge;", "charges", "rounding", "tier", "cardNumber", "referenceNo", "Ljava/util/Date;", "createdDatetime", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/hkdlfulfillment/data/model/OrderStatus;DILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/disney/hkdlfulfillment/data/model/FulfillmentQRCode;Ljava/util/List;DLjava/util/List;DLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;)V", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/hkdlfulfillment/data/model/OrderStatus;DILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/disney/hkdlfulfillment/data/model/FulfillmentQRCode;Ljava/util/List;DLjava/util/List;DLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;)Lcom/disney/hkdlfulfillment/data/model/OrderDetailResponse;", "toString", "()Ljava/lang/String;", "hashCode", "()I", C4Constants.LogDomain.DEFAULT, "other", C4Constants.LogDomain.DEFAULT, "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "p", "b", "j", "c", "i", "d", "f", "e", "Lcom/disney/hkdlfulfillment/data/model/OrderStatus;", "q", "()Lcom/disney/hkdlfulfillment/data/model/OrderStatus;", "D", "m", "()D", "g", "I", "h", "k", "Ljava/util/List;", "()Ljava/util/List;", "l", "Lcom/disney/hkdlfulfillment/data/model/FulfillmentQRCode;", "n", "()Lcom/disney/hkdlfulfillment/data/model/FulfillmentQRCode;", "o", "getRounding", "getTier", "r", "getCardNumber", "s", "t", "Ljava/util/Date;", "()Ljava/util/Date;", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class OrderDetailResponse implements Serializable {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final String salesChannel;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final String orderId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final String orderCode;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final String galaxyOrderId;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private final OrderStatus status;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    private final double price;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    private final int itemCount;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    private final String firstName;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    private final String lastName;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    private final String email;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    private final List<FulfillmentOrderProduct> orderItems;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
    private final FulfillmentQRCode qrCode;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
    private final List<FulfillmentOrderDiscount> discounts;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
    private final double originalPrice;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
    private final List<FulfillmentOrderCharge> charges;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata and from toString */
    private final double rounding;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata and from toString */
    private final String tier;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata and from toString */
    private final String cardNumber;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata and from toString */
    private final String referenceNo;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata and from toString */
    private final Date createdDatetime;

    public OrderDetailResponse(@d(name = "salesChannel") String str, @d(name = WebPaymentActivity.INTENT_KEY_ORDER_ID) String str2, @d(name = "orderCode") String str3, @d(name = "galaxyOrderId") String str4, @d(name = "status") OrderStatus orderStatus, @d(name = "price") double d, @d(name = "itemCount") int i, @d(name = "firstName") String str5, @d(name = "lastName") String str6, @d(name = "email") String str7, @d(name = "orderItems") List<FulfillmentOrderProduct> list, @d(name = "qrCode") FulfillmentQRCode fulfillmentQRCode, @d(name = "discounts") List<FulfillmentOrderDiscount> list2, @d(name = "originalPrice") double d2, @d(name = "charges") List<FulfillmentOrderCharge> list3, @d(name = "rounding") double d3, @d(name = "tier") String str8, @d(name = "cardNumber") String str9, @d(name = "referenceNo") String str10, @d(name = "createdDatetime") Date date) {
        Intrinsics.checkNotNullParameter(str, "salesChannel");
        Intrinsics.checkNotNullParameter(str2, WebPaymentActivity.INTENT_KEY_ORDER_ID);
        Intrinsics.checkNotNullParameter(orderStatus, "status");
        Intrinsics.checkNotNullParameter(str5, "firstName");
        Intrinsics.checkNotNullParameter(str6, "lastName");
        Intrinsics.checkNotNullParameter(list, "orderItems");
        Intrinsics.checkNotNullParameter(list2, "discounts");
        Intrinsics.checkNotNullParameter(str10, "referenceNo");
        Intrinsics.checkNotNullParameter(date, "createdDatetime");
        this.salesChannel = str;
        this.orderId = str2;
        this.orderCode = str3;
        this.galaxyOrderId = str4;
        this.status = orderStatus;
        this.price = d;
        this.itemCount = i;
        this.firstName = str5;
        this.lastName = str6;
        this.email = str7;
        this.orderItems = list;
        this.qrCode = fulfillmentQRCode;
        this.discounts = list2;
        this.originalPrice = d2;
        this.charges = list3;
        this.rounding = d3;
        this.tier = str8;
        this.cardNumber = str9;
        this.referenceNo = str10;
        this.createdDatetime = date;
    }

    public final List<FulfillmentOrderCharge> a() {
        return this.charges;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Date getCreatedDatetime() {
        return this.createdDatetime;
    }

    public final List<FulfillmentOrderDiscount> c() {
        return this.discounts;
    }

    public final OrderDetailResponse copy(@d(name = "salesChannel") String salesChannel, @d(name = WebPaymentActivity.INTENT_KEY_ORDER_ID) String orderId, @d(name = "orderCode") String orderCode, @d(name = "galaxyOrderId") String galaxyOrderId, @d(name = "status") OrderStatus status, @d(name = "price") double price, @d(name = "itemCount") int itemCount, @d(name = "firstName") String firstName, @d(name = "lastName") String lastName, @d(name = "email") String email, @d(name = "orderItems") List<FulfillmentOrderProduct> orderItems, @d(name = "qrCode") FulfillmentQRCode qrCode, @d(name = "discounts") List<FulfillmentOrderDiscount> discounts, @d(name = "originalPrice") double originalPrice, @d(name = "charges") List<FulfillmentOrderCharge> charges, @d(name = "rounding") double rounding, @d(name = "tier") String tier, @d(name = "cardNumber") String cardNumber, @d(name = "referenceNo") String referenceNo, @d(name = "createdDatetime") Date createdDatetime) {
        Intrinsics.checkNotNullParameter(salesChannel, "salesChannel");
        Intrinsics.checkNotNullParameter(orderId, WebPaymentActivity.INTENT_KEY_ORDER_ID);
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(firstName, "firstName");
        Intrinsics.checkNotNullParameter(lastName, "lastName");
        Intrinsics.checkNotNullParameter(orderItems, "orderItems");
        Intrinsics.checkNotNullParameter(discounts, "discounts");
        Intrinsics.checkNotNullParameter(referenceNo, "referenceNo");
        Intrinsics.checkNotNullParameter(createdDatetime, "createdDatetime");
        return new OrderDetailResponse(salesChannel, orderId, orderCode, galaxyOrderId, status, price, itemCount, firstName, lastName, email, orderItems, qrCode, discounts, originalPrice, charges, rounding, tier, cardNumber, referenceNo, createdDatetime);
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getFirstName() {
        return this.firstName;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrderDetailResponse)) {
            return false;
        }
        OrderDetailResponse orderDetailResponse = (OrderDetailResponse) other;
        return Intrinsics.areEqual(this.salesChannel, orderDetailResponse.salesChannel) && Intrinsics.areEqual(this.orderId, orderDetailResponse.orderId) && Intrinsics.areEqual(this.orderCode, orderDetailResponse.orderCode) && Intrinsics.areEqual(this.galaxyOrderId, orderDetailResponse.galaxyOrderId) && this.status == orderDetailResponse.status && Double.compare(this.price, orderDetailResponse.price) == 0 && this.itemCount == orderDetailResponse.itemCount && Intrinsics.areEqual(this.firstName, orderDetailResponse.firstName) && Intrinsics.areEqual(this.lastName, orderDetailResponse.lastName) && Intrinsics.areEqual(this.email, orderDetailResponse.email) && Intrinsics.areEqual(this.orderItems, orderDetailResponse.orderItems) && Intrinsics.areEqual(this.qrCode, orderDetailResponse.qrCode) && Intrinsics.areEqual(this.discounts, orderDetailResponse.discounts) && Double.compare(this.originalPrice, orderDetailResponse.originalPrice) == 0 && Intrinsics.areEqual(this.charges, orderDetailResponse.charges) && Double.compare(this.rounding, orderDetailResponse.rounding) == 0 && Intrinsics.areEqual(this.tier, orderDetailResponse.tier) && Intrinsics.areEqual(this.cardNumber, orderDetailResponse.cardNumber) && Intrinsics.areEqual(this.referenceNo, orderDetailResponse.referenceNo) && Intrinsics.areEqual(this.createdDatetime, orderDetailResponse.createdDatetime);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getGalaxyOrderId() {
        return this.galaxyOrderId;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final int getItemCount() {
        return this.itemCount;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getLastName() {
        return this.lastName;
    }

    public int hashCode() {
        int iHashCode = ((this.salesChannel.hashCode() * 31) + this.orderId.hashCode()) * 31;
        String str = this.orderCode;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.galaxyOrderId;
        int iHashCode3 = (((((((((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.status.hashCode()) * 31) + Double.hashCode(this.price)) * 31) + Integer.hashCode(this.itemCount)) * 31) + this.firstName.hashCode()) * 31) + this.lastName.hashCode()) * 31;
        String str3 = this.email;
        int iHashCode4 = (((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.orderItems.hashCode()) * 31;
        FulfillmentQRCode fulfillmentQRCode = this.qrCode;
        int iHashCode5 = (((((iHashCode4 + (fulfillmentQRCode == null ? 0 : fulfillmentQRCode.hashCode())) * 31) + this.discounts.hashCode()) * 31) + Double.hashCode(this.originalPrice)) * 31;
        List<FulfillmentOrderCharge> list = this.charges;
        int iHashCode6 = (((iHashCode5 + (list == null ? 0 : list.hashCode())) * 31) + Double.hashCode(this.rounding)) * 31;
        String str4 = this.tier;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.cardNumber;
        return ((((iHashCode7 + (str5 != null ? str5.hashCode() : 0)) * 31) + this.referenceNo.hashCode()) * 31) + this.createdDatetime.hashCode();
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getOrderCode() {
        return this.orderCode;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    public final List<FulfillmentOrderProduct> k() {
        return this.orderItems;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final double getOriginalPrice() {
        return this.originalPrice;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final double getPrice() {
        return this.price;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final FulfillmentQRCode getQrCode() {
        return this.qrCode;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final String getReferenceNo() {
        return this.referenceNo;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final String getSalesChannel() {
        return this.salesChannel;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final OrderStatus getStatus() {
        return this.status;
    }

    public String toString() {
        return "OrderDetailResponse(salesChannel=" + this.salesChannel + ", orderId=" + this.orderId + ", orderCode=" + this.orderCode + ", galaxyOrderId=" + this.galaxyOrderId + ", status=" + this.status + ", price=" + this.price + ", itemCount=" + this.itemCount + ", firstName=" + this.firstName + ", lastName=" + this.lastName + ", email=" + this.email + ", orderItems=" + this.orderItems + ", qrCode=" + this.qrCode + ", discounts=" + this.discounts + ", originalPrice=" + this.originalPrice + ", charges=" + this.charges + ", rounding=" + this.rounding + ", tier=" + this.tier + ", cardNumber=" + this.cardNumber + ", referenceNo=" + this.referenceNo + ", createdDatetime=" + this.createdDatetime + ")";
    }
}
