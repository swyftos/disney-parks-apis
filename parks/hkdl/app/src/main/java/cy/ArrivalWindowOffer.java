package cy;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: cy.b, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0087\b\u0018\u0000  2\u00020\u0001:\u0001!J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0004R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u000e\u001a\u0004\b\u0011\u0010\u0004R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u000e\u001a\u0004\b\u0013\u0010\u0004R\u0017\u0010\u0014\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u000e\u001a\u0004\b\u0018\u0010\u0004R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u000e\u001a\u0004\b\u001a\u0010\u0004R\u0017\u0010\u001b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0007R\u0017\u0010\u001e\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001c\u001a\u0004\b\u001f\u0010\u0007¨\u0006\""}, d2 = {"Lcy/b;", "Lcy/a;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "id", "Ljava/lang/String;", "getId", "startDateTime", "getStartDateTime", "endDateTime", "getEndDateTime", "isLocked", "Z", "()Z", "lockedUntil", "getLockedUntil", "status", "getStatus", "earlyGracePeriod", "I", "getEarlyGracePeriod", "lateGracePeriod", "getLateGracePeriod", "Companion", "a", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ArrivalWindowOffer extends a {
    private static final long serialVersionUID = 1;
    private final int earlyGracePeriod;
    private final String endDateTime;
    private final String id;
    private final boolean isLocked;
    private final int lateGracePeriod;
    private final String lockedUntil;
    private final String startDateTime;
    private final String status;
    public static final int $stable = 8;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ArrivalWindowOffer)) {
            return false;
        }
        ArrivalWindowOffer arrivalWindowOffer = (ArrivalWindowOffer) other;
        return Intrinsics.areEqual(this.id, arrivalWindowOffer.id) && Intrinsics.areEqual(this.startDateTime, arrivalWindowOffer.startDateTime) && Intrinsics.areEqual(this.endDateTime, arrivalWindowOffer.endDateTime) && this.isLocked == arrivalWindowOffer.isLocked && Intrinsics.areEqual(this.lockedUntil, arrivalWindowOffer.lockedUntil) && Intrinsics.areEqual(this.status, arrivalWindowOffer.status) && this.earlyGracePeriod == arrivalWindowOffer.earlyGracePeriod && this.lateGracePeriod == arrivalWindowOffer.lateGracePeriod;
    }

    public final String getId() {
        return this.id;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        String str = this.startDateTime;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.endDateTime;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + Boolean.hashCode(this.isLocked)) * 31;
        String str3 = this.lockedUntil;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.status;
        return ((((iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31) + Integer.hashCode(this.earlyGracePeriod)) * 31) + Integer.hashCode(this.lateGracePeriod);
    }

    public String toString() {
        return "ArrivalWindowOffer(id=" + this.id + ", startDateTime=" + this.startDateTime + ", endDateTime=" + this.endDateTime + ", isLocked=" + this.isLocked + ", lockedUntil=" + this.lockedUntil + ", status=" + this.status + ", earlyGracePeriod=" + this.earlyGracePeriod + ", lateGracePeriod=" + this.lateGracePeriod + ")";
    }
}
