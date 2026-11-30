package i50;

import com.disney.wdpro.service.analytics.new_relic.NewRelicUtils;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: i50.t, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0004R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u000e\u001a\u0004\b\u0011\u0010\u0004R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u001b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001c\u0010\u001a¨\u0006\u001d"}, d2 = {"Li50/t;", "Ljava/io/Serializable;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", NewRelicUtils.ATTRIBUTE_FACILITY_ID, "Ljava/lang/String;", "a", "productId", "getProductId", "Li50/e;", "nextAvailableReturnTime", "Li50/e;", "getNextAvailableReturnTime", "()Li50/e;", "isMustDo", "Ljava/lang/Boolean;", "b", "()Ljava/lang/Boolean;", "hideNextAvailEABookingTime", "getHideNextAvailEABookingTime", "recommender-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class NextAvailEAExperience implements Serializable {
    private final String facilityId;
    private final Boolean hideNextAvailEABookingTime;
    private final Boolean isMustDo;
    private final e nextAvailableReturnTime;
    private final String productId;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getFacilityId() {
        return this.facilityId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Boolean getIsMustDo() {
        return this.isMustDo;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NextAvailEAExperience)) {
            return false;
        }
        NextAvailEAExperience nextAvailEAExperience = (NextAvailEAExperience) other;
        return Intrinsics.areEqual(this.facilityId, nextAvailEAExperience.facilityId) && Intrinsics.areEqual(this.productId, nextAvailEAExperience.productId) && Intrinsics.areEqual(this.nextAvailableReturnTime, nextAvailEAExperience.nextAvailableReturnTime) && Intrinsics.areEqual(this.isMustDo, nextAvailEAExperience.isMustDo) && Intrinsics.areEqual(this.hideNextAvailEABookingTime, nextAvailEAExperience.hideNextAvailEABookingTime);
    }

    public int hashCode() {
        int iHashCode = this.facilityId.hashCode() * 31;
        String str = this.productId;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + 0) * 31;
        Boolean bool = this.isMustDo;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.hideNextAvailEABookingTime;
        return iHashCode3 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public String toString() {
        return "NextAvailEAExperience(facilityId=" + this.facilityId + ", productId=" + this.productId + ", nextAvailableReturnTime=" + this.nextAvailableReturnTime + ", isMustDo=" + this.isMustDo + ", hideNextAvailEABookingTime=" + this.hideNextAvailEABookingTime + ")";
    }
}
