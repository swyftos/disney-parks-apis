package com.disney.wdpro.ma.orion.services.ea.models.response;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\r\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/Party;", "", "guests", "", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningGuest;", "ineligibleGuests", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getGuests", "()Ljava/util/List;", "getIneligibleGuests", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Party {

    @Nullable
    private final List<PlanningGuest> guests;

    @Nullable
    private final List<PlanningGuest> ineligibleGuests;

    public Party(@Nullable List<PlanningGuest> list, @Nullable List<PlanningGuest> list2) {
        this.guests = list;
        this.ineligibleGuests = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Party copy$default(Party party, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = party.guests;
        }
        if ((i & 2) != 0) {
            list2 = party.ineligibleGuests;
        }
        return party.copy(list, list2);
    }

    @Nullable
    public final List<PlanningGuest> component1() {
        return this.guests;
    }

    @Nullable
    public final List<PlanningGuest> component2() {
        return this.ineligibleGuests;
    }

    @NotNull
    public final Party copy(@Nullable List<PlanningGuest> guests, @Nullable List<PlanningGuest> ineligibleGuests) {
        return new Party(guests, ineligibleGuests);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Party)) {
            return false;
        }
        Party party = (Party) other;
        return Intrinsics.areEqual(this.guests, party.guests) && Intrinsics.areEqual(this.ineligibleGuests, party.ineligibleGuests);
    }

    @Nullable
    public final List<PlanningGuest> getGuests() {
        return this.guests;
    }

    @Nullable
    public final List<PlanningGuest> getIneligibleGuests() {
        return this.ineligibleGuests;
    }

    public int hashCode() {
        List<PlanningGuest> list = this.guests;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<PlanningGuest> list2 = this.ineligibleGuests;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Party(guests=" + this.guests + ", ineligibleGuests=" + this.ineligibleGuests + ")";
    }
}
