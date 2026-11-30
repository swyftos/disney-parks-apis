package com.disney.hkdlfulfillment.data.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import com.squareup.moshi.d;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0019\b\u0087\b\u0018\u00002\u00020\u0001B\u0095\u0001\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0001\u0010\b\u001a\u00020\u0002\u0012\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0001\u0010\n\u001a\u00020\u0002\u0012\b\b\u0001\u0010\f\u001a\u00020\u000b\u0012\b\b\u0001\u0010\r\u001a\u00020\u000b\u0012\b\b\u0001\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0001\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0001\u0010\u0012\u001a\u00020\u0010\u0012\b\b\u0001\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u009e\u0001\u0010\u0017\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00022\b\b\u0003\u0010\u0006\u001a\u00020\u00022\b\b\u0003\u0010\u0007\u001a\u00020\u00022\b\b\u0003\u0010\b\u001a\u00020\u00022\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00022\b\b\u0003\u0010\n\u001a\u00020\u00022\b\b\u0003\u0010\f\u001a\u00020\u000b2\b\b\u0003\u0010\r\u001a\u00020\u000b2\b\b\u0003\u0010\u000f\u001a\u00020\u000e2\b\b\u0003\u0010\u0011\u001a\u00020\u00102\b\b\u0003\u0010\u0012\u001a\u00020\u00102\b\b\u0003\u0010\u0014\u001a\u00020\u0013HÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010\u001aR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\"\u001a\u0004\b$\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\"\u001a\u0004\b%\u0010\u001aR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\"\u001a\u0004\b'\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\"\u001a\u0004\b(\u0010\u001aR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b)\u0010\"\u001a\u0004\b)\u0010\u001aR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b(\u0010\"\u001a\u0004\b&\u0010\u001aR\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010\"\u001a\u0004\b*\u0010\u001aR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0017\u0010\r\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b*\u0010,\u001a\u0004\b/\u0010.R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b+\u0010\u001cR\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b2\u00104R\u0017\u0010\u0012\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b-\u00103\u001a\u0004\b0\u00104R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b/\u00105\u001a\u0004\b!\u00106¨\u00067"}, d2 = {"Lcom/disney/hkdlfulfillment/data/model/FulfillmentOrderProduct;", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, MethodChannelParams.ID, "productCode", "productId", "productType", "productSubType", "productName", "productDescription", "thumbnailUrl", "Ljava/util/Date;", "validFrom", "validUntil", C4Constants.LogDomain.DEFAULT, "quantity", C4Constants.LogDomain.DEFAULT, "unitPrice", "totalPrice", "Lcom/disney/hkdlfulfillment/data/model/FulfillmentOrderProductDetails;", "detail", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;IDDLcom/disney/hkdlfulfillment/data/model/FulfillmentOrderProductDetails;)V", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;IDDLcom/disney/hkdlfulfillment/data/model/FulfillmentOrderProductDetails;)Lcom/disney/hkdlfulfillment/data/model/FulfillmentOrderProduct;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", C4Constants.LogDomain.DEFAULT, "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "c", "e", "d", "h", "g", "f", "j", "i", "Ljava/util/Date;", "m", "()Ljava/util/Date;", "n", "k", "I", "l", "D", "()D", "Lcom/disney/hkdlfulfillment/data/model/FulfillmentOrderProductDetails;", "()Lcom/disney/hkdlfulfillment/data/model/FulfillmentOrderProductDetails;", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class FulfillmentOrderProduct {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final String id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final String productCode;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final String productId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final String productType;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private final String productSubType;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    private final String productName;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    private final String productDescription;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    private final String thumbnailUrl;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    private final Date validFrom;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    private final Date validUntil;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    private final int quantity;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
    private final double unitPrice;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
    private final double totalPrice;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
    private final FulfillmentOrderProductDetails detail;

    public FulfillmentOrderProduct(@d(name = MethodChannelParams.ID) String str, @d(name = "productCode") String str2, @d(name = "productId") String str3, @d(name = "productType") String str4, @d(name = "productSubType") String str5, @d(name = "productName") String str6, @d(name = "productDescription") String str7, @d(name = "thumbnailUrl") String str8, @d(name = "validFrom") Date date, @d(name = "validUntil") Date date2, @d(name = "quantity") int i, @d(name = "unitPrice") double d, @d(name = "totalPrice") double d2, @d(name = "detail") FulfillmentOrderProductDetails fulfillmentOrderProductDetails) {
        Intrinsics.checkNotNullParameter(str, MethodChannelParams.ID);
        Intrinsics.checkNotNullParameter(str2, "productCode");
        Intrinsics.checkNotNullParameter(str3, "productId");
        Intrinsics.checkNotNullParameter(str4, "productType");
        Intrinsics.checkNotNullParameter(str5, "productSubType");
        Intrinsics.checkNotNullParameter(str6, "productName");
        Intrinsics.checkNotNullParameter(str8, "thumbnailUrl");
        Intrinsics.checkNotNullParameter(date, "validFrom");
        Intrinsics.checkNotNullParameter(date2, "validUntil");
        Intrinsics.checkNotNullParameter(fulfillmentOrderProductDetails, "detail");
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
        this.detail = fulfillmentOrderProductDetails;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final FulfillmentOrderProductDetails getDetail() {
        return this.detail;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getProductCode() {
        return this.productCode;
    }

    public final FulfillmentOrderProduct copy(@d(name = MethodChannelParams.ID) String id, @d(name = "productCode") String productCode, @d(name = "productId") String productId, @d(name = "productType") String productType, @d(name = "productSubType") String productSubType, @d(name = "productName") String productName, @d(name = "productDescription") String productDescription, @d(name = "thumbnailUrl") String thumbnailUrl, @d(name = "validFrom") Date validFrom, @d(name = "validUntil") Date validUntil, @d(name = "quantity") int quantity, @d(name = "unitPrice") double unitPrice, @d(name = "totalPrice") double totalPrice, @d(name = "detail") FulfillmentOrderProductDetails detail) {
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
        return new FulfillmentOrderProduct(id, productCode, productId, productType, productSubType, productName, productDescription, thumbnailUrl, validFrom, validUntil, quantity, unitPrice, totalPrice, detail);
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getProductDescription() {
        return this.productDescription;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FulfillmentOrderProduct)) {
            return false;
        }
        FulfillmentOrderProduct fulfillmentOrderProduct = (FulfillmentOrderProduct) other;
        return Intrinsics.areEqual(this.id, fulfillmentOrderProduct.id) && Intrinsics.areEqual(this.productCode, fulfillmentOrderProduct.productCode) && Intrinsics.areEqual(this.productId, fulfillmentOrderProduct.productId) && Intrinsics.areEqual(this.productType, fulfillmentOrderProduct.productType) && Intrinsics.areEqual(this.productSubType, fulfillmentOrderProduct.productSubType) && Intrinsics.areEqual(this.productName, fulfillmentOrderProduct.productName) && Intrinsics.areEqual(this.productDescription, fulfillmentOrderProduct.productDescription) && Intrinsics.areEqual(this.thumbnailUrl, fulfillmentOrderProduct.thumbnailUrl) && Intrinsics.areEqual(this.validFrom, fulfillmentOrderProduct.validFrom) && Intrinsics.areEqual(this.validUntil, fulfillmentOrderProduct.validUntil) && this.quantity == fulfillmentOrderProduct.quantity && Double.compare(this.unitPrice, fulfillmentOrderProduct.unitPrice) == 0 && Double.compare(this.totalPrice, fulfillmentOrderProduct.totalPrice) == 0 && Intrinsics.areEqual(this.detail, fulfillmentOrderProduct.detail);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getProductName() {
        return this.productName;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getProductSubType() {
        return this.productSubType;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getProductType() {
        return this.productType;
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.id.hashCode() * 31) + this.productCode.hashCode()) * 31) + this.productId.hashCode()) * 31) + this.productType.hashCode()) * 31) + this.productSubType.hashCode()) * 31) + this.productName.hashCode()) * 31;
        String str = this.productDescription;
        return ((((((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.thumbnailUrl.hashCode()) * 31) + this.validFrom.hashCode()) * 31) + this.validUntil.hashCode()) * 31) + Integer.hashCode(this.quantity)) * 31) + Double.hashCode(this.unitPrice)) * 31) + Double.hashCode(this.totalPrice)) * 31) + this.detail.hashCode();
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final int getQuantity() {
        return this.quantity;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getThumbnailUrl() {
        return this.thumbnailUrl;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final double getTotalPrice() {
        return this.totalPrice;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final double getUnitPrice() {
        return this.unitPrice;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final Date getValidFrom() {
        return this.validFrom;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final Date getValidUntil() {
        return this.validUntil;
    }

    public String toString() {
        return "FulfillmentOrderProduct(id=" + this.id + ", productCode=" + this.productCode + ", productId=" + this.productId + ", productType=" + this.productType + ", productSubType=" + this.productSubType + ", productName=" + this.productName + ", productDescription=" + this.productDescription + ", thumbnailUrl=" + this.thumbnailUrl + ", validFrom=" + this.validFrom + ", validUntil=" + this.validUntil + ", quantity=" + this.quantity + ", unitPrice=" + this.unitPrice + ", totalPrice=" + this.totalPrice + ", detail=" + this.detail + ")";
    }
}
