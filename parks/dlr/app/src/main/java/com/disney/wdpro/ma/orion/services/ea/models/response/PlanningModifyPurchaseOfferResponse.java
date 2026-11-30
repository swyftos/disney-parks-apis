package com.disney.wdpro.ma.orion.services.ea.models.response;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u000bHÆ\u0003JE\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020$HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006%"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningModifyPurchaseOfferResponse;", "", "party", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/Party;", "itinerary", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningItinerary;", "offerSet", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningOfferSet;", "invoice", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningModifiedInvoice;", "errors", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/OrderErrors;", "<init>", "(Lcom/disney/wdpro/ma/orion/services/ea/models/response/Party;Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningItinerary;Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningOfferSet;Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningModifiedInvoice;Lcom/disney/wdpro/ma/orion/services/ea/models/response/OrderErrors;)V", "getParty", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/Party;", "getItinerary", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningItinerary;", "getOfferSet", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningOfferSet;", "getInvoice", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningModifiedInvoice;", "getErrors", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/OrderErrors;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningModifyPurchaseOfferResponse {

    @Nullable
    private final OrderErrors errors;

    @Nullable
    private final PlanningModifiedInvoice invoice;

    @Nullable
    private final PlanningItinerary itinerary;

    @Nullable
    private final PlanningOfferSet offerSet;

    @Nullable
    private final Party party;

    public PlanningModifyPurchaseOfferResponse(@Nullable Party party, @Nullable PlanningItinerary planningItinerary, @Nullable PlanningOfferSet planningOfferSet, @Nullable PlanningModifiedInvoice planningModifiedInvoice, @Nullable OrderErrors orderErrors) {
        this.party = party;
        this.itinerary = planningItinerary;
        this.offerSet = planningOfferSet;
        this.invoice = planningModifiedInvoice;
        this.errors = orderErrors;
    }

    public static /* synthetic */ PlanningModifyPurchaseOfferResponse copy$default(PlanningModifyPurchaseOfferResponse planningModifyPurchaseOfferResponse, Party party, PlanningItinerary planningItinerary, PlanningOfferSet planningOfferSet, PlanningModifiedInvoice planningModifiedInvoice, OrderErrors orderErrors, int i, Object obj) {
        if ((i & 1) != 0) {
            party = planningModifyPurchaseOfferResponse.party;
        }
        if ((i & 2) != 0) {
            planningItinerary = planningModifyPurchaseOfferResponse.itinerary;
        }
        if ((i & 4) != 0) {
            planningOfferSet = planningModifyPurchaseOfferResponse.offerSet;
        }
        if ((i & 8) != 0) {
            planningModifiedInvoice = planningModifyPurchaseOfferResponse.invoice;
        }
        if ((i & 16) != 0) {
            orderErrors = planningModifyPurchaseOfferResponse.errors;
        }
        OrderErrors orderErrors2 = orderErrors;
        PlanningOfferSet planningOfferSet2 = planningOfferSet;
        return planningModifyPurchaseOfferResponse.copy(party, planningItinerary, planningOfferSet2, planningModifiedInvoice, orderErrors2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Party getParty() {
        return this.party;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PlanningItinerary getItinerary() {
        return this.itinerary;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PlanningOfferSet getOfferSet() {
        return this.offerSet;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final PlanningModifiedInvoice getInvoice() {
        return this.invoice;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final OrderErrors getErrors() {
        return this.errors;
    }

    @NotNull
    public final PlanningModifyPurchaseOfferResponse copy(@Nullable Party party, @Nullable PlanningItinerary itinerary, @Nullable PlanningOfferSet offerSet, @Nullable PlanningModifiedInvoice invoice, @Nullable OrderErrors errors) {
        return new PlanningModifyPurchaseOfferResponse(party, itinerary, offerSet, invoice, errors);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlanningModifyPurchaseOfferResponse)) {
            return false;
        }
        PlanningModifyPurchaseOfferResponse planningModifyPurchaseOfferResponse = (PlanningModifyPurchaseOfferResponse) other;
        return Intrinsics.areEqual(this.party, planningModifyPurchaseOfferResponse.party) && Intrinsics.areEqual(this.itinerary, planningModifyPurchaseOfferResponse.itinerary) && Intrinsics.areEqual(this.offerSet, planningModifyPurchaseOfferResponse.offerSet) && Intrinsics.areEqual(this.invoice, planningModifyPurchaseOfferResponse.invoice) && Intrinsics.areEqual(this.errors, planningModifyPurchaseOfferResponse.errors);
    }

    @Nullable
    public final OrderErrors getErrors() {
        return this.errors;
    }

    @Nullable
    public final PlanningModifiedInvoice getInvoice() {
        return this.invoice;
    }

    @Nullable
    public final PlanningItinerary getItinerary() {
        return this.itinerary;
    }

    @Nullable
    public final PlanningOfferSet getOfferSet() {
        return this.offerSet;
    }

    @Nullable
    public final Party getParty() {
        return this.party;
    }

    public int hashCode() {
        Party party = this.party;
        int iHashCode = (party == null ? 0 : party.hashCode()) * 31;
        PlanningItinerary planningItinerary = this.itinerary;
        int iHashCode2 = (iHashCode + (planningItinerary == null ? 0 : planningItinerary.hashCode())) * 31;
        PlanningOfferSet planningOfferSet = this.offerSet;
        int iHashCode3 = (iHashCode2 + (planningOfferSet == null ? 0 : planningOfferSet.hashCode())) * 31;
        PlanningModifiedInvoice planningModifiedInvoice = this.invoice;
        int iHashCode4 = (iHashCode3 + (planningModifiedInvoice == null ? 0 : planningModifiedInvoice.hashCode())) * 31;
        OrderErrors orderErrors = this.errors;
        return iHashCode4 + (orderErrors != null ? orderErrors.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PlanningModifyPurchaseOfferResponse(party=" + this.party + ", itinerary=" + this.itinerary + ", offerSet=" + this.offerSet + ", invoice=" + this.invoice + ", errors=" + this.errors + ")";
    }
}
