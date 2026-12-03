package G7;

import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.StandbyPassAvailableSlot;
import jp.tokyodisneyresort.portalapp.domain.data.StandbyPassHourlyAvailability;
import kotlin.Metadata;

/* JADX INFO: renamed from: G7.K, reason: from toString */
/* JADX INFO: compiled from: StandbyPassHourlyAndSlotsAvailabilityResponse.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015\"\u0004\b\u0016\u0010\u0017R(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0018\u0010\u0015\"\u0004\b\u0019\u0010\u0017¨\u0006\u001a"}, d2 = {"LG7/K;", "", "", "Ljp/tokyodisneyresort/portalapp/domain/data/StandbyPassHourlyAvailability;", "availableHours", "Ljp/tokyodisneyresort/portalapp/domain/data/StandbyPassAvailableSlot;", "availableSlots", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "setAvailableHours", "(Ljava/util/List;)V", "b", "setAvailableSlots", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class StandbyPassHourlyAndSlotsAvailabilityResponse {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @p050r6.c("availableHours")
    private List<? extends StandbyPassHourlyAvailability> availableHours;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @p050r6.c("availableSlots")
    private List<? extends StandbyPassAvailableSlot> availableSlots;

    /* JADX WARN: Illegal instructions before constructor call */
    public StandbyPassHourlyAndSlotsAvailabilityResponse() {
        List list = null;
        this(list, list, 3, list);
    }

    public final List<StandbyPassHourlyAvailability> a() {
        return this.availableHours;
    }

    public final List<StandbyPassAvailableSlot> b() {
        return this.availableSlots;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StandbyPassHourlyAndSlotsAvailabilityResponse)) {
            return false;
        }
        StandbyPassHourlyAndSlotsAvailabilityResponse standbyPassHourlyAndSlotsAvailabilityResponse = (StandbyPassHourlyAndSlotsAvailabilityResponse) other;
        return kotlin.jvm.internal.t.a(this.availableHours, standbyPassHourlyAndSlotsAvailabilityResponse.availableHours) && kotlin.jvm.internal.t.a(this.availableSlots, standbyPassHourlyAndSlotsAvailabilityResponse.availableSlots);
    }

    public int hashCode() {
        return (this.availableHours.hashCode() * 31) + this.availableSlots.hashCode();
    }

    public String toString() {
        return "StandbyPassHourlyAndSlotsAvailabilityResponse(availableHours=" + this.availableHours + ", availableSlots=" + this.availableSlots + ")";
    }

    public StandbyPassHourlyAndSlotsAvailabilityResponse(List<? extends StandbyPassHourlyAvailability> list, List<? extends StandbyPassAvailableSlot> list2) {
        kotlin.jvm.internal.t.f(list, "availableHours");
        kotlin.jvm.internal.t.f(list2, "availableSlots");
        this.availableHours = list;
        this.availableSlots = list2;
    }

    public /* synthetic */ StandbyPassHourlyAndSlotsAvailabilityResponse(List list, List list2, int i, kotlin.jvm.internal.k kVar) {
        this((i & 1) != 0 ? kotlin.collections.q.k() : list, (i & 2) != 0 ? kotlin.collections.q.k() : list2);
    }
}
