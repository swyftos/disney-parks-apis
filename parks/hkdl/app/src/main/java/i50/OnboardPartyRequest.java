package i50;

import com.disney.wdpro.service.business.APIConstants;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: i50.u, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\f\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0018\u0010\f\"\u0004\b\u0019\u0010\u0017R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00058\u0006¢\u0006\f\n\u0004\b\b\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Li50/u;", "", "", APIConstants.JsonKeys.START_DATE_TIME, APIConstants.JsonKeys.END_DATE_TIME, "", "guestIds", "Li50/g;", APIConstants.JsonKeys.GUESTS, "<init>", "(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;[Li50/g;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getStartDateTime", "setStartDateTime", "(Ljava/lang/String;)V", "getEndDateTime", "setEndDateTime", "[Ljava/lang/String;", "getGuestIds", "()[Ljava/lang/String;", "[Li50/g;", "getGuests", "()[Li50/g;", "recommender-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OnboardPartyRequest {
    private String endDateTime;
    private final String[] guestIds;
    private final Guest[] guests;
    private String startDateTime;

    public OnboardPartyRequest(String str, String str2, String[] strArr, Guest[] guestArr) {
        Intrinsics.checkNotNullParameter(str, APIConstants.JsonKeys.START_DATE_TIME);
        Intrinsics.checkNotNullParameter(str2, APIConstants.JsonKeys.END_DATE_TIME);
        Intrinsics.checkNotNullParameter(strArr, "guestIds");
        Intrinsics.checkNotNullParameter(guestArr, APIConstants.JsonKeys.GUESTS);
        this.startDateTime = str;
        this.endDateTime = str2;
        this.guestIds = strArr;
        this.guests = guestArr;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OnboardPartyRequest)) {
            return false;
        }
        OnboardPartyRequest onboardPartyRequest = (OnboardPartyRequest) other;
        return Intrinsics.areEqual(this.startDateTime, onboardPartyRequest.startDateTime) && Intrinsics.areEqual(this.endDateTime, onboardPartyRequest.endDateTime) && Intrinsics.areEqual(this.guestIds, onboardPartyRequest.guestIds) && Intrinsics.areEqual(this.guests, onboardPartyRequest.guests);
    }

    public int hashCode() {
        return (((((this.startDateTime.hashCode() * 31) + this.endDateTime.hashCode()) * 31) + Arrays.hashCode(this.guestIds)) * 31) + Arrays.hashCode(this.guests);
    }

    public String toString() {
        return "OnboardPartyRequest(startDateTime=" + this.startDateTime + ", endDateTime=" + this.endDateTime + ", guestIds=" + Arrays.toString(this.guestIds) + ", guests=" + Arrays.toString(this.guests) + ")";
    }
}
