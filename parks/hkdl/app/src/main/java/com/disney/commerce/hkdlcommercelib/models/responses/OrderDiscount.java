package com.disney.commerce.hkdlcommercelib.models.responses;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u0010\u0010\u001a\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0014JF\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\t2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0005HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u0012\u0010\rR\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014¨\u0006\""}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/models/responses/OrderDiscount;", C4Constants.LogDomain.DEFAULT, "originalAmount", C4Constants.LogDomain.DEFAULT, "discountName", C4Constants.LogDomain.DEFAULT, "discountCode", "discountAmount", "maRelated", C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Boolean;)V", "getOriginalAmount", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getDiscountName", "()Ljava/lang/String;", "getDiscountCode", "getDiscountAmount", "getMaRelated", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Boolean;)Lcom/disney/commerce/hkdlcommercelib/models/responses/OrderDiscount;", "equals", "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class OrderDiscount {
    public static final int $stable = 0;
    private final Double discountAmount;
    private final String discountCode;
    private final String discountName;
    private final Boolean maRelated;
    private final Double originalAmount;

    public OrderDiscount(Double d, String str, String str2, Double d2, Boolean bool) {
        Intrinsics.checkNotNullParameter(str, "discountName");
        Intrinsics.checkNotNullParameter(str2, "discountCode");
        this.originalAmount = d;
        this.discountName = str;
        this.discountCode = str2;
        this.discountAmount = d2;
        this.maRelated = bool;
    }

    public static /* synthetic */ OrderDiscount copy$default(OrderDiscount orderDiscount, Double d, String str, String str2, Double d2, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            d = orderDiscount.originalAmount;
        }
        if ((i & 2) != 0) {
            str = orderDiscount.discountName;
        }
        if ((i & 4) != 0) {
            str2 = orderDiscount.discountCode;
        }
        if ((i & 8) != 0) {
            d2 = orderDiscount.discountAmount;
        }
        if ((i & 16) != 0) {
            bool = orderDiscount.maRelated;
        }
        Boolean bool2 = bool;
        String str3 = str2;
        return orderDiscount.copy(d, str, str3, d2, bool2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Double getOriginalAmount() {
        return this.originalAmount;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDiscountName() {
        return this.discountName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDiscountCode() {
        return this.discountCode;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Double getDiscountAmount() {
        return this.discountAmount;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getMaRelated() {
        return this.maRelated;
    }

    public final OrderDiscount copy(Double originalAmount, String discountName, String discountCode, Double discountAmount, Boolean maRelated) {
        Intrinsics.checkNotNullParameter(discountName, "discountName");
        Intrinsics.checkNotNullParameter(discountCode, "discountCode");
        return new OrderDiscount(originalAmount, discountName, discountCode, discountAmount, maRelated);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrderDiscount)) {
            return false;
        }
        OrderDiscount orderDiscount = (OrderDiscount) other;
        return Intrinsics.areEqual(this.originalAmount, orderDiscount.originalAmount) && Intrinsics.areEqual(this.discountName, orderDiscount.discountName) && Intrinsics.areEqual(this.discountCode, orderDiscount.discountCode) && Intrinsics.areEqual(this.discountAmount, orderDiscount.discountAmount) && Intrinsics.areEqual(this.maRelated, orderDiscount.maRelated);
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

    public final Double getOriginalAmount() {
        return this.originalAmount;
    }

    public int hashCode() {
        Double d = this.originalAmount;
        int iHashCode = (((((d == null ? 0 : d.hashCode()) * 31) + this.discountName.hashCode()) * 31) + this.discountCode.hashCode()) * 31;
        Double d2 = this.discountAmount;
        int iHashCode2 = (iHashCode + (d2 == null ? 0 : d2.hashCode())) * 31;
        Boolean bool = this.maRelated;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        return "OrderDiscount(originalAmount=" + this.originalAmount + ", discountName=" + this.discountName + ", discountCode=" + this.discountCode + ", discountAmount=" + this.discountAmount + ", maRelated=" + this.maRelated + ")";
    }
}
