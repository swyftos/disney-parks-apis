package com.disney.wdpro.ma.orion.services.ea.models.response;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningModifyGLLProductEligibilityResponse;", "", "party", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/Party;", "<init>", "(Lcom/disney/wdpro/ma/orion/services/ea/models/response/Party;)V", "getParty", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/Party;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningModifyGLLProductEligibilityResponse {

    @Nullable
    private final Party party;

    public PlanningModifyGLLProductEligibilityResponse(@Nullable Party party) {
        this.party = party;
    }

    public static /* synthetic */ PlanningModifyGLLProductEligibilityResponse copy$default(PlanningModifyGLLProductEligibilityResponse planningModifyGLLProductEligibilityResponse, Party party, int i, Object obj) {
        if ((i & 1) != 0) {
            party = planningModifyGLLProductEligibilityResponse.party;
        }
        return planningModifyGLLProductEligibilityResponse.copy(party);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Party getParty() {
        return this.party;
    }

    @NotNull
    public final PlanningModifyGLLProductEligibilityResponse copy(@Nullable Party party) {
        return new PlanningModifyGLLProductEligibilityResponse(party);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PlanningModifyGLLProductEligibilityResponse) && Intrinsics.areEqual(this.party, ((PlanningModifyGLLProductEligibilityResponse) other).party);
    }

    @Nullable
    public final Party getParty() {
        return this.party;
    }

    public int hashCode() {
        Party party = this.party;
        if (party == null) {
            return 0;
        }
        return party.hashCode();
    }

    @NotNull
    public String toString() {
        return "PlanningModifyGLLProductEligibilityResponse(party=" + this.party + ")";
    }
}
