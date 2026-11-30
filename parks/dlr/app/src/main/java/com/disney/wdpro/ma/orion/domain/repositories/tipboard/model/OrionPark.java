package com.disney.wdpro.ma.orion.domain.repositories.tipboard.model;

import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001'BY\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\nHÆ\u0003J\u0011\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fHÆ\u0003J\u0011\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\fHÆ\u0003Jk\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\fHÆ\u0001J\u0013\u0010\"\u001a\u00020\u00052\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017¨\u0006("}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionPark;", "", "parkId", "", "isSelected", "", "isOnboarded", "isAvailable", "isOnboardedToday", "onboardedParty", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionPark$OrionOnboardedParty;", "eligibilityGuests", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionParkEligibilityGuest;", "additionalEligibilityGuestIds", "<init>", "(Ljava/lang/String;ZZZZLcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionPark$OrionOnboardedParty;Ljava/util/List;Ljava/util/List;)V", "getParkId", "()Ljava/lang/String;", "()Z", "getOnboardedParty", "()Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionPark$OrionOnboardedParty;", "getEligibilityGuests", "()Ljava/util/List;", "getAdditionalEligibilityGuestIds", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "", "toString", "OrionOnboardedParty", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionPark {

    @Nullable
    private final List<String> additionalEligibilityGuestIds;

    @Nullable
    private final List<OrionParkEligibilityGuest> eligibilityGuests;
    private final boolean isAvailable;
    private final boolean isOnboarded;
    private final boolean isOnboardedToday;
    private final boolean isSelected;

    @Nullable
    private final OrionOnboardedParty onboardedParty;

    @NotNull
    private final String parkId;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionPark$OrionOnboardedParty;", "", EADetailsManagerImpl.GUEST_IDS, "", "", "<init>", "(Ljava/util/List;)V", "getGuestIds", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionOnboardedParty {

        @NotNull
        private final List<String> guestIds;

        public OrionOnboardedParty(@NotNull List<String> list) {
            Intrinsics.checkNotNullParameter(list, EADetailsManagerImpl.GUEST_IDS);
            this.guestIds = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ OrionOnboardedParty copy$default(OrionOnboardedParty orionOnboardedParty, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = orionOnboardedParty.guestIds;
            }
            return orionOnboardedParty.copy(list);
        }

        @NotNull
        public final List<String> component1() {
            return this.guestIds;
        }

        @NotNull
        public final OrionOnboardedParty copy(@NotNull List<String> guestIds) {
            Intrinsics.checkNotNullParameter(guestIds, EADetailsManagerImpl.GUEST_IDS);
            return new OrionOnboardedParty(guestIds);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OrionOnboardedParty) && Intrinsics.areEqual(this.guestIds, ((OrionOnboardedParty) other).guestIds);
        }

        @NotNull
        public final List<String> getGuestIds() {
            return this.guestIds;
        }

        public int hashCode() {
            return this.guestIds.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrionOnboardedParty(guestIds=" + this.guestIds + ")";
        }
    }

    public OrionPark(@NotNull String str, boolean z, boolean z2, boolean z3, boolean z4, @Nullable OrionOnboardedParty orionOnboardedParty, @Nullable List<OrionParkEligibilityGuest> list, @Nullable List<String> list2) {
        Intrinsics.checkNotNullParameter(str, "parkId");
        this.parkId = str;
        this.isSelected = z;
        this.isOnboarded = z2;
        this.isAvailable = z3;
        this.isOnboardedToday = z4;
        this.onboardedParty = orionOnboardedParty;
        this.eligibilityGuests = list;
        this.additionalEligibilityGuestIds = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionPark copy$default(OrionPark orionPark, String str, boolean z, boolean z2, boolean z3, boolean z4, OrionOnboardedParty orionOnboardedParty, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orionPark.parkId;
        }
        if ((i & 2) != 0) {
            z = orionPark.isSelected;
        }
        if ((i & 4) != 0) {
            z2 = orionPark.isOnboarded;
        }
        if ((i & 8) != 0) {
            z3 = orionPark.isAvailable;
        }
        if ((i & 16) != 0) {
            z4 = orionPark.isOnboardedToday;
        }
        if ((i & 32) != 0) {
            orionOnboardedParty = orionPark.onboardedParty;
        }
        if ((i & 64) != 0) {
            list = orionPark.eligibilityGuests;
        }
        if ((i & 128) != 0) {
            list2 = orionPark.additionalEligibilityGuestIds;
        }
        List list3 = list;
        List list4 = list2;
        boolean z5 = z4;
        OrionOnboardedParty orionOnboardedParty2 = orionOnboardedParty;
        return orionPark.copy(str, z, z2, z3, z5, orionOnboardedParty2, list3, list4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getParkId() {
        return this.parkId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsOnboarded() {
        return this.isOnboarded;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsAvailable() {
        return this.isAvailable;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsOnboardedToday() {
        return this.isOnboardedToday;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final OrionOnboardedParty getOnboardedParty() {
        return this.onboardedParty;
    }

    @Nullable
    public final List<OrionParkEligibilityGuest> component7() {
        return this.eligibilityGuests;
    }

    @Nullable
    public final List<String> component8() {
        return this.additionalEligibilityGuestIds;
    }

    @NotNull
    public final OrionPark copy(@NotNull String parkId, boolean isSelected, boolean isOnboarded, boolean isAvailable, boolean isOnboardedToday, @Nullable OrionOnboardedParty onboardedParty, @Nullable List<OrionParkEligibilityGuest> eligibilityGuests, @Nullable List<String> additionalEligibilityGuestIds) {
        Intrinsics.checkNotNullParameter(parkId, "parkId");
        return new OrionPark(parkId, isSelected, isOnboarded, isAvailable, isOnboardedToday, onboardedParty, eligibilityGuests, additionalEligibilityGuestIds);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionPark)) {
            return false;
        }
        OrionPark orionPark = (OrionPark) other;
        return Intrinsics.areEqual(this.parkId, orionPark.parkId) && this.isSelected == orionPark.isSelected && this.isOnboarded == orionPark.isOnboarded && this.isAvailable == orionPark.isAvailable && this.isOnboardedToday == orionPark.isOnboardedToday && Intrinsics.areEqual(this.onboardedParty, orionPark.onboardedParty) && Intrinsics.areEqual(this.eligibilityGuests, orionPark.eligibilityGuests) && Intrinsics.areEqual(this.additionalEligibilityGuestIds, orionPark.additionalEligibilityGuestIds);
    }

    @Nullable
    public final List<String> getAdditionalEligibilityGuestIds() {
        return this.additionalEligibilityGuestIds;
    }

    @Nullable
    public final List<OrionParkEligibilityGuest> getEligibilityGuests() {
        return this.eligibilityGuests;
    }

    @Nullable
    public final OrionOnboardedParty getOnboardedParty() {
        return this.onboardedParty;
    }

    @NotNull
    public final String getParkId() {
        return this.parkId;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.parkId.hashCode() * 31) + Boolean.hashCode(this.isSelected)) * 31) + Boolean.hashCode(this.isOnboarded)) * 31) + Boolean.hashCode(this.isAvailable)) * 31) + Boolean.hashCode(this.isOnboardedToday)) * 31;
        OrionOnboardedParty orionOnboardedParty = this.onboardedParty;
        int iHashCode2 = (iHashCode + (orionOnboardedParty == null ? 0 : orionOnboardedParty.hashCode())) * 31;
        List<OrionParkEligibilityGuest> list = this.eligibilityGuests;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.additionalEligibilityGuestIds;
        return iHashCode3 + (list2 != null ? list2.hashCode() : 0);
    }

    public final boolean isAvailable() {
        return this.isAvailable;
    }

    public final boolean isOnboarded() {
        return this.isOnboarded;
    }

    public final boolean isOnboardedToday() {
        return this.isOnboardedToday;
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    @NotNull
    public String toString() {
        return "OrionPark(parkId=" + this.parkId + ", isSelected=" + this.isSelected + ", isOnboarded=" + this.isOnboarded + ", isAvailable=" + this.isAvailable + ", isOnboardedToday=" + this.isOnboardedToday + ", onboardedParty=" + this.onboardedParty + ", eligibilityGuests=" + this.eligibilityGuests + ", additionalEligibilityGuestIds=" + this.additionalEligibilityGuestIds + ")";
    }
}
