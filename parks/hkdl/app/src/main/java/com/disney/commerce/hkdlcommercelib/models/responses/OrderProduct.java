package com.disney.commerce.hkdlcommercelib.models.responses;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001By\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0013\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\t\u00102\u001a\u00020\fHÆ\u0003J\t\u00103\u001a\u00020\fHÆ\u0003J\t\u00104\u001a\u00020\u000fHÆ\u0003J\t\u00105\u001a\u00020\u0011HÆ\u0003J\t\u00106\u001a\u00020\u0011HÆ\u0003J\t\u00107\u001a\u00020\u0014HÆ\u0003J\u0097\u0001\u00108\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u0014HÆ\u0001J\u0013\u00109\u001a\u00020:2\b\u0010;\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010<\u001a\u00020\u000fHÖ\u0001J\t\u0010=\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0018R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0018R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0018R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0018R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\r\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010!R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\u0012\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b'\u0010&R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)¨\u0006>"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/models/responses/OrderProduct;", C4Constants.LogDomain.DEFAULT, MethodChannelParams.ID, C4Constants.LogDomain.DEFAULT, "productCode", "productId", "productType", "productSubType", "productName", "productDescription", "thumbnailUrl", "validFrom", "Ljava/util/Date;", "validUntil", "quantity", C4Constants.LogDomain.DEFAULT, "unitPrice", C4Constants.LogDomain.DEFAULT, "totalPrice", "detail", "Lcom/disney/commerce/hkdlcommercelib/models/responses/OrderProductDetails;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;IDDLcom/disney/commerce/hkdlcommercelib/models/responses/OrderProductDetails;)V", "getId", "()Ljava/lang/String;", "getProductCode", "getProductId", "getProductType", "getProductSubType", "getProductName", "getProductDescription", "getThumbnailUrl", "getValidFrom", "()Ljava/util/Date;", "getValidUntil", "getQuantity", "()I", "getUnitPrice", "()D", "getTotalPrice", "getDetail", "()Lcom/disney/commerce/hkdlcommercelib/models/responses/OrderProductDetails;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class OrderProduct {
    public static final int $stable = 8;
    private final OrderProductDetails detail;
    private final String id;
    private final String productCode;
    private final String productDescription;
    private final String productId;
    private final String productName;
    private final String productSubType;
    private final String productType;
    private final int quantity;
    private final String thumbnailUrl;
    private final double totalPrice;
    private final double unitPrice;
    private final Date validFrom;
    private final Date validUntil;

    public OrderProduct(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Date date, Date date2, int i, double d, double d2, OrderProductDetails orderProductDetails) {
        Intrinsics.checkNotNullParameter(str, MethodChannelParams.ID);
        Intrinsics.checkNotNullParameter(str2, "productCode");
        Intrinsics.checkNotNullParameter(str3, "productId");
        Intrinsics.checkNotNullParameter(str4, "productType");
        Intrinsics.checkNotNullParameter(str5, "productSubType");
        Intrinsics.checkNotNullParameter(str6, "productName");
        Intrinsics.checkNotNullParameter(str8, "thumbnailUrl");
        Intrinsics.checkNotNullParameter(date, "validFrom");
        Intrinsics.checkNotNullParameter(date2, "validUntil");
        Intrinsics.checkNotNullParameter(orderProductDetails, "detail");
        this.id = str;
        this.productCode = str2;
        this.productId = str3;
        this.productType = str4;
        this.productSubType = str5;
        this.productName = str6;
        this.productDescription = str7;
        this.thumbnailUrl = str8;
        this.validFrom = date;
        this.validUntil = date2;
        this.quantity = i;
        this.unitPrice = d;
        this.totalPrice = d2;
        this.detail = orderProductDetails;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Date getValidUntil() {
        return this.validUntil;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getQuantity() {
        return this.quantity;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final double getUnitPrice() {
        return this.unitPrice;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final double getTotalPrice() {
        return this.totalPrice;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final OrderProductDetails getDetail() {
        return this.detail;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getProductCode() {
        return this.productCode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getProductType() {
        return this.productType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getProductSubType() {
        return this.productSubType;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getProductName() {
        return this.productName;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getProductDescription() {
        return this.productDescription;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getThumbnailUrl() {
        return this.thumbnailUrl;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Date getValidFrom() {
        return this.validFrom;
    }

    public final OrderProduct copy(String id, String productCode, String productId, String productType, String productSubType, String productName, String productDescription, String thumbnailUrl, Date validFrom, Date validUntil, int quantity, double unitPrice, double totalPrice, OrderProductDetails detail) {
        Intrinsics.checkNotNullParameter(id, MethodChannelParams.ID);
        Intrinsics.checkNotNullParameter(productCode, "productCode");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(productType, "productType");
        Intrinsics.checkNotNullParameter(productSubType, "productSubType");
        Intrinsics.checkNotNullParameter(productName, "productName");
        Intrinsics.checkNotNullParameter(thumbnailUrl, "thumbnailUrl");
        Intrinsics.checkNotNullParameter(validFrom, "validFrom");
        Intrinsics.checkNotNullParameter(validUntil, "validUntil");
        Intrinsics.checkNotNullParameter(detail, "detail");
        return new OrderProduct(id, productCode, productId, productType, productSubType, productName, productDescription, thumbnailUrl, validFrom, validUntil, quantity, unitPrice, totalPrice, detail);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrderProduct)) {
            return false;
        }
        OrderProduct orderProduct = (OrderProduct) other;
        return Intrinsics.areEqual(this.id, orderProduct.id) && Intrinsics.areEqual(this.productCode, orderProduct.productCode) && Intrinsics.areEqual(this.productId, orderProduct.productId) && Intrinsics.areEqual(this.productType, orderProduct.productType) && Intrinsics.areEqual(this.productSubType, orderProduct.productSubType) && Intrinsics.areEqual(this.productName, orderProduct.productName) && Intrinsics.areEqual(this.productDescription, orderProduct.productDescription) && Intrinsics.areEqual(this.thumbnailUrl, orderProduct.thumbnailUrl) && Intrinsics.areEqual(this.validFrom, orderProduct.validFrom) && Intrinsics.areEqual(this.validUntil, orderProduct.validUntil) && this.quantity == orderProduct.quantity && Double.compare(this.unitPrice, orderProduct.unitPrice) == 0 && Double.compare(this.totalPrice, orderProduct.totalPrice) == 0 && Intrinsics.areEqual(this.detail, orderProduct.detail);
    }

    public final OrderProductDetails getDetail() {
        return this.detail;
    }

    public final String getId() {
        return this.id;
    }

    public final String getProductCode() {
        return this.productCode;
    }

    public final String getProductDescription() {
        return this.productDescription;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final String getProductName() {
        return this.productName;
    }

    public final String getProductSubType() {
        return this.productSubType;
    }

    public final String getProductType() {
        return this.productType;
    }

    public final int getQuantity() {
        return this.quantity;
    }

    public final String getThumbnailUrl() {
        return this.thumbnailUrl;
    }

    public final double getTotalPrice() {
        return this.totalPrice;
    }

    public final double getUnitPrice() {
        return this.unitPrice;
    }

    public final Date getValidFrom() {
        return this.validFrom;
    }

    public final Date getValidUntil() {
        return this.validUntil;
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.id.hashCode() * 31) + this.productCode.hashCode()) * 31) + this.productId.hashCode()) * 31) + this.productType.hashCode()) * 31) + this.productSubType.hashCode()) * 31) + this.productName.hashCode()) * 31;
        String str = this.productDescription;
        return ((((((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.thumbnailUrl.hashCode()) * 31) + this.validFrom.hashCode()) * 31) + this.validUntil.hashCode()) * 31) + Integer.hashCode(this.quantity)) * 31) + Double.hashCode(this.unitPrice)) * 31) + Double.hashCode(this.totalPrice)) * 31) + this.detail.hashCode();
    }

    public String toString() {
        return "OrderProduct(id=" + this.id + ", productCode=" + this.productCode + ", productId=" + this.productId + ", productType=" + this.productType + ", productSubType=" + this.productSubType + ", productName=" + this.productName + ", productDescription=" + this.productDescription + ", thumbnailUrl=" + this.thumbnailUrl + ", validFrom=" + this.validFrom + ", validUntil=" + this.validUntil + ", quantity=" + this.quantity + ", unitPrice=" + this.unitPrice + ", totalPrice=" + this.totalPrice + ", detail=" + this.detail + ")";
    }
}
