package com.disney.wdpro.ma.orion.services.ea.models.response;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u000bHÆ\u0003JE\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020$HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006%"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/CreatePlanningOrderResponse;", "", "order", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningOrder;", "party", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/Party;", "itinerary", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningItinerary;", "offerSetGroup", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningOfferSetGroup;", "errors", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/OrderErrors;", "<init>", "(Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningOrder;Lcom/disney/wdpro/ma/orion/services/ea/models/response/Party;Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningItinerary;Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningOfferSetGroup;Lcom/disney/wdpro/ma/orion/services/ea/models/response/OrderErrors;)V", "getOrder", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningOrder;", "getParty", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/Party;", "getItinerary", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningItinerary;", "getOfferSetGroup", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningOfferSetGroup;", "getErrors", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/OrderErrors;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CreatePlanningOrderResponse {

    @Nullable
    private final OrderErrors errors;

    @Nullable
    private final PlanningItinerary itinerary;

    @Nullable
    private final PlanningOfferSetGroup offerSetGroup;

    @Nullable
    private final PlanningOrder order;

    @Nullable
    private final Party party;

    public CreatePlanningOrderResponse(@Nullable PlanningOrder planningOrder, @Nullable Party party, @Nullable PlanningItinerary planningItinerary, @Nullable PlanningOfferSetGroup planningOfferSetGroup, @Nullable OrderErrors orderErrors) {
        this.order = planningOrder;
        this.party = party;
        this.itinerary = planningItinerary;
        this.offerSetGroup = planningOfferSetGroup;
        this.errors = orderErrors;
    }

    public static /* synthetic */ CreatePlanningOrderResponse copy$default(CreatePlanningOrderResponse createPlanningOrderResponse, PlanningOrder planningOrder, Party party, PlanningItinerary planningItinerary, PlanningOfferSetGroup planningOfferSetGroup, OrderErrors orderErrors, int i, Object obj) {
        if ((i & 1) != 0) {
            planningOrder = createPlanningOrderResponse.order;
        }
        if ((i & 2) != 0) {
            party = createPlanningOrderResponse.party;
        }
        if ((i & 4) != 0) {
            planningItinerary = createPlanningOrderResponse.itinerary;
        }
        if ((i & 8) != 0) {
            planningOfferSetGroup = createPlanningOrderResponse.offerSetGroup;
        }
        if ((i & 16) != 0) {
            orderErrors = createPlanningOrderResponse.errors;
        }
        OrderErrors orderErrors2 = orderErrors;
        PlanningItinerary planningItinerary2 = planningItinerary;
        return createPlanningOrderResponse.copy(planningOrder, party, planningItinerary2, planningOfferSetGroup, orderErrors2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PlanningOrder getOrder() {
        return this.order;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Party getParty() {
        return this.party;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PlanningItinerary getItinerary() {
        return this.itinerary;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final PlanningOfferSetGroup getOfferSetGroup() {
        return this.offerSetGroup;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final OrderErrors getErrors() {
        return this.errors;
    }

    @NotNull
    public final CreatePlanningOrderResponse copy(@Nullable PlanningOrder order, @Nullable Party party, @Nullable PlanningItinerary itinerary, @Nullable PlanningOfferSetGroup offerSetGroup, @Nullable OrderErrors errors) {
        return new CreatePlanningOrderResponse(order, party, itinerary, offerSetGroup, errors);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreatePlanningOrderResponse)) {
            return false;
        }
        CreatePlanningOrderResponse createPlanningOrderResponse = (CreatePlanningOrderResponse) other;
        return Intrinsics.areEqual(this.order, createPlanningOrderResponse.order) && Intrinsics.areEqual(this.party, createPlanningOrderResponse.party) && Intrinsics.areEqual(this.itinerary, createPlanningOrderResponse.itinerary) && Intrinsics.areEqual(this.offerSetGroup, createPlanningOrderResponse.offerSetGroup) && Intrinsics.areEqual(this.errors, createPlanningOrderResponse.errors);
    }

    @Nullable
    public final OrderErrors getErrors() {
        return this.errors;
    }

    @Nullable
    public final PlanningItinerary getItinerary() {
        return this.itinerary;
    }

    @Nullable
    public final PlanningOfferSetGroup getOfferSetGroup() {
        return this.offerSetGroup;
    }

    @Nullable
    public final PlanningOrder getOrder() {
        return this.order;
    }

    @Nullable
    public final Party getParty() {
        return this.party;
    }

    public int hashCode() {
        PlanningOrder planningOrder = this.order;
        int iHashCode = (planningOrder == null ? 0 : planningOrder.hashCode()) * 31;
        Party party = this.party;
        int iHashCode2 = (iHashCode + (party == null ? 0 : party.hashCode())) * 31;
        PlanningItinerary planningItinerary = this.itinerary;
        int iHashCode3 = (iHashCode2 + (planningItinerary == null ? 0 : planningItinerary.hashCode())) * 31;
        PlanningOfferSetGroup planningOfferSetGroup = this.offerSetGroup;
        int iHashCode4 = (iHashCode3 + (planningOfferSetGroup == null ? 0 : planningOfferSetGroup.hashCode())) * 31;
        OrderErrors orderErrors = this.errors;
        return iHashCode4 + (orderErrors != null ? orderErrors.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CreatePlanningOrderResponse(order=" + this.order + ", party=" + this.party + ", itinerary=" + this.itinerary + ", offerSetGroup=" + this.offerSetGroup + ", errors=" + this.errors + ")";
    }
}
