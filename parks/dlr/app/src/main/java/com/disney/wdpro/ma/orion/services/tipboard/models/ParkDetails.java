package com.disney.wdpro.ma.orion.services.tipboard.models;

import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001$B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0011\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0003JE\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0001J\u0013\u0010\u001f\u001a\u00020\u00072\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006%"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/models/ParkDetails;", "", "id", "", "park", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/ParkDetails$Park;", "selected", "", "onboarding", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/PlanningParty;", "eligibilityGuests", "", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/AbbreviatedGuest;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/services/tipboard/models/ParkDetails$Park;ZLcom/disney/wdpro/ma/orion/services/tipboard/models/PlanningParty;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "getPark", "()Lcom/disney/wdpro/ma/orion/services/tipboard/models/ParkDetails$Park;", "getSelected", "()Z", "getOnboarding", "()Lcom/disney/wdpro/ma/orion/services/tipboard/models/PlanningParty;", "getEligibilityGuests", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "Park", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ParkDetails {

    @Nullable
    private final List<AbbreviatedGuest> eligibilityGuests;

    @NotNull
    private final String id;

    @Nullable
    private final PlanningParty onboarding;

    @NotNull
    private final Park park;
    private final boolean selected;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/models/ParkDetails$Park;", "", "<init>", "(Ljava/lang/String;I)V", "MAGIC_KINGDOM", "EPCOT", "HOLLYWOOD_STUDIOS", "ANIMAL_KINGDOM", "DISNEYLAND", "CALIFORNIA_ADVENTURE_PARK", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Park {
        MAGIC_KINGDOM,
        EPCOT,
        HOLLYWOOD_STUDIOS,
        ANIMAL_KINGDOM,
        DISNEYLAND,
        CALIFORNIA_ADVENTURE_PARK;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<Park> getEntries() {
            return $ENTRIES;
        }
    }

    public ParkDetails(@NotNull String str, @NotNull Park park, boolean z, @Nullable PlanningParty planningParty, @Nullable List<AbbreviatedGuest> list) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(park, "park");
        this.id = str;
        this.park = park;
        this.selected = z;
        this.onboarding = planningParty;
        this.eligibilityGuests = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ParkDetails copy$default(ParkDetails parkDetails, String str, Park park, boolean z, PlanningParty planningParty, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = parkDetails.id;
        }
        if ((i & 2) != 0) {
            park = parkDetails.park;
        }
        if ((i & 4) != 0) {
            z = parkDetails.selected;
        }
        if ((i & 8) != 0) {
            planningParty = parkDetails.onboarding;
        }
        if ((i & 16) != 0) {
            list = parkDetails.eligibilityGuests;
        }
        List list2 = list;
        boolean z2 = z;
        return parkDetails.copy(str, park, z2, planningParty, list2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Park getPark() {
        return this.park;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getSelected() {
        return this.selected;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final PlanningParty getOnboarding() {
        return this.onboarding;
    }

    @Nullable
    public final List<AbbreviatedGuest> component5() {
        return this.eligibilityGuests;
    }

    @NotNull
    public final ParkDetails copy(@NotNull String id, @NotNull Park park, boolean selected, @Nullable PlanningParty onboarding, @Nullable List<AbbreviatedGuest> eligibilityGuests) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(park, "park");
        return new ParkDetails(id, park, selected, onboarding, eligibilityGuests);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ParkDetails)) {
            return false;
        }
        ParkDetails parkDetails = (ParkDetails) other;
        return Intrinsics.areEqual(this.id, parkDetails.id) && this.park == parkDetails.park && this.selected == parkDetails.selected && Intrinsics.areEqual(this.onboarding, parkDetails.onboarding) && Intrinsics.areEqual(this.eligibilityGuests, parkDetails.eligibilityGuests);
    }

    @Nullable
    public final List<AbbreviatedGuest> getEligibilityGuests() {
        return this.eligibilityGuests;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final PlanningParty getOnboarding() {
        return this.onboarding;
    }

    @NotNull
    public final Park getPark() {
        return this.park;
    }

    public final boolean getSelected() {
        return this.selected;
    }

    public int hashCode() {
        int iHashCode = ((((this.id.hashCode() * 31) + this.park.hashCode()) * 31) + Boolean.hashCode(this.selected)) * 31;
        PlanningParty planningParty = this.onboarding;
        int iHashCode2 = (iHashCode + (planningParty == null ? 0 : planningParty.hashCode())) * 31;
        List<AbbreviatedGuest> list = this.eligibilityGuests;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ParkDetails(id=" + this.id + ", park=" + this.park + ", selected=" + this.selected + ", onboarding=" + this.onboarding + ", eligibilityGuests=" + this.eligibilityGuests + ")";
    }
}
