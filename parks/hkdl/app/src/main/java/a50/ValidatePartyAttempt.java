package a50;

import androidx.lifecycle.m0;
import com.disney.wdpro.virtualqueue.core.VirtualQueueConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: a50.o, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR%\u0010\u000f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r0\f8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\t0\f8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012R\u001f\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u0016\u0010\u0012R\u001f\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0010\u001a\u0004\b\u0018\u0010\u0012R\u001f\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\f8\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0010\u001a\u0004\b\u001b\u0010\u0012¨\u0006\u001c"}, d2 = {"La50/o;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroidx/lifecycle/m0;", "", "Li50/a;", "conflicts", "Landroidx/lifecycle/m0;", "a", "()Landroidx/lifecycle/m0;", "showParkHopperToggle", "getShowParkHopperToggle", VirtualQueueConstants.PARK_ID_PARAM, "getParkId", "initialParkId", "getInitialParkId", "Lw40/g;", "priorityExperiences", "b", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ValidatePartyAttempt {
    private final m0<i50.a[]> conflicts;
    private final m0<String> initialParkId;
    private final m0<String> parkId;
    private final m0<w40.g> priorityExperiences;
    private final m0<Boolean> showParkHopperToggle;

    public final m0<i50.a[]> a() {
        return this.conflicts;
    }

    public final m0<w40.g> b() {
        return this.priorityExperiences;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ValidatePartyAttempt)) {
            return false;
        }
        ValidatePartyAttempt validatePartyAttempt = (ValidatePartyAttempt) other;
        return Intrinsics.areEqual(this.conflicts, validatePartyAttempt.conflicts) && Intrinsics.areEqual(this.showParkHopperToggle, validatePartyAttempt.showParkHopperToggle) && Intrinsics.areEqual(this.parkId, validatePartyAttempt.parkId) && Intrinsics.areEqual(this.initialParkId, validatePartyAttempt.initialParkId) && Intrinsics.areEqual(this.priorityExperiences, validatePartyAttempt.priorityExperiences);
    }

    public int hashCode() {
        return (((((((this.conflicts.hashCode() * 31) + this.showParkHopperToggle.hashCode()) * 31) + this.parkId.hashCode()) * 31) + this.initialParkId.hashCode()) * 31) + this.priorityExperiences.hashCode();
    }

    public String toString() {
        return "ValidatePartyAttempt(conflicts=" + this.conflicts + ", showParkHopperToggle=" + this.showParkHopperToggle + ", parkId=" + this.parkId + ", initialParkId=" + this.initialParkId + ", priorityExperiences=" + this.priorityExperiences + ")";
    }
}
