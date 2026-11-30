package jl;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: jl.j, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001b\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u001d\u0010\u000eR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\n\u0010$¨\u0006%"}, d2 = {"Ljl/j;", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "productType", "productSubType", "itemName", "productCode", C4Constants.LogDomain.DEFAULT, "unitPriceAdjustment", C4Constants.LogDomain.DEFAULT, "isOptional", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DZ)V", "toString", "()Ljava/lang/String;", C4Constants.LogDomain.DEFAULT, "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getProductType", "b", "getProductSubType", "c", "getItemName", "d", "getProductCode", "e", "D", "getUnitPriceAdjustment", "()D", "f", "Z", "()Z", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class OrderProductItem {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final String productType;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final String productSubType;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final String itemName;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final String productCode;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private final double unitPriceAdjustment;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    private final boolean isOptional;

    public OrderProductItem(String str, String str2, String str3, String str4, double d, boolean z) {
        Intrinsics.checkNotNullParameter(str, "productType");
        Intrinsics.checkNotNullParameter(str2, "productSubType");
        Intrinsics.checkNotNullParameter(str3, "itemName");
        Intrinsics.checkNotNullParameter(str4, "productCode");
        this.productType = str;
        this.productSubType = str2;
        this.itemName = str3;
        this.productCode = str4;
        this.unitPriceAdjustment = d;
        this.isOptional = z;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrderProductItem)) {
            return false;
        }
        OrderProductItem orderProductItem = (OrderProductItem) other;
        return Intrinsics.areEqual(this.productType, orderProductItem.productType) && Intrinsics.areEqual(this.productSubType, orderProductItem.productSubType) && Intrinsics.areEqual(this.itemName, orderProductItem.itemName) && Intrinsics.areEqual(this.productCode, orderProductItem.productCode) && Double.compare(this.unitPriceAdjustment, orderProductItem.unitPriceAdjustment) == 0 && this.isOptional == orderProductItem.isOptional;
    }

    public int hashCode() {
        return (((((((((this.productType.hashCode() * 31) + this.productSubType.hashCode()) * 31) + this.itemName.hashCode()) * 31) + this.productCode.hashCode()) * 31) + Double.hashCode(this.unitPriceAdjustment)) * 31) + Boolean.hashCode(this.isOptional);
    }

    public String toString() {
        return "OrderProductItem(productType=" + this.productType + ", productSubType=" + this.productSubType + ", itemName=" + this.itemName + ", productCode=" + this.productCode + ", unitPriceAdjustment=" + this.unitPriceAdjustment + ", isOptional=" + this.isOptional + ")";
    }
}
