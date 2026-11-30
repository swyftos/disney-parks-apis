package com.disney.commerce.hkdlcommercelib.domain.entity;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/domain/entity/OrderCreatePriceVoucherEligibility;", C4Constants.LogDomain.DEFAULT, "eligibilityId", C4Constants.LogDomain.DEFAULT, "eligibilityTypeId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getEligibilityId", "()Ljava/lang/String;", "getEligibilityTypeId", "component1", "component2", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class OrderCreatePriceVoucherEligibility {
    public static final int $stable = 0;
    private final String eligibilityId;
    private final String eligibilityTypeId;

    public OrderCreatePriceVoucherEligibility(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "eligibilityId");
        Intrinsics.checkNotNullParameter(str2, "eligibilityTypeId");
        this.eligibilityId = str;
        this.eligibilityTypeId = str2;
    }

    public static /* synthetic */ OrderCreatePriceVoucherEligibility copy$default(OrderCreatePriceVoucherEligibility orderCreatePriceVoucherEligibility, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orderCreatePriceVoucherEligibility.eligibilityId;
        }
        if ((i & 2) != 0) {
            str2 = orderCreatePriceVoucherEligibility.eligibilityTypeId;
        }
        return orderCreatePriceVoucherEligibility.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEligibilityId() {
        return this.eligibilityId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEligibilityTypeId() {
        return this.eligibilityTypeId;
    }

    public final OrderCreatePriceVoucherEligibility copy(String eligibilityId, String eligibilityTypeId) {
        Intrinsics.checkNotNullParameter(eligibilityId, "eligibilityId");
        Intrinsics.checkNotNullParameter(eligibilityTypeId, "eligibilityTypeId");
        return new OrderCreatePriceVoucherEligibility(eligibilityId, eligibilityTypeId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrderCreatePriceVoucherEligibility)) {
            return false;
        }
        OrderCreatePriceVoucherEligibility orderCreatePriceVoucherEligibility = (OrderCreatePriceVoucherEligibility) other;
        return Intrinsics.areEqual(this.eligibilityId, orderCreatePriceVoucherEligibility.eligibilityId) && Intrinsics.areEqual(this.eligibilityTypeId, orderCreatePriceVoucherEligibility.eligibilityTypeId);
    }

    public final String getEligibilityId() {
        return this.eligibilityId;
    }

    public final String getEligibilityTypeId() {
        return this.eligibilityTypeId;
    }

    public int hashCode() {
        return (this.eligibilityId.hashCode() * 31) + this.eligibilityTypeId.hashCode();
    }

    public String toString() {
        return "OrderCreatePriceVoucherEligibility(eligibilityId=" + this.eligibilityId + ", eligibilityTypeId=" + this.eligibilityTypeId + ")";
    }
}
