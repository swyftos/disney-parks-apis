package a50;

import com.disney.wdpro.service.model.itinerary.ItineraryItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: a50.h, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0004¨\u0006\u0014"}, d2 = {"La50/h;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/service/model/itinerary/ItineraryItem;", "personalScheduleItem", "Lcom/disney/wdpro/service/model/itinerary/ItineraryItem;", "b", "()Lcom/disney/wdpro/service/model/itinerary/ItineraryItem;", "error", "Ljava/lang/String;", "a", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GetPersonalScheduleItemAttempt {
    private final String error;
    private final ItineraryItem personalScheduleItem;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getError() {
        return this.error;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final ItineraryItem getPersonalScheduleItem() {
        return this.personalScheduleItem;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetPersonalScheduleItemAttempt)) {
            return false;
        }
        GetPersonalScheduleItemAttempt getPersonalScheduleItemAttempt = (GetPersonalScheduleItemAttempt) other;
        return Intrinsics.areEqual(this.personalScheduleItem, getPersonalScheduleItemAttempt.personalScheduleItem) && Intrinsics.areEqual(this.error, getPersonalScheduleItemAttempt.error);
    }

    public int hashCode() {
        ItineraryItem itineraryItem = this.personalScheduleItem;
        int iHashCode = (itineraryItem == null ? 0 : itineraryItem.hashCode()) * 31;
        String str = this.error;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "GetPersonalScheduleItemAttempt(personalScheduleItem=" + this.personalScheduleItem + ", error=" + this.error + ")";
    }
}
