package com.disney.wdpro.ma.orion.services.ea.models.response;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u000fJ2\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningPurchaseUltimateOrderResponse;", "", "order", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningOrder;", "party", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/Party;", "expirySeconds", "", "<init>", "(Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningOrder;Lcom/disney/wdpro/ma/orion/services/ea/models/response/Party;Ljava/lang/Integer;)V", "getOrder", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningOrder;", "getParty", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/Party;", "getExpirySeconds", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "copy", "(Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningOrder;Lcom/disney/wdpro/ma/orion/services/ea/models/response/Party;Ljava/lang/Integer;)Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningPurchaseUltimateOrderResponse;", "equals", "", "other", "hashCode", "toString", "", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningPurchaseUltimateOrderResponse {

    @Nullable
    private final Integer expirySeconds;

    @Nullable
    private final PlanningOrder order;

    @Nullable
    private final Party party;

    public PlanningPurchaseUltimateOrderResponse(@Nullable PlanningOrder planningOrder, @Nullable Party party, @Nullable Integer num) {
        this.order = planningOrder;
        this.party = party;
        this.expirySeconds = num;
    }

    public static /* synthetic */ PlanningPurchaseUltimateOrderResponse copy$default(PlanningPurchaseUltimateOrderResponse planningPurchaseUltimateOrderResponse, PlanningOrder planningOrder, Party party, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            planningOrder = planningPurchaseUltimateOrderResponse.order;
        }
        if ((i & 2) != 0) {
            party = planningPurchaseUltimateOrderResponse.party;
        }
        if ((i & 4) != 0) {
            num = planningPurchaseUltimateOrderResponse.expirySeconds;
        }
        return planningPurchaseUltimateOrderResponse.copy(planningOrder, party, num);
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
    public final Integer getExpirySeconds() {
        return this.expirySeconds;
    }

    @NotNull
    public final PlanningPurchaseUltimateOrderResponse copy(@Nullable PlanningOrder order, @Nullable Party party, @Nullable Integer expirySeconds) {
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
        return Intrinsics.areEqual(this.order, planningPurchaseUltimateOrderResponse.order) && Intrinsics.areEqual(this.party, planningPurchaseUltimateOrderResponse.party) && Intrinsics.areEqual(this.expirySeconds, planningPurchaseUltimateOrderResponse.expirySeconds);
    }

    @Nullable
    public final Integer getExpirySeconds() {
        return this.expirySeconds;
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
        Integer num = this.expirySeconds;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PlanningPurchaseUltimateOrderResponse(order=" + this.order + ", party=" + this.party + ", expirySeconds=" + this.expirySeconds + ")";
    }
}
