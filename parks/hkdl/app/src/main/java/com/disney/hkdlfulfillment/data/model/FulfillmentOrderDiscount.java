package com.disney.hkdlfulfillment.data.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.squareup.moshi.d;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0004\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJH\u0010\f\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00042\b\b\u0003\u0010\u0006\u001a\u00020\u00042\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001b\u001a\u0004\b\u001a\u0010\u000fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0017\u001a\u0004\b\u0016\u0010\u0019R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001d\u0010 ¨\u0006!"}, d2 = {"Lcom/disney/hkdlfulfillment/data/model/FulfillmentOrderDiscount;", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "originalAmount", C4Constants.LogDomain.DEFAULT, "discountName", "discountCode", "discountAmount", C4Constants.LogDomain.DEFAULT, "maRelated", "<init>", "(Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Boolean;)V", "copy", "(Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Boolean;)Lcom/disney/hkdlfulfillment/data/model/FulfillmentOrderDiscount;", "toString", "()Ljava/lang/String;", C4Constants.LogDomain.DEFAULT, "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/Double;", "getOriginalAmount", "()Ljava/lang/Double;", "b", "Ljava/lang/String;", "c", "d", "e", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class FulfillmentOrderDiscount {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final Double originalAmount;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final String discountName;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final String discountCode;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final Double discountAmount;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private final Boolean maRelated;

    public FulfillmentOrderDiscount(@d(name = "originalAmount") Double d, @d(name = "discountName") String str, @d(name = "discountCode") String str2, @d(name = "discountAmount") Double d2, @d(name = "maRelated") Boolean bool) {
        Intrinsics.checkNotNullParameter(str, "discountName");
        Intrinsics.checkNotNullParameter(str2, "discountCode");
        this.originalAmount = d;
        this.discountName = str;
        this.discountCode = str2;
        this.discountAmount = d2;
        this.maRelated = bool;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Double getDiscountAmount() {
        return this.discountAmount;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getDiscountCode() {
        return this.discountCode;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getDiscountName() {
        return this.discountName;
    }

    public final FulfillmentOrderDiscount copy(@d(name = "originalAmount") Double originalAmount, @d(name = "discountName") String discountName, @d(name = "discountCode") String discountCode, @d(name = "discountAmount") Double discountAmount, @d(name = "maRelated") Boolean maRelated) {
        Intrinsics.checkNotNullParameter(discountName, "discountName");
        Intrinsics.checkNotNullParameter(discountCode, "discountCode");
        return new FulfillmentOrderDiscount(originalAmount, discountName, discountCode, discountAmount, maRelated);
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Boolean getMaRelated() {
        return this.maRelated;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FulfillmentOrderDiscount)) {
            return false;
        }
        FulfillmentOrderDiscount fulfillmentOrderDiscount = (FulfillmentOrderDiscount) other;
        return Intrinsics.areEqual(this.originalAmount, fulfillmentOrderDiscount.originalAmount) && Intrinsics.areEqual(this.discountName, fulfillmentOrderDiscount.discountName) && Intrinsics.areEqual(this.discountCode, fulfillmentOrderDiscount.discountCode) && Intrinsics.areEqual(this.discountAmount, fulfillmentOrderDiscount.discountAmount) && Intrinsics.areEqual(this.maRelated, fulfillmentOrderDiscount.maRelated);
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
        return "FulfillmentOrderDiscount(originalAmount=" + this.originalAmount + ", discountName=" + this.discountName + ", discountCode=" + this.discountCode + ", discountAmount=" + this.discountAmount + ", maRelated=" + this.maRelated + ")";
    }
}
