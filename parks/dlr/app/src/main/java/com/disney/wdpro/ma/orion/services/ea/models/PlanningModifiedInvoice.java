package com.disney.wdpro.ma.orion.services.ea.models;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningModifiedInvoice;", "", "originalOrder", "Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningOrder;", "originalOrderItem", "Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningOriginalItemDetails;", "pendingModification", "Lcom/disney/wdpro/ma/orion/services/ea/models/PendingOrderModification;", "<init>", "(Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningOrder;Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningOriginalItemDetails;Lcom/disney/wdpro/ma/orion/services/ea/models/PendingOrderModification;)V", "getOriginalOrder", "()Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningOrder;", "getOriginalOrderItem", "()Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningOriginalItemDetails;", "getPendingModification", "()Lcom/disney/wdpro/ma/orion/services/ea/models/PendingOrderModification;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningModifiedInvoice {

    @NotNull
    private final PlanningOrder originalOrder;

    @NotNull
    private final PlanningOriginalItemDetails originalOrderItem;

    @NotNull
    private final PendingOrderModification pendingModification;

    public PlanningModifiedInvoice(@NotNull PlanningOrder planningOrder, @NotNull PlanningOriginalItemDetails planningOriginalItemDetails, @NotNull PendingOrderModification pendingOrderModification) {
        Intrinsics.checkNotNullParameter(planningOrder, "originalOrder");
        Intrinsics.checkNotNullParameter(planningOriginalItemDetails, "originalOrderItem");
        Intrinsics.checkNotNullParameter(pendingOrderModification, "pendingModification");
        this.originalOrder = planningOrder;
        this.originalOrderItem = planningOriginalItemDetails;
        this.pendingModification = pendingOrderModification;
    }

    public static /* synthetic */ PlanningModifiedInvoice copy$default(PlanningModifiedInvoice planningModifiedInvoice, PlanningOrder planningOrder, PlanningOriginalItemDetails planningOriginalItemDetails, PendingOrderModification pendingOrderModification, int i, Object obj) {
        if ((i & 1) != 0) {
            planningOrder = planningModifiedInvoice.originalOrder;
        }
        if ((i & 2) != 0) {
            planningOriginalItemDetails = planningModifiedInvoice.originalOrderItem;
        }
        if ((i & 4) != 0) {
            pendingOrderModification = planningModifiedInvoice.pendingModification;
        }
        return planningModifiedInvoice.copy(planningOrder, planningOriginalItemDetails, pendingOrderModification);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PlanningOrder getOriginalOrder() {
        return this.originalOrder;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PlanningOriginalItemDetails getOriginalOrderItem() {
        return this.originalOrderItem;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PendingOrderModification getPendingModification() {
        return this.pendingModification;
    }

    @NotNull
    public final PlanningModifiedInvoice copy(@NotNull PlanningOrder originalOrder, @NotNull PlanningOriginalItemDetails originalOrderItem, @NotNull PendingOrderModification pendingModification) {
        Intrinsics.checkNotNullParameter(originalOrder, "originalOrder");
        Intrinsics.checkNotNullParameter(originalOrderItem, "originalOrderItem");
        Intrinsics.checkNotNullParameter(pendingModification, "pendingModification");
        return new PlanningModifiedInvoice(originalOrder, originalOrderItem, pendingModification);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlanningModifiedInvoice)) {
            return false;
        }
        PlanningModifiedInvoice planningModifiedInvoice = (PlanningModifiedInvoice) other;
        return Intrinsics.areEqual(this.originalOrder, planningModifiedInvoice.originalOrder) && Intrinsics.areEqual(this.originalOrderItem, planningModifiedInvoice.originalOrderItem) && Intrinsics.areEqual(this.pendingModification, planningModifiedInvoice.pendingModification);
    }

    @NotNull
    public final PlanningOrder getOriginalOrder() {
        return this.originalOrder;
    }

    @NotNull
    public final PlanningOriginalItemDetails getOriginalOrderItem() {
        return this.originalOrderItem;
    }

    @NotNull
    public final PendingOrderModification getPendingModification() {
        return this.pendingModification;
    }

    public int hashCode() {
        return (((this.originalOrder.hashCode() * 31) + this.originalOrderItem.hashCode()) * 31) + this.pendingModification.hashCode();
    }

    @NotNull
    public String toString() {
        return "PlanningModifiedInvoice(originalOrder=" + this.originalOrder + ", originalOrderItem=" + this.originalOrderItem + ", pendingModification=" + this.pendingModification + ")";
    }
}
