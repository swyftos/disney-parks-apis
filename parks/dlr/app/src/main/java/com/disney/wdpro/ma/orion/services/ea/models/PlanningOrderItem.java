package com.disney.wdpro.ma.orion.services.ea.models;

import java.time.LocalDate;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J\t\u0010\u001d\u001a\u00020\tHÆ\u0003J\t\u0010\u001e\u001a\u00020\tHÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\fHÆ\u0003JM\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006'"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningOrderItem;", "", "id", "", "planningProduct", "Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningOrderProduct;", "guestIds", "", "pricePer", "", "subtotal", "productDate", "Ljava/time/LocalDate;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningOrderProduct;Ljava/util/List;FFLjava/time/LocalDate;)V", "getId", "()Ljava/lang/String;", "getPlanningProduct", "()Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningOrderProduct;", "getGuestIds", "()Ljava/util/List;", "getPricePer", "()F", "getSubtotal", "getProductDate", "()Ljava/time/LocalDate;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningOrderItem {

    @NotNull
    private final List<String> guestIds;

    @NotNull
    private final String id;

    @NotNull
    private final PlanningOrderProduct planningProduct;
    private final float pricePer;

    @Nullable
    private final LocalDate productDate;
    private final float subtotal;

    public PlanningOrderItem(@NotNull String str, @NotNull PlanningOrderProduct planningOrderProduct, @NotNull List<String> list, float f, float f2, @Nullable LocalDate localDate) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(planningOrderProduct, "planningProduct");
        Intrinsics.checkNotNullParameter(list, "guestIds");
        this.id = str;
        this.planningProduct = planningOrderProduct;
        this.guestIds = list;
        this.pricePer = f;
        this.subtotal = f2;
        this.productDate = localDate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlanningOrderItem copy$default(PlanningOrderItem planningOrderItem, String str, PlanningOrderProduct planningOrderProduct, List list, float f, float f2, LocalDate localDate, int i, Object obj) {
        if ((i & 1) != 0) {
            str = planningOrderItem.id;
        }
        if ((i & 2) != 0) {
            planningOrderProduct = planningOrderItem.planningProduct;
        }
        if ((i & 4) != 0) {
            list = planningOrderItem.guestIds;
        }
        if ((i & 8) != 0) {
            f = planningOrderItem.pricePer;
        }
        if ((i & 16) != 0) {
            f2 = planningOrderItem.subtotal;
        }
        if ((i & 32) != 0) {
            localDate = planningOrderItem.productDate;
        }
        float f3 = f2;
        LocalDate localDate2 = localDate;
        return planningOrderItem.copy(str, planningOrderProduct, list, f, f3, localDate2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PlanningOrderProduct getPlanningProduct() {
        return this.planningProduct;
    }

    @NotNull
    public final List<String> component3() {
        return this.guestIds;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getPricePer() {
        return this.pricePer;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final float getSubtotal() {
        return this.subtotal;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final LocalDate getProductDate() {
        return this.productDate;
    }

    @NotNull
    public final PlanningOrderItem copy(@NotNull String id, @NotNull PlanningOrderProduct planningProduct, @NotNull List<String> guestIds, float pricePer, float subtotal, @Nullable LocalDate productDate) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(planningProduct, "planningProduct");
        Intrinsics.checkNotNullParameter(guestIds, "guestIds");
        return new PlanningOrderItem(id, planningProduct, guestIds, pricePer, subtotal, productDate);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlanningOrderItem)) {
            return false;
        }
        PlanningOrderItem planningOrderItem = (PlanningOrderItem) other;
        return Intrinsics.areEqual(this.id, planningOrderItem.id) && Intrinsics.areEqual(this.planningProduct, planningOrderItem.planningProduct) && Intrinsics.areEqual(this.guestIds, planningOrderItem.guestIds) && Float.compare(this.pricePer, planningOrderItem.pricePer) == 0 && Float.compare(this.subtotal, planningOrderItem.subtotal) == 0 && Intrinsics.areEqual(this.productDate, planningOrderItem.productDate);
    }

    @NotNull
    public final List<String> getGuestIds() {
        return this.guestIds;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final PlanningOrderProduct getPlanningProduct() {
        return this.planningProduct;
    }

    public final float getPricePer() {
        return this.pricePer;
    }

    @Nullable
    public final LocalDate getProductDate() {
        return this.productDate;
    }

    public final float getSubtotal() {
        return this.subtotal;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.id.hashCode() * 31) + this.planningProduct.hashCode()) * 31) + this.guestIds.hashCode()) * 31) + Float.hashCode(this.pricePer)) * 31) + Float.hashCode(this.subtotal)) * 31;
        LocalDate localDate = this.productDate;
        return iHashCode + (localDate == null ? 0 : localDate.hashCode());
    }

    @NotNull
    public String toString() {
        return "PlanningOrderItem(id=" + this.id + ", planningProduct=" + this.planningProduct + ", guestIds=" + this.guestIds + ", pricePer=" + this.pricePer + ", subtotal=" + this.subtotal + ", productDate=" + this.productDate + ")";
    }
}
