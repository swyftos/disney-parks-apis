package com.disney.commerce.hkdlcommercelib.domain.entity;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u0017\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0012J:\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001f"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/domain/entity/OrderCreateProductItemDiscountList;", C4Constants.LogDomain.DEFAULT, "discountName", C4Constants.LogDomain.DEFAULT, "discountCode", "discountAmount", C4Constants.LogDomain.DEFAULT, "maRelated", C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Boolean;)V", "getDiscountName", "()Ljava/lang/String;", "getDiscountCode", "getDiscountAmount", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getMaRelated", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Boolean;)Lcom/disney/commerce/hkdlcommercelib/domain/entity/OrderCreateProductItemDiscountList;", "equals", "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class OrderCreateProductItemDiscountList {
    public static final int $stable = 0;
    private final Double discountAmount;
    private final String discountCode;
    private final String discountName;
    private final Boolean maRelated;

    public OrderCreateProductItemDiscountList(String str, String str2, Double d, Boolean bool) {
        Intrinsics.checkNotNullParameter(str, "discountName");
        Intrinsics.checkNotNullParameter(str2, "discountCode");
        this.discountName = str;
        this.discountCode = str2;
        this.discountAmount = d;
        this.maRelated = bool;
    }

    public static /* synthetic */ OrderCreateProductItemDiscountList copy$default(OrderCreateProductItemDiscountList orderCreateProductItemDiscountList, String str, String str2, Double d, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orderCreateProductItemDiscountList.discountName;
        }
        if ((i & 2) != 0) {
            str2 = orderCreateProductItemDiscountList.discountCode;
        }
        if ((i & 4) != 0) {
            d = orderCreateProductItemDiscountList.discountAmount;
        }
        if ((i & 8) != 0) {
            bool = orderCreateProductItemDiscountList.maRelated;
        }
        return orderCreateProductItemDiscountList.copy(str, str2, d, bool);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDiscountName() {
        return this.discountName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDiscountCode() {
        return this.discountCode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Double getDiscountAmount() {
        return this.discountAmount;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getMaRelated() {
        return this.maRelated;
    }

    public final OrderCreateProductItemDiscountList copy(String discountName, String discountCode, Double discountAmount, Boolean maRelated) {
        Intrinsics.checkNotNullParameter(discountName, "discountName");
        Intrinsics.checkNotNullParameter(discountCode, "discountCode");
        return new OrderCreateProductItemDiscountList(discountName, discountCode, discountAmount, maRelated);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrderCreateProductItemDiscountList)) {
            return false;
        }
        OrderCreateProductItemDiscountList orderCreateProductItemDiscountList = (OrderCreateProductItemDiscountList) other;
        return Intrinsics.areEqual(this.discountName, orderCreateProductItemDiscountList.discountName) && Intrinsics.areEqual(this.discountCode, orderCreateProductItemDiscountList.discountCode) && Intrinsics.areEqual(this.discountAmount, orderCreateProductItemDiscountList.discountAmount) && Intrinsics.areEqual(this.maRelated, orderCreateProductItemDiscountList.maRelated);
    }

    public final Double getDiscountAmount() {
        return this.discountAmount;
    }

    public final String getDiscountCode() {
        return this.discountCode;
    }

    public final String getDiscountName() {
        return this.discountName;
    }

    public final Boolean getMaRelated() {
        return this.maRelated;
    }

    public int hashCode() {
        int iHashCode = ((this.discountName.hashCode() * 31) + this.discountCode.hashCode()) * 31;
        Double d = this.discountAmount;
        int iHashCode2 = (iHashCode + (d == null ? 0 : d.hashCode())) * 31;
        Boolean bool = this.maRelated;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        return "OrderCreateProductItemDiscountList(discountName=" + this.discountName + ", discountCode=" + this.discountCode + ", discountAmount=" + this.discountAmount + ", maRelated=" + this.maRelated + ")";
    }
}
