package com.disney.wdpro.ma.orion.services.ea.models.response;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0012J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0012J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0012JP\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0015\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0014\u0010\u0012R\u0015\u0010\n\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0015\u0010\u0012¨\u0006#"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningFulfilledOrder;", "", "id", "", "items", "", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningFulfilledOrderItem;", "subtotal", "", "tax", "total", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;)V", "getId", "()Ljava/lang/String;", "getItems", "()Ljava/util/List;", "getSubtotal", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getTax", "getTotal", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;)Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningFulfilledOrder;", "equals", "", "other", "hashCode", "", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningFulfilledOrder {

    @Nullable
    private final String id;

    @Nullable
    private final List<PlanningFulfilledOrderItem> items;

    @Nullable
    private final Float subtotal;

    @Nullable
    private final Float tax;

    @Nullable
    private final Float total;

    public PlanningFulfilledOrder(@Nullable String str, @Nullable List<PlanningFulfilledOrderItem> list, @Nullable Float f, @Nullable Float f2, @Nullable Float f3) {
        this.id = str;
        this.items = list;
        this.subtotal = f;
        this.tax = f2;
        this.total = f3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlanningFulfilledOrder copy$default(PlanningFulfilledOrder planningFulfilledOrder, String str, List list, Float f, Float f2, Float f3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = planningFulfilledOrder.id;
        }
        if ((i & 2) != 0) {
            list = planningFulfilledOrder.items;
        }
        if ((i & 4) != 0) {
            f = planningFulfilledOrder.subtotal;
        }
        if ((i & 8) != 0) {
            f2 = planningFulfilledOrder.tax;
        }
        if ((i & 16) != 0) {
            f3 = planningFulfilledOrder.total;
        }
        Float f4 = f3;
        Float f5 = f;
        return planningFulfilledOrder.copy(str, list, f5, f2, f4);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final List<PlanningFulfilledOrderItem> component2() {
        return this.items;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Float getSubtotal() {
        return this.subtotal;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Float getTax() {
        return this.tax;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Float getTotal() {
        return this.total;
    }

    @NotNull
    public final PlanningFulfilledOrder copy(@Nullable String id, @Nullable List<PlanningFulfilledOrderItem> items, @Nullable Float subtotal, @Nullable Float tax, @Nullable Float total) {
        return new PlanningFulfilledOrder(id, items, subtotal, tax, total);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlanningFulfilledOrder)) {
            return false;
        }
        PlanningFulfilledOrder planningFulfilledOrder = (PlanningFulfilledOrder) other;
        return Intrinsics.areEqual(this.id, planningFulfilledOrder.id) && Intrinsics.areEqual(this.items, planningFulfilledOrder.items) && Intrinsics.areEqual(this.subtotal, planningFulfilledOrder.subtotal) && Intrinsics.areEqual(this.tax, planningFulfilledOrder.tax) && Intrinsics.areEqual(this.total, planningFulfilledOrder.total);
    }

    @Nullable
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final List<PlanningFulfilledOrderItem> getItems() {
        return this.items;
    }

    @Nullable
    public final Float getSubtotal() {
        return this.subtotal;
    }

    @Nullable
    public final Float getTax() {
        return this.tax;
    }

    @Nullable
    public final Float getTotal() {
        return this.total;
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<PlanningFulfilledOrderItem> list = this.items;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Float f = this.subtotal;
        int iHashCode3 = (iHashCode2 + (f == null ? 0 : f.hashCode())) * 31;
        Float f2 = this.tax;
        int iHashCode4 = (iHashCode3 + (f2 == null ? 0 : f2.hashCode())) * 31;
        Float f3 = this.total;
        return iHashCode4 + (f3 != null ? f3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PlanningFulfilledOrder(id=" + this.id + ", items=" + this.items + ", subtotal=" + this.subtotal + ", tax=" + this.tax + ", total=" + this.total + ")";
    }
}
