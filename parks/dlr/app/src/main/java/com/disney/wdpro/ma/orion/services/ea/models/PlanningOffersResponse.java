package com.disney.wdpro.ma.orion.services.ea.models;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u000bHÆ\u0003J?\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020$HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006%"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningOffersResponse;", "", "offerSetGroup", "Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningOfferSetGroup;", "itinerary", "Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningItinerary;", "party", "Lcom/disney/wdpro/ma/orion/services/ea/models/Party;", "order", "Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningOrder;", "errors", "Lcom/disney/wdpro/ma/orion/services/ea/models/Errors;", "<init>", "(Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningOfferSetGroup;Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningItinerary;Lcom/disney/wdpro/ma/orion/services/ea/models/Party;Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningOrder;Lcom/disney/wdpro/ma/orion/services/ea/models/Errors;)V", "getOfferSetGroup", "()Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningOfferSetGroup;", "getItinerary", "()Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningItinerary;", "getParty", "()Lcom/disney/wdpro/ma/orion/services/ea/models/Party;", "getOrder", "()Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningOrder;", "getErrors", "()Lcom/disney/wdpro/ma/orion/services/ea/models/Errors;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningOffersResponse {

    @Nullable
    private final Errors errors;

    @NotNull
    private final PlanningItinerary itinerary;

    @NotNull
    private final PlanningOfferSetGroup offerSetGroup;

    @Nullable
    private final PlanningOrder order;

    @NotNull
    private final Party party;

    public PlanningOffersResponse(@NotNull PlanningOfferSetGroup planningOfferSetGroup, @NotNull PlanningItinerary planningItinerary, @NotNull Party party, @Nullable PlanningOrder planningOrder, @Nullable Errors errors) {
        Intrinsics.checkNotNullParameter(planningOfferSetGroup, "offerSetGroup");
        Intrinsics.checkNotNullParameter(planningItinerary, "itinerary");
        Intrinsics.checkNotNullParameter(party, "party");
        this.offerSetGroup = planningOfferSetGroup;
        this.itinerary = planningItinerary;
        this.party = party;
        this.order = planningOrder;
        this.errors = errors;
    }

    public static /* synthetic */ PlanningOffersResponse copy$default(PlanningOffersResponse planningOffersResponse, PlanningOfferSetGroup planningOfferSetGroup, PlanningItinerary planningItinerary, Party party, PlanningOrder planningOrder, Errors errors, int i, Object obj) {
        if ((i & 1) != 0) {
            planningOfferSetGroup = planningOffersResponse.offerSetGroup;
        }
        if ((i & 2) != 0) {
            planningItinerary = planningOffersResponse.itinerary;
        }
        if ((i & 4) != 0) {
            party = planningOffersResponse.party;
        }
        if ((i & 8) != 0) {
            planningOrder = planningOffersResponse.order;
        }
        if ((i & 16) != 0) {
            errors = planningOffersResponse.errors;
        }
        Errors errors2 = errors;
        Party party2 = party;
        return planningOffersResponse.copy(planningOfferSetGroup, planningItinerary, party2, planningOrder, errors2);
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
    public final PlanningOrder getOrder() {
        return this.order;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Errors getErrors() {
        return this.errors;
    }

    @NotNull
    public final PlanningOffersResponse copy(@NotNull PlanningOfferSetGroup offerSetGroup, @NotNull PlanningItinerary itinerary, @NotNull Party party, @Nullable PlanningOrder order, @Nullable Errors errors) {
        Intrinsics.checkNotNullParameter(offerSetGroup, "offerSetGroup");
        Intrinsics.checkNotNullParameter(itinerary, "itinerary");
        Intrinsics.checkNotNullParameter(party, "party");
        return new PlanningOffersResponse(offerSetGroup, itinerary, party, order, errors);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlanningOffersResponse)) {
            return false;
        }
        PlanningOffersResponse planningOffersResponse = (PlanningOffersResponse) other;
        return Intrinsics.areEqual(this.offerSetGroup, planningOffersResponse.offerSetGroup) && Intrinsics.areEqual(this.itinerary, planningOffersResponse.itinerary) && Intrinsics.areEqual(this.party, planningOffersResponse.party) && Intrinsics.areEqual(this.order, planningOffersResponse.order) && Intrinsics.areEqual(this.errors, planningOffersResponse.errors);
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

    @Nullable
    public final PlanningOrder getOrder() {
        return this.order;
    }

    @NotNull
    public final Party getParty() {
        return this.party;
    }

    public int hashCode() {
        int iHashCode = ((((this.offerSetGroup.hashCode() * 31) + this.itinerary.hashCode()) * 31) + this.party.hashCode()) * 31;
        PlanningOrder planningOrder = this.order;
        int iHashCode2 = (iHashCode + (planningOrder == null ? 0 : planningOrder.hashCode())) * 31;
        Errors errors = this.errors;
        return iHashCode2 + (errors != null ? errors.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PlanningOffersResponse(offerSetGroup=" + this.offerSetGroup + ", itinerary=" + this.itinerary + ", party=" + this.party + ", order=" + this.order + ", errors=" + this.errors + ")";
    }
}
