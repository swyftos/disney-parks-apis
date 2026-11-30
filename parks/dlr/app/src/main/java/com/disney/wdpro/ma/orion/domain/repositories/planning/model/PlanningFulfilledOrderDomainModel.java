package com.disney.wdpro.ma.orion.domain.repositories.planning.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J\t\u0010\u0018\u001a\u00020\bHÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003JA\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\bHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012¨\u0006!"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningFulfilledOrderDomainModel;", "", "id", "", "items", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningFulfilledOrderItemDomainModel;", "subtotal", "", "tax", "total", "<init>", "(Ljava/lang/String;Ljava/util/List;FFF)V", "getId", "()Ljava/lang/String;", "getItems", "()Ljava/util/List;", "getSubtotal", "()F", "getTax", "getTotal", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningFulfilledOrderDomainModel {

    @NotNull
    private final String id;

    @NotNull
    private final List<PlanningFulfilledOrderItemDomainModel> items;
    private final float subtotal;
    private final float tax;
    private final float total;

    public PlanningFulfilledOrderDomainModel(@NotNull String str, @NotNull List<PlanningFulfilledOrderItemDomainModel> list, float f, float f2, float f3) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(list, "items");
        this.id = str;
        this.items = list;
        this.subtotal = f;
        this.tax = f2;
        this.total = f3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlanningFulfilledOrderDomainModel copy$default(PlanningFulfilledOrderDomainModel planningFulfilledOrderDomainModel, String str, List list, float f, float f2, float f3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = planningFulfilledOrderDomainModel.id;
        }
        if ((i & 2) != 0) {
            list = planningFulfilledOrderDomainModel.items;
        }
        if ((i & 4) != 0) {
            f = planningFulfilledOrderDomainModel.subtotal;
        }
        if ((i & 8) != 0) {
            f2 = planningFulfilledOrderDomainModel.tax;
        }
        if ((i & 16) != 0) {
            f3 = planningFulfilledOrderDomainModel.total;
        }
        float f4 = f3;
        float f5 = f;
        return planningFulfilledOrderDomainModel.copy(str, list, f5, f2, f4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final List<PlanningFulfilledOrderItemDomainModel> component2() {
        return this.items;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getSubtotal() {
        return this.subtotal;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getTax() {
        return this.tax;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final float getTotal() {
        return this.total;
    }

    @NotNull
    public final PlanningFulfilledOrderDomainModel copy(@NotNull String id, @NotNull List<PlanningFulfilledOrderItemDomainModel> items, float subtotal, float tax, float total) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(items, "items");
        return new PlanningFulfilledOrderDomainModel(id, items, subtotal, tax, total);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlanningFulfilledOrderDomainModel)) {
            return false;
        }
        PlanningFulfilledOrderDomainModel planningFulfilledOrderDomainModel = (PlanningFulfilledOrderDomainModel) other;
        return Intrinsics.areEqual(this.id, planningFulfilledOrderDomainModel.id) && Intrinsics.areEqual(this.items, planningFulfilledOrderDomainModel.items) && Float.compare(this.subtotal, planningFulfilledOrderDomainModel.subtotal) == 0 && Float.compare(this.tax, planningFulfilledOrderDomainModel.tax) == 0 && Float.compare(this.total, planningFulfilledOrderDomainModel.total) == 0;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final List<PlanningFulfilledOrderItemDomainModel> getItems() {
        return this.items;
    }

    public final float getSubtotal() {
        return this.subtotal;
    }

    public final float getTax() {
        return this.tax;
    }

    public final float getTotal() {
        return this.total;
    }

    public int hashCode() {
        return (((((((this.id.hashCode() * 31) + this.items.hashCode()) * 31) + Float.hashCode(this.subtotal)) * 31) + Float.hashCode(this.tax)) * 31) + Float.hashCode(this.total);
    }

    @NotNull
    public String toString() {
        return "PlanningFulfilledOrderDomainModel(id=" + this.id + ", items=" + this.items + ", subtotal=" + this.subtotal + ", tax=" + this.tax + ", total=" + this.total + ")";
    }
}
