package com.disney.wdpro.ma.orion.services.ea.models;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\tHÆ\u0003J3\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningExperienceOffersResponse;", "", "offerSetGroup", "Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningOfferSetGroup;", "itinerary", "Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningItinerary;", "party", "Lcom/disney/wdpro/ma/orion/services/ea/models/Party;", "errors", "Lcom/disney/wdpro/ma/orion/services/ea/models/Errors;", "<init>", "(Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningOfferSetGroup;Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningItinerary;Lcom/disney/wdpro/ma/orion/services/ea/models/Party;Lcom/disney/wdpro/ma/orion/services/ea/models/Errors;)V", "getOfferSetGroup", "()Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningOfferSetGroup;", "getItinerary", "()Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningItinerary;", "getParty", "()Lcom/disney/wdpro/ma/orion/services/ea/models/Party;", "getErrors", "()Lcom/disney/wdpro/ma/orion/services/ea/models/Errors;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningExperienceOffersResponse {

    @Nullable
    private final Errors errors;

    @NotNull
    private final PlanningItinerary itinerary;

    @NotNull
    private final PlanningOfferSetGroup offerSetGroup;

    @NotNull
    private final Party party;

    public PlanningExperienceOffersResponse(@NotNull PlanningOfferSetGroup planningOfferSetGroup, @NotNull PlanningItinerary planningItinerary, @NotNull Party party, @Nullable Errors errors) {
        Intrinsics.checkNotNullParameter(planningOfferSetGroup, "offerSetGroup");
        Intrinsics.checkNotNullParameter(planningItinerary, "itinerary");
        Intrinsics.checkNotNullParameter(party, "party");
        this.offerSetGroup = planningOfferSetGroup;
        this.itinerary = planningItinerary;
        this.party = party;
        this.errors = errors;
    }

    public static /* synthetic */ PlanningExperienceOffersResponse copy$default(PlanningExperienceOffersResponse planningExperienceOffersResponse, PlanningOfferSetGroup planningOfferSetGroup, PlanningItinerary planningItinerary, Party party, Errors errors, int i, Object obj) {
        if ((i & 1) != 0) {
            planningOfferSetGroup = planningExperienceOffersResponse.offerSetGroup;
        }
        if ((i & 2) != 0) {
            planningItinerary = planningExperienceOffersResponse.itinerary;
        }
        if ((i & 4) != 0) {
            party = planningExperienceOffersResponse.party;
        }
        if ((i & 8) != 0) {
            errors = planningExperienceOffersResponse.errors;
        }
        return planningExperienceOffersResponse.copy(planningOfferSetGroup, planningItinerary, party, errors);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PlanningOfferSetGroup getOfferSetGroup() {
        return this.offerSetGroup;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PlanningItinerary getItinerary() {
        return this.itinerary;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Party getParty() {
        return this.party;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Errors getErrors() {
        return this.errors;
    }

    @NotNull
    public final PlanningExperienceOffersResponse copy(@NotNull PlanningOfferSetGroup offerSetGroup, @NotNull PlanningItinerary itinerary, @NotNull Party party, @Nullable Errors errors) {
        Intrinsics.checkNotNullParameter(offerSetGroup, "offerSetGroup");
        Intrinsics.checkNotNullParameter(itinerary, "itinerary");
        Intrinsics.checkNotNullParameter(party, "party");
        return new PlanningExperienceOffersResponse(offerSetGroup, itinerary, party, errors);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlanningExperienceOffersResponse)) {
            return false;
        }
        PlanningExperienceOffersResponse planningExperienceOffersResponse = (PlanningExperienceOffersResponse) other;
        return Intrinsics.areEqual(this.offerSetGroup, planningExperienceOffersResponse.offerSetGroup) && Intrinsics.areEqual(this.itinerary, planningExperienceOffersResponse.itinerary) && Intrinsics.areEqual(this.party, planningExperienceOffersResponse.party) && Intrinsics.areEqual(this.errors, planningExperienceOffersResponse.errors);
    }

    @Nullable
    public final Errors getErrors() {
        return this.errors;
    }

    @NotNull
    public final PlanningItinerary getItinerary() {
        return this.itinerary;
    }

    @NotNull
    public final PlanningOfferSetGroup getOfferSetGroup() {
        return this.offerSetGroup;
    }

    @NotNull
    public final Party getParty() {
        return this.party;
    }

    public int hashCode() {
        int iHashCode = ((((this.offerSetGroup.hashCode() * 31) + this.itinerary.hashCode()) * 31) + this.party.hashCode()) * 31;
        Errors errors = this.errors;
        return iHashCode + (errors == null ? 0 : errors.hashCode());
    }

    @NotNull
    public String toString() {
        return "PlanningExperienceOffersResponse(offerSetGroup=" + this.offerSetGroup + ", itinerary=" + this.itinerary + ", party=" + this.party + ", errors=" + this.errors + ")";
    }
}
