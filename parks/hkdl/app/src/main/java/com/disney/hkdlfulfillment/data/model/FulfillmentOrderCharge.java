package com.disney.hkdlfulfillment.data.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.squareup.moshi.d;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ0\u0010\t\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0017\u0010\fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0014\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/disney/hkdlfulfillment/data/model/FulfillmentOrderCharge;", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "chargeName", "chargeCode", C4Constants.LogDomain.DEFAULT, "chargeAmount", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;)V", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;)Lcom/disney/hkdlfulfillment/data/model/FulfillmentOrderCharge;", "toString", "()Ljava/lang/String;", C4Constants.LogDomain.DEFAULT, "hashCode", "()I", "other", C4Constants.LogDomain.DEFAULT, "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "getChargeCode", "c", "Ljava/lang/Double;", "()Ljava/lang/Double;", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class FulfillmentOrderCharge {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final String chargeName;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final String chargeCode;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final Double chargeAmount;

    public FulfillmentOrderCharge(@d(name = "chargeName") String str, @d(name = "chargeCode") String str2, @d(name = "chargeAmount") Double d) {
        Intrinsics.checkNotNullParameter(str, "chargeName");
        Intrinsics.checkNotNullParameter(str2, "chargeCode");
        this.chargeName = str;
        this.chargeCode = str2;
        this.chargeAmount = d;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Double getChargeAmount() {
        return this.chargeAmount;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getChargeName() {
        return this.chargeName;
    }

    public final FulfillmentOrderCharge copy(@d(name = "chargeName") String chargeName, @d(name = "chargeCode") String chargeCode, @d(name = "chargeAmount") Double chargeAmount) {
        Intrinsics.checkNotNullParameter(chargeName, "chargeName");
        Intrinsics.checkNotNullParameter(chargeCode, "chargeCode");
        return new FulfillmentOrderCharge(chargeName, chargeCode, chargeAmount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FulfillmentOrderCharge)) {
            return false;
        }
        FulfillmentOrderCharge fulfillmentOrderCharge = (FulfillmentOrderCharge) other;
        return Intrinsics.areEqual(this.chargeName, fulfillmentOrderCharge.chargeName) && Intrinsics.areEqual(this.chargeCode, fulfillmentOrderCharge.chargeCode) && Intrinsics.areEqual(this.chargeAmount, fulfillmentOrderCharge.chargeAmount);
    }

    public int hashCode() {
        int iHashCode = ((this.chargeName.hashCode() * 31) + this.chargeCode.hashCode()) * 31;
        Double d = this.chargeAmount;
        return iHashCode + (d == null ? 0 : d.hashCode());
    }

    public String toString() {
        return "FulfillmentOrderCharge(chargeName=" + this.chargeName + ", chargeCode=" + this.chargeCode + ", chargeAmount=" + this.chargeAmount + ")";
    }
}
