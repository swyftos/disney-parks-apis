package com.disney.wdpro.ma.orion.services.ea.models.response;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningEntitlementsResponse;", "", "party", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/Party;", "entitlementExperiences", "", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningEntitlementExperience;", "<init>", "(Lcom/disney/wdpro/ma/orion/services/ea/models/response/Party;Ljava/util/List;)V", "getParty", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/Party;", "getEntitlementExperiences", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningEntitlementsResponse {

    @Nullable
    private final List<PlanningEntitlementExperience> entitlementExperiences;

    @Nullable
    private final Party party;

    public PlanningEntitlementsResponse(@Nullable Party party, @Nullable List<PlanningEntitlementExperience> list) {
        this.party = party;
        this.entitlementExperiences = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlanningEntitlementsResponse copy$default(PlanningEntitlementsResponse planningEntitlementsResponse, Party party, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            party = planningEntitlementsResponse.party;
        }
        if ((i & 2) != 0) {
            list = planningEntitlementsResponse.entitlementExperiences;
        }
        return planningEntitlementsResponse.copy(party, list);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Party getParty() {
        return this.party;
    }

    @Nullable
    public final List<PlanningEntitlementExperience> component2() {
        return this.entitlementExperiences;
    }

    @NotNull
    public final PlanningEntitlementsResponse copy(@Nullable Party party, @Nullable List<PlanningEntitlementExperience> entitlementExperiences) {
        return new PlanningEntitlementsResponse(party, entitlementExperiences);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlanningEntitlementsResponse)) {
            return false;
        }
        PlanningEntitlementsResponse planningEntitlementsResponse = (PlanningEntitlementsResponse) other;
        return Intrinsics.areEqual(this.party, planningEntitlementsResponse.party) && Intrinsics.areEqual(this.entitlementExperiences, planningEntitlementsResponse.entitlementExperiences);
    }

    @Nullable
    public final List<PlanningEntitlementExperience> getEntitlementExperiences() {
        return this.entitlementExperiences;
    }

    @Nullable
    public final Party getParty() {
        return this.party;
    }

    public int hashCode() {
        Party party = this.party;
        int iHashCode = (party == null ? 0 : party.hashCode()) * 31;
        List<PlanningEntitlementExperience> list = this.entitlementExperiences;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PlanningEntitlementsResponse(party=" + this.party + ", entitlementExperiences=" + this.entitlementExperiences + ")";
    }
}
