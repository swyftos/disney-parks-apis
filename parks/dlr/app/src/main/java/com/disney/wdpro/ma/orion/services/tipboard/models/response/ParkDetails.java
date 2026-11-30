package com.disney.wdpro.ma.orion.services.tipboard.models.response;

import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001,Ba\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b¢\u0006\u0004\b\u000f\u0010\u0010J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010 \u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0016J\u000b\u0010!\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0011\u0010\"\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0003J\u0011\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000bHÆ\u0003J\u0011\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000bHÆ\u0003Jt\u0010%\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000bHÆ\u0001¢\u0006\u0002\u0010&J\u0013\u0010'\u001a\u00020\u00072\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020*HÖ\u0001J\t\u0010+\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0019\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001b¨\u0006-"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ParkDetails;", "", "id", "", "park", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ParkDetails$Park;", "selected", "", "onboarding", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/PlanningParty;", "eligibilityGuests", "", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/AbbreviatedGuest;", "additionalEligibilityGuestIds", "guestIds", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ParkDetails$Park;Ljava/lang/Boolean;Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/PlanningParty;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "getPark", "()Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ParkDetails$Park;", "getSelected", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getOnboarding", "()Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/PlanningParty;", "getEligibilityGuests", "()Ljava/util/List;", "getAdditionalEligibilityGuestIds", "getGuestIds", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ParkDetails$Park;Ljava/lang/Boolean;Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/PlanningParty;Ljava/util/List;Ljava/util/List;Ljava/util/List;)Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ParkDetails;", "equals", "other", "hashCode", "", "toString", "Park", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ParkDetails {

    @Nullable
    private final List<String> additionalEligibilityGuestIds;

    @Nullable
    private final List<AbbreviatedGuest> eligibilityGuests;

    @Nullable
    private final List<String> guestIds;

    @Nullable
    private final String id;

    @Nullable
    private final PlanningParty onboarding;

    @Nullable
    private final Park park;

    @Nullable
    private final Boolean selected;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ParkDetails$Park;", "", "<init>", "(Ljava/lang/String;I)V", "MAGIC_KINGDOM", "EPCOT", "HOLLYWOOD_STUDIOS", "ANIMAL_KINGDOM", "DISNEYLAND", "CALIFORNIA_ADVENTURE_PARK", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    public ParkDetails(@Nullable String str, @Nullable Park park, @Nullable Boolean bool, @Nullable PlanningParty planningParty, @Nullable List<AbbreviatedGuest> list, @Nullable List<String> list2, @Nullable List<String> list3) {
        this.id = str;
        this.park = park;
        this.selected = bool;
        this.onboarding = planningParty;
        this.eligibilityGuests = list;
        this.additionalEligibilityGuestIds = list2;
        this.guestIds = list3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ParkDetails copy$default(ParkDetails parkDetails, String str, Park park, Boolean bool, PlanningParty planningParty, List list, List list2, List list3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = parkDetails.id;
        }
        if ((i & 2) != 0) {
            park = parkDetails.park;
        }
        if ((i & 4) != 0) {
            bool = parkDetails.selected;
        }
        if ((i & 8) != 0) {
            planningParty = parkDetails.onboarding;
        }
        if ((i & 16) != 0) {
            list = parkDetails.eligibilityGuests;
        }
        if ((i & 32) != 0) {
            list2 = parkDetails.additionalEligibilityGuestIds;
        }
        if ((i & 64) != 0) {
            list3 = parkDetails.guestIds;
        }
        List list4 = list2;
        List list5 = list3;
        List list6 = list;
        Boolean bool2 = bool;
        return parkDetails.copy(str, park, bool2, planningParty, list6, list4, list5);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Park getPark() {
        return this.park;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getSelected() {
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

    @Nullable
    public final List<String> component6() {
        return this.additionalEligibilityGuestIds;
    }

    @Nullable
    public final List<String> component7() {
        return this.guestIds;
    }

    @NotNull
    public final ParkDetails copy(@Nullable String id, @Nullable Park park, @Nullable Boolean selected, @Nullable PlanningParty onboarding, @Nullable List<AbbreviatedGuest> eligibilityGuests, @Nullable List<String> additionalEligibilityGuestIds, @Nullable List<String> guestIds) {
        return new ParkDetails(id, park, selected, onboarding, eligibilityGuests, additionalEligibilityGuestIds, guestIds);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ParkDetails)) {
            return false;
        }
        ParkDetails parkDetails = (ParkDetails) other;
        return Intrinsics.areEqual(this.id, parkDetails.id) && this.park == parkDetails.park && Intrinsics.areEqual(this.selected, parkDetails.selected) && Intrinsics.areEqual(this.onboarding, parkDetails.onboarding) && Intrinsics.areEqual(this.eligibilityGuests, parkDetails.eligibilityGuests) && Intrinsics.areEqual(this.additionalEligibilityGuestIds, parkDetails.additionalEligibilityGuestIds) && Intrinsics.areEqual(this.guestIds, parkDetails.guestIds);
    }

    @Nullable
    public final List<String> getAdditionalEligibilityGuestIds() {
        return this.additionalEligibilityGuestIds;
    }

    @Nullable
    public final List<AbbreviatedGuest> getEligibilityGuests() {
        return this.eligibilityGuests;
    }

    @Nullable
    public final List<String> getGuestIds() {
        return this.guestIds;
    }

    @Nullable
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final PlanningParty getOnboarding() {
        return this.onboarding;
    }

    @Nullable
    public final Park getPark() {
        return this.park;
    }

    @Nullable
    public final Boolean getSelected() {
        return this.selected;
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Park park = this.park;
        int iHashCode2 = (iHashCode + (park == null ? 0 : park.hashCode())) * 31;
        Boolean bool = this.selected;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        PlanningParty planningParty = this.onboarding;
        int iHashCode4 = (iHashCode3 + (planningParty == null ? 0 : planningParty.hashCode())) * 31;
        List<AbbreviatedGuest> list = this.eligibilityGuests;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.additionalEligibilityGuestIds;
        int iHashCode6 = (iHashCode5 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.guestIds;
        return iHashCode6 + (list3 != null ? list3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ParkDetails(id=" + this.id + ", park=" + this.park + ", selected=" + this.selected + ", onboarding=" + this.onboarding + ", eligibilityGuests=" + this.eligibilityGuests + ", additionalEligibilityGuestIds=" + this.additionalEligibilityGuestIds + ", guestIds=" + this.guestIds + ")";
    }

    public /* synthetic */ ParkDetails(String str, Park park, Boolean bool, PlanningParty planningParty, List list, List list2, List list3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, park, bool, planningParty, list, list2, (i & 64) != 0 ? null : list3);
    }
}
