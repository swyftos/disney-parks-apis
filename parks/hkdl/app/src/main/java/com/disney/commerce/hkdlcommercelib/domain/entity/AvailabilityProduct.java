package com.disney.commerce.hkdlcommercelib.domain.entity;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/domain/entity/AvailabilityProduct;", C4Constants.LogDomain.DEFAULT, "productId", C4Constants.LogDomain.DEFAULT, "currentDate", "Lcom/disney/commerce/hkdlcommercelib/domain/entity/AvailabilityStatus;", "<init>", "(Ljava/lang/String;Lcom/disney/commerce/hkdlcommercelib/domain/entity/AvailabilityStatus;)V", "getProductId", "()Ljava/lang/String;", "getCurrentDate", "()Lcom/disney/commerce/hkdlcommercelib/domain/entity/AvailabilityStatus;", "component1", "component2", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class AvailabilityProduct {
    public static final int $stable = 0;
    private final AvailabilityStatus currentDate;
    private final String productId;

    public AvailabilityProduct(String str, AvailabilityStatus availabilityStatus) {
        Intrinsics.checkNotNullParameter(str, "productId");
        Intrinsics.checkNotNullParameter(availabilityStatus, "currentDate");
        this.productId = str;
        this.currentDate = availabilityStatus;
    }

    public static /* synthetic */ AvailabilityProduct copy$default(AvailabilityProduct availabilityProduct, String str, AvailabilityStatus availabilityStatus, int i, Object obj) {
        if ((i & 1) != 0) {
            str = availabilityProduct.productId;
        }
        if ((i & 2) != 0) {
            availabilityStatus = availabilityProduct.currentDate;
        }
        return availabilityProduct.copy(str, availabilityStatus);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final AvailabilityStatus getCurrentDate() {
        return this.currentDate;
    }

    public final AvailabilityProduct copy(String productId, AvailabilityStatus currentDate) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(currentDate, "currentDate");
        return new AvailabilityProduct(productId, currentDate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AvailabilityProduct)) {
            return false;
        }
        AvailabilityProduct availabilityProduct = (AvailabilityProduct) other;
        return Intrinsics.areEqual(this.productId, availabilityProduct.productId) && Intrinsics.areEqual(this.currentDate, availabilityProduct.currentDate);
    }

    public final AvailabilityStatus getCurrentDate() {
        return this.currentDate;
    }

    public final String getProductId() {
        return this.productId;
    }

    public int hashCode() {
        return (this.productId.hashCode() * 31) + this.currentDate.hashCode();
    }

    public String toString() {
        return "AvailabilityProduct(productId=" + this.productId + ", currentDate=" + this.currentDate + ")";
    }
}
