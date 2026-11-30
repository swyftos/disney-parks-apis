package jl;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: jl.a, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0010\u0010\b¨\u0006\u0013"}, d2 = {"Ljl/a;", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "pickUpLocation", "fulfillmentLocation", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", C4Constants.LogDomain.DEFAULT, "hashCode", "()I", "other", C4Constants.LogDomain.DEFAULT, "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class FulfillmentLocationDisplayModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final String pickUpLocation;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final String fulfillmentLocation;

    /* JADX WARN: Illegal instructions before constructor call */
    public FulfillmentLocationDisplayModel() {
        String str = null;
        this(str, str, 3, str);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getFulfillmentLocation() {
        return this.fulfillmentLocation;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getPickUpLocation() {
        return this.pickUpLocation;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FulfillmentLocationDisplayModel)) {
            return false;
        }
        FulfillmentLocationDisplayModel fulfillmentLocationDisplayModel = (FulfillmentLocationDisplayModel) other;
        return Intrinsics.areEqual(this.pickUpLocation, fulfillmentLocationDisplayModel.pickUpLocation) && Intrinsics.areEqual(this.fulfillmentLocation, fulfillmentLocationDisplayModel.fulfillmentLocation);
    }

    public int hashCode() {
        return (this.pickUpLocation.hashCode() * 31) + this.fulfillmentLocation.hashCode();
    }

    public String toString() {
        return "FulfillmentLocationDisplayModel(pickUpLocation=" + this.pickUpLocation + ", fulfillmentLocation=" + this.fulfillmentLocation + ")";
    }

    public FulfillmentLocationDisplayModel(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "pickUpLocation");
        Intrinsics.checkNotNullParameter(str2, "fulfillmentLocation");
        this.pickUpLocation = str;
        this.fulfillmentLocation = str2;
    }

    public /* synthetic */ FulfillmentLocationDisplayModel(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? C4Constants.LogDomain.DEFAULT : str, (i & 2) != 0 ? C4Constants.LogDomain.DEFAULT : str2);
    }
}
