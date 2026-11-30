package com.disney.commerce.hkdlcommercelib.domain.entity;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\t\u0010\u001c\u001a\u00020\tHÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u000bHÆ\u0003JC\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\tHÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006$"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/domain/entity/OrderCreateProductItemData;", C4Constants.LogDomain.DEFAULT, "referenceId", C4Constants.LogDomain.DEFAULT, "signature", "detail", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/domain/entity/BasketCreateProductDetailData;", "quantity", C4Constants.LogDomain.DEFAULT, "price", "Lcom/disney/commerce/hkdlcommercelib/domain/entity/OrderCreateProductItemPrice;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ILcom/disney/commerce/hkdlcommercelib/domain/entity/OrderCreateProductItemPrice;)V", "getReferenceId", "()Ljava/lang/String;", "getSignature", "getDetail", "()Ljava/util/List;", "getQuantity", "()I", "getPrice", "()Lcom/disney/commerce/hkdlcommercelib/domain/entity/OrderCreateProductItemPrice;", "setPrice", "(Lcom/disney/commerce/hkdlcommercelib/domain/entity/OrderCreateProductItemPrice;)V", "component1", "component2", "component3", "component4", "component5", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class OrderCreateProductItemData {
    public static final int $stable = 8;
    private final List<BasketCreateProductDetailData> detail;
    private OrderCreateProductItemPrice price;
    private final int quantity;
    private final String referenceId;
    private final String signature;

    public OrderCreateProductItemData(String str, String str2, List<BasketCreateProductDetailData> list, int i, OrderCreateProductItemPrice orderCreateProductItemPrice) {
        Intrinsics.checkNotNullParameter(str, "referenceId");
        Intrinsics.checkNotNullParameter(str2, "signature");
        Intrinsics.checkNotNullParameter(list, "detail");
        this.referenceId = str;
        this.signature = str2;
        this.detail = list;
        this.quantity = i;
        this.price = orderCreateProductItemPrice;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrderCreateProductItemData copy$default(OrderCreateProductItemData orderCreateProductItemData, String str, String str2, List list, int i, OrderCreateProductItemPrice orderCreateProductItemPrice, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = orderCreateProductItemData.referenceId;
        }
        if ((i2 & 2) != 0) {
            str2 = orderCreateProductItemData.signature;
        }
        if ((i2 & 4) != 0) {
            list = orderCreateProductItemData.detail;
        }
        if ((i2 & 8) != 0) {
            i = orderCreateProductItemData.quantity;
        }
        if ((i2 & 16) != 0) {
            orderCreateProductItemPrice = orderCreateProductItemData.price;
        }
        OrderCreateProductItemPrice orderCreateProductItemPrice2 = orderCreateProductItemPrice;
        List list2 = list;
        return orderCreateProductItemData.copy(str, str2, list2, i, orderCreateProductItemPrice2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getReferenceId() {
        return this.referenceId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSignature() {
        return this.signature;
    }

    public final List<BasketCreateProductDetailData> component3() {
        return this.detail;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getQuantity() {
        return this.quantity;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final OrderCreateProductItemPrice getPrice() {
        return this.price;
    }

    public final OrderCreateProductItemData copy(String referenceId, String signature, List<BasketCreateProductDetailData> detail, int quantity, OrderCreateProductItemPrice price) {
        Intrinsics.checkNotNullParameter(referenceId, "referenceId");
        Intrinsics.checkNotNullParameter(signature, "signature");
        Intrinsics.checkNotNullParameter(detail, "detail");
        return new OrderCreateProductItemData(referenceId, signature, detail, quantity, price);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrderCreateProductItemData)) {
            return false;
        }
        OrderCreateProductItemData orderCreateProductItemData = (OrderCreateProductItemData) other;
        return Intrinsics.areEqual(this.referenceId, orderCreateProductItemData.referenceId) && Intrinsics.areEqual(this.signature, orderCreateProductItemData.signature) && Intrinsics.areEqual(this.detail, orderCreateProductItemData.detail) && this.quantity == orderCreateProductItemData.quantity && Intrinsics.areEqual(this.price, orderCreateProductItemData.price);
    }

    public final List<BasketCreateProductDetailData> getDetail() {
        return this.detail;
    }

    public final OrderCreateProductItemPrice getPrice() {
        return this.price;
    }

    public final int getQuantity() {
        return this.quantity;
    }

    public final String getReferenceId() {
        return this.referenceId;
    }

    public final String getSignature() {
        return this.signature;
    }

    public int hashCode() {
        int iHashCode = ((((((this.referenceId.hashCode() * 31) + this.signature.hashCode()) * 31) + this.detail.hashCode()) * 31) + Integer.hashCode(this.quantity)) * 31;
        OrderCreateProductItemPrice orderCreateProductItemPrice = this.price;
        return iHashCode + (orderCreateProductItemPrice == null ? 0 : orderCreateProductItemPrice.hashCode());
    }

    public final void setPrice(OrderCreateProductItemPrice orderCreateProductItemPrice) {
        this.price = orderCreateProductItemPrice;
    }

    public String toString() {
        return "OrderCreateProductItemData(referenceId=" + this.referenceId + ", signature=" + this.signature + ", detail=" + this.detail + ", quantity=" + this.quantity + ", price=" + this.price + ")";
    }
}
