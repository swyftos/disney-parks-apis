package i50;

import com.disney.wdpro.service.business.APIConstants;
import com.disney.wdpro.virtualqueue.core.VirtualQueueConstants;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: i50.v, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\nR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Li50/v;", "", "", VirtualQueueConstants.PARK_ID_PARAM, "", "Li50/g;", APIConstants.JsonKeys.GUESTS, "<init>", "(Ljava/lang/String;[Li50/g;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getParkId", "[Li50/g;", "a", "()[Li50/g;", "recommender-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OnboardedParty {
    private final Guest[] guests;
    private final String parkId;

    /* JADX WARN: Multi-variable type inference failed */
    public OnboardedParty() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Guest[] getGuests() {
        return this.guests;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OnboardedParty)) {
            return false;
        }
        OnboardedParty onboardedParty = (OnboardedParty) other;
        return Intrinsics.areEqual(this.parkId, onboardedParty.parkId) && Intrinsics.areEqual(this.guests, onboardedParty.guests);
    }

    public int hashCode() {
        String str = this.parkId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Guest[] guestArr = this.guests;
        return iHashCode + (guestArr != null ? Arrays.hashCode(guestArr) : 0);
    }

    public String toString() {
        return "OnboardedParty(parkId=" + this.parkId + ", guests=" + Arrays.toString(this.guests) + ")";
    }

    public OnboardedParty(String str, Guest[] guestArr) {
        this.parkId = str;
        this.guests = guestArr;
    }

    public /* synthetic */ OnboardedParty(String str, Guest[] guestArr, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : guestArr);
    }
}
