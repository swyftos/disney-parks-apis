package jl;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: jl.h, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b,\b\u0087\b\u0018\u00002\u00020\u0001B\u008d\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u0002\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010\u001f\u001a\u00020\u00162\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010\u001bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\"\u001a\u0004\b%\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\"\u001a\u0004\b&\u0010\u001bR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010\"\u001a\u0004\b(\u0010\u001bR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b)\u0010\"\u001a\u0004\b*\u0010\u001bR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b+\u0010\"\u001a\u0004\b'\u0010\u001bR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b,\u0010\"\u001a\u0004\b-\u0010\u001bR\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b.\u0010\"\u001a\u0004\b+\u0010\u001bR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0017\u0010\r\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b3\u00100\u001a\u0004\b.\u00102R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b)\u0010\u001dR\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u0017\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b:\u0010\"\u001a\u0004\b,\u0010\u001bR\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b!\u0010=R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b>\u0010\"\u001a\u0004\b$\u0010\u001bR\u0017\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\b/\u0010A¨\u0006B"}, d2 = {"Ljl/h;", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, MethodChannelParams.ID, "productCode", "productId", "productType", "productSubType", "productName", "productDescription", "thumbnailUrl", "Ljava/util/Date;", "validFrom", "validUntil", C4Constants.LogDomain.DEFAULT, "quantity", C4Constants.LogDomain.DEFAULT, "unitPrice", "totalPrice", "Ljl/i;", "detail", "itemOption", C4Constants.LogDomain.DEFAULT, "isProjectRalph", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;IDLjava/lang/String;Ljl/i;Ljava/lang/String;Z)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getId", "b", "c", "getProductId", "d", "getProductType", "e", "getProductSubType", "f", "g", "getProductDescription", "h", "i", "Ljava/util/Date;", "getValidFrom", "()Ljava/util/Date;", "j", "k", "I", "l", "D", "getUnitPrice", "()D", "m", "n", "Ljl/i;", "()Ljl/i;", "o", "p", "Z", "()Z", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class OrderProduct {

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
    private final String totalPrice;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
    private final OrderProductDetails detail;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
    private final String itemOption;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata and from toString */
    private final boolean isProjectRalph;

    public OrderProduct(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Date date, Date date2, int i, double d, String str9, OrderProductDetails orderProductDetails, String str10, boolean z) {
        Intrinsics.checkNotNullParameter(str, MethodChannelParams.ID);
        Intrinsics.checkNotNullParameter(str2, "productCode");
        Intrinsics.checkNotNullParameter(str3, "productId");
        Intrinsics.checkNotNullParameter(str4, "productType");
        Intrinsics.checkNotNullParameter(str5, "productSubType");
        Intrinsics.checkNotNullParameter(str6, "productName");
        Intrinsics.checkNotNullParameter(str8, "thumbnailUrl");
        Intrinsics.checkNotNullParameter(date, "validFrom");
        Intrinsics.checkNotNullParameter(date2, "validUntil");
        Intrinsics.checkNotNullParameter(str9, "totalPrice");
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
        this.totalPrice = str9;
        this.detail = orderProductDetails;
        this.itemOption = str10;
        this.isProjectRalph = z;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final OrderProductDetails getDetail() {
        return this.detail;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getItemOption() {
        return this.itemOption;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getProductCode() {
        return this.productCode;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getProductName() {
        return this.productName;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getQuantity() {
        return this.quantity;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrderProduct)) {
            return false;
        }
        OrderProduct orderProduct = (OrderProduct) other;
        return Intrinsics.areEqual(this.id, orderProduct.id) && Intrinsics.areEqual(this.productCode, orderProduct.productCode) && Intrinsics.areEqual(this.productId, orderProduct.productId) && Intrinsics.areEqual(this.productType, orderProduct.productType) && Intrinsics.areEqual(this.productSubType, orderProduct.productSubType) && Intrinsics.areEqual(this.productName, orderProduct.productName) && Intrinsics.areEqual(this.productDescription, orderProduct.productDescription) && Intrinsics.areEqual(this.thumbnailUrl, orderProduct.thumbnailUrl) && Intrinsics.areEqual(this.validFrom, orderProduct.validFrom) && Intrinsics.areEqual(this.validUntil, orderProduct.validUntil) && this.quantity == orderProduct.quantity && Double.compare(this.unitPrice, orderProduct.unitPrice) == 0 && Intrinsics.areEqual(this.totalPrice, orderProduct.totalPrice) && Intrinsics.areEqual(this.detail, orderProduct.detail) && Intrinsics.areEqual(this.itemOption, orderProduct.itemOption) && this.isProjectRalph == orderProduct.isProjectRalph;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getThumbnailUrl() {
        return this.thumbnailUrl;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getTotalPrice() {
        return this.totalPrice;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final Date getValidUntil() {
        return this.validUntil;
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.id.hashCode() * 31) + this.productCode.hashCode()) * 31) + this.productId.hashCode()) * 31) + this.productType.hashCode()) * 31) + this.productSubType.hashCode()) * 31) + this.productName.hashCode()) * 31;
        String str = this.productDescription;
        int iHashCode2 = (((((((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.thumbnailUrl.hashCode()) * 31) + this.validFrom.hashCode()) * 31) + this.validUntil.hashCode()) * 31) + Integer.hashCode(this.quantity)) * 31) + Double.hashCode(this.unitPrice)) * 31) + this.totalPrice.hashCode()) * 31) + this.detail.hashCode()) * 31;
        String str2 = this.itemOption;
        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Boolean.hashCode(this.isProjectRalph);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final boolean getIsProjectRalph() {
        return this.isProjectRalph;
    }

    public String toString() {
        return "OrderProduct(id=" + this.id + ", productCode=" + this.productCode + ", productId=" + this.productId + ", productType=" + this.productType + ", productSubType=" + this.productSubType + ", productName=" + this.productName + ", productDescription=" + this.productDescription + ", thumbnailUrl=" + this.thumbnailUrl + ", validFrom=" + this.validFrom + ", validUntil=" + this.validUntil + ", quantity=" + this.quantity + ", unitPrice=" + this.unitPrice + ", totalPrice=" + this.totalPrice + ", detail=" + this.detail + ", itemOption=" + this.itemOption + ", isProjectRalph=" + this.isProjectRalph + ")";
    }
}
