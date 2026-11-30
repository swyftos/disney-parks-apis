package com.disney.wdpro.ma.orion.services.ea.models;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0018\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\r0\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0007HÆ\u0003J\t\u0010!\u001a\u00020\tHÆ\u0003J\u001b\u0010\"\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\r0\u000bHÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u000fHÆ\u0003J]\u0010$\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\u001a\b\u0002\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\r0\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÆ\u0001J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020)HÖ\u0001J\t\u0010*\u001a\u00020\fHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R#\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\r0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006+"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningModifyExperienceOfferResponse;", "", "offerSet", "Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningModificationOfferSet;", "itinerary", "Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningItinerary;", "party", "Lcom/disney/wdpro/ma/orion/services/ea/models/Party;", "originalBookedExperience", "Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningOriginalBookedExperience;", "guestToEntitlementId", "", "", "", "errors", "Lcom/disney/wdpro/ma/orion/services/ea/models/Errors;", "<init>", "(Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningModificationOfferSet;Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningItinerary;Lcom/disney/wdpro/ma/orion/services/ea/models/Party;Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningOriginalBookedExperience;Ljava/util/Map;Lcom/disney/wdpro/ma/orion/services/ea/models/Errors;)V", "getOfferSet", "()Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningModificationOfferSet;", "getItinerary", "()Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningItinerary;", "getParty", "()Lcom/disney/wdpro/ma/orion/services/ea/models/Party;", "getOriginalBookedExperience", "()Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningOriginalBookedExperience;", "getGuestToEntitlementId", "()Ljava/util/Map;", "getErrors", "()Lcom/disney/wdpro/ma/orion/services/ea/models/Errors;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningModifyExperienceOfferResponse {

    @Nullable
    private final Errors errors;

    @NotNull
    private final Map<String, List<String>> guestToEntitlementId;

    @Nullable
    private final PlanningItinerary itinerary;

    @Nullable
    private final PlanningModificationOfferSet offerSet;

    @NotNull
    private final PlanningOriginalBookedExperience originalBookedExperience;

    @NotNull
    private final Party party;

    /* JADX WARN: Multi-variable type inference failed */
    public PlanningModifyExperienceOfferResponse(@Nullable PlanningModificationOfferSet planningModificationOfferSet, @Nullable PlanningItinerary planningItinerary, @NotNull Party party, @NotNull PlanningOriginalBookedExperience planningOriginalBookedExperience, @NotNull Map<String, ? extends List<String>> map, @Nullable Errors errors) {
        Intrinsics.checkNotNullParameter(party, "party");
        Intrinsics.checkNotNullParameter(planningOriginalBookedExperience, "originalBookedExperience");
        Intrinsics.checkNotNullParameter(map, "guestToEntitlementId");
        this.offerSet = planningModificationOfferSet;
        this.itinerary = planningItinerary;
        this.party = party;
        this.originalBookedExperience = planningOriginalBookedExperience;
        this.guestToEntitlementId = map;
        this.errors = errors;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlanningModifyExperienceOfferResponse copy$default(PlanningModifyExperienceOfferResponse planningModifyExperienceOfferResponse, PlanningModificationOfferSet planningModificationOfferSet, PlanningItinerary planningItinerary, Party party, PlanningOriginalBookedExperience planningOriginalBookedExperience, Map map, Errors errors, int i, Object obj) {
        if ((i & 1) != 0) {
            planningModificationOfferSet = planningModifyExperienceOfferResponse.offerSet;
        }
        if ((i & 2) != 0) {
            planningItinerary = planningModifyExperienceOfferResponse.itinerary;
        }
        if ((i & 4) != 0) {
            party = planningModifyExperienceOfferResponse.party;
        }
        if ((i & 8) != 0) {
            planningOriginalBookedExperience = planningModifyExperienceOfferResponse.originalBookedExperience;
        }
        if ((i & 16) != 0) {
            map = planningModifyExperienceOfferResponse.guestToEntitlementId;
        }
        if ((i & 32) != 0) {
            errors = planningModifyExperienceOfferResponse.errors;
        }
        Map map2 = map;
        Errors errors2 = errors;
        return planningModifyExperienceOfferResponse.copy(planningModificationOfferSet, planningItinerary, party, planningOriginalBookedExperience, map2, errors2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PlanningModificationOfferSet getOfferSet() {
        return this.offerSet;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PlanningItinerary getItinerary() {
        return this.itinerary;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Party getParty() {
        return this.party;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final PlanningOriginalBookedExperience getOriginalBookedExperience() {
        return this.originalBookedExperience;
    }

    @NotNull
    public final Map<String, List<String>> component5() {
        return this.guestToEntitlementId;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Errors getErrors() {
        return this.errors;
    }

    @NotNull
    public final PlanningModifyExperienceOfferResponse copy(@Nullable PlanningModificationOfferSet offerSet, @Nullable PlanningItinerary itinerary, @NotNull Party party, @NotNull PlanningOriginalBookedExperience originalBookedExperience, @NotNull Map<String, ? extends List<String>> guestToEntitlementId, @Nullable Errors errors) {
        Intrinsics.checkNotNullParameter(party, "party");
        Intrinsics.checkNotNullParameter(originalBookedExperience, "originalBookedExperience");
        Intrinsics.checkNotNullParameter(guestToEntitlementId, "guestToEntitlementId");
        return new PlanningModifyExperienceOfferResponse(offerSet, itinerary, party, originalBookedExperience, guestToEntitlementId, errors);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlanningModifyExperienceOfferResponse)) {
            return false;
        }
        PlanningModifyExperienceOfferResponse planningModifyExperienceOfferResponse = (PlanningModifyExperienceOfferResponse) other;
        return Intrinsics.areEqual(this.offerSet, planningModifyExperienceOfferResponse.offerSet) && Intrinsics.areEqual(this.itinerary, planningModifyExperienceOfferResponse.itinerary) && Intrinsics.areEqual(this.party, planningModifyExperienceOfferResponse.party) && Intrinsics.areEqual(this.originalBookedExperience, planningModifyExperienceOfferResponse.originalBookedExperience) && Intrinsics.areEqual(this.guestToEntitlementId, planningModifyExperienceOfferResponse.guestToEntitlementId) && Intrinsics.areEqual(this.errors, planningModifyExperienceOfferResponse.errors);
    }

    @Nullable
    public final Errors getErrors() {
        return this.errors;
    }

    @NotNull
    public final Map<String, List<String>> getGuestToEntitlementId() {
        return this.guestToEntitlementId;
    }

    @Nullable
    public final PlanningItinerary getItinerary() {
        return this.itinerary;
    }

    @Nullable
    public final PlanningModificationOfferSet getOfferSet() {
        return this.offerSet;
    }

    @NotNull
    public final PlanningOriginalBookedExperience getOriginalBookedExperience() {
        return this.originalBookedExperience;
    }

    @NotNull
    public final Party getParty() {
        return this.party;
    }

    public int hashCode() {
        PlanningModificationOfferSet planningModificationOfferSet = this.offerSet;
        int iHashCode = (planningModificationOfferSet == null ? 0 : planningModificationOfferSet.hashCode()) * 31;
        PlanningItinerary planningItinerary = this.itinerary;
        int iHashCode2 = (((((((iHashCode + (planningItinerary == null ? 0 : planningItinerary.hashCode())) * 31) + this.party.hashCode()) * 31) + this.originalBookedExperience.hashCode()) * 31) + this.guestToEntitlementId.hashCode()) * 31;
        Errors errors = this.errors;
        return iHashCode2 + (errors != null ? errors.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PlanningModifyExperienceOfferResponse(offerSet=" + this.offerSet + ", itinerary=" + this.itinerary + ", party=" + this.party + ", originalBookedExperience=" + this.originalBookedExperience + ", guestToEntitlementId=" + this.guestToEntitlementId + ", errors=" + this.errors + ")";
    }
}
