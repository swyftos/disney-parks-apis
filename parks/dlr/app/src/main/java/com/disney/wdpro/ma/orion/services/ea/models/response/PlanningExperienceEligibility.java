package com.disney.wdpro.ma.orion.services.ea.models.response;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningExperienceEligibility;", "", "facilityId", "", "party", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/Party;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/services/ea/models/response/Party;)V", "getFacilityId", "()Ljava/lang/String;", "getParty", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/Party;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningExperienceEligibility {

    @Nullable
    private final String facilityId;

    @Nullable
    private final Party party;

    public PlanningExperienceEligibility(@Nullable String str, @Nullable Party party) {
        this.facilityId = str;
        this.party = party;
    }

    public static /* synthetic */ PlanningExperienceEligibility copy$default(PlanningExperienceEligibility planningExperienceEligibility, String str, Party party, int i, Object obj) {
        if ((i & 1) != 0) {
            str = planningExperienceEligibility.facilityId;
        }
        if ((i & 2) != 0) {
            party = planningExperienceEligibility.party;
        }
        return planningExperienceEligibility.copy(str, party);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFacilityId() {
        return this.facilityId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Party getParty() {
        return this.party;
    }

    @NotNull
    public final PlanningExperienceEligibility copy(@Nullable String facilityId, @Nullable Party party) {
        return new PlanningExperienceEligibility(facilityId, party);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlanningExperienceEligibility)) {
            return false;
        }
        PlanningExperienceEligibility planningExperienceEligibility = (PlanningExperienceEligibility) other;
        return Intrinsics.areEqual(this.facilityId, planningExperienceEligibility.facilityId) && Intrinsics.areEqual(this.party, planningExperienceEligibility.party);
    }

    @Nullable
    public final String getFacilityId() {
        return this.facilityId;
    }

    @Nullable
    public final Party getParty() {
        return this.party;
    }

    public int hashCode() {
        String str = this.facilityId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Party party = this.party;
        return iHashCode + (party != null ? party.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PlanningExperienceEligibility(facilityId=" + this.facilityId + ", party=" + this.party + ")";
    }
}
