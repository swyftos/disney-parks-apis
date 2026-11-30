package com.disney.wdpro.ma.orion.services.ea.models;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningPurchaseUltimateOrderResponse;", "", "order", "Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningOrder;", "party", "Lcom/disney/wdpro/ma/orion/services/ea/models/Party;", "expirySeconds", "", "<init>", "(Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningOrder;Lcom/disney/wdpro/ma/orion/services/ea/models/Party;I)V", "getOrder", "()Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningOrder;", "getParty", "()Lcom/disney/wdpro/ma/orion/services/ea/models/Party;", "getExpirySeconds", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningPurchaseUltimateOrderResponse {
    private final int expirySeconds;

    @NotNull
    private final PlanningOrder order;

    @NotNull
    private final Party party;

    public PlanningPurchaseUltimateOrderResponse(@NotNull PlanningOrder planningOrder, @NotNull Party party, int i) {
        Intrinsics.checkNotNullParameter(planningOrder, "order");
        Intrinsics.checkNotNullParameter(party, "party");
        this.order = planningOrder;
        this.party = party;
        this.expirySeconds = i;
    }

    public static /* synthetic */ PlanningPurchaseUltimateOrderResponse copy$default(PlanningPurchaseUltimateOrderResponse planningPurchaseUltimateOrderResponse, PlanningOrder planningOrder, Party party, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            planningOrder = planningPurchaseUltimateOrderResponse.order;
        }
        if ((i2 & 2) != 0) {
            party = planningPurchaseUltimateOrderResponse.party;
        }
        if ((i2 & 4) != 0) {
            i = planningPurchaseUltimateOrderResponse.expirySeconds;
        }
        return planningPurchaseUltimateOrderResponse.copy(planningOrder, party, i);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PlanningOrder getOrder() {
        return this.order;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Party getParty() {
        return this.party;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getExpirySeconds() {
        return this.expirySeconds;
    }

    @NotNull
    public final PlanningPurchaseUltimateOrderResponse copy(@NotNull PlanningOrder order, @NotNull Party party, int expirySeconds) {
        Intrinsics.checkNotNullParameter(order, "order");
        Intrinsics.checkNotNullParameter(party, "party");
        return new PlanningPurchaseUltimateOrderResponse(order, party, expirySeconds);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlanningPurchaseUltimateOrderResponse)) {
            return false;
        }
        PlanningPurchaseUltimateOrderResponse planningPurchaseUltimateOrderResponse = (PlanningPurchaseUltimateOrderResponse) other;
        return Intrinsics.areEqual(this.order, planningPurchaseUltimateOrderResponse.order) && Intrinsics.areEqual(this.party, planningPurchaseUltimateOrderResponse.party) && this.expirySeconds == planningPurchaseUltimateOrderResponse.expirySeconds;
    }

    public final int getExpirySeconds() {
        return this.expirySeconds;
    }

    @NotNull
    public final PlanningOrder getOrder() {
        return this.order;
    }

    @NotNull
    public final Party getParty() {
        return this.party;
    }

    public int hashCode() {
        return (((this.order.hashCode() * 31) + this.party.hashCode()) * 31) + Integer.hashCode(this.expirySeconds);
    }

    @NotNull
    public String toString() {
        return "PlanningPurchaseUltimateOrderResponse(order=" + this.order + ", party=" + this.party + ", expirySeconds=" + this.expirySeconds + ")";
    }
}
