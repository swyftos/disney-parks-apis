package com.disney.wdpro.ma.orion.services.ea.models.response;

import java.time.LocalDate;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BS\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007HÆ\u0003J\u0010\u0010 \u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0017J\u0010\u0010!\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0017J\u0010\u0010\"\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0017J\u000b\u0010#\u001a\u0004\u0018\u00010\rHÆ\u0003Jh\u0010$\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rHÆ\u0001¢\u0006\u0002\u0010%J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020*HÖ\u0001J\t\u0010+\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017R\u0015\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0019\u0010\u0017R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u001a\u0010\u0017R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006,"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningOrderItem;", "", "id", "", "planningProduct", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningOrderProduct;", "guestIds", "", "pricePer", "", "total", "subtotal", "productDate", "Ljava/time/LocalDate;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningOrderProduct;Ljava/util/List;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/time/LocalDate;)V", "getId", "()Ljava/lang/String;", "getPlanningProduct", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningOrderProduct;", "getGuestIds", "()Ljava/util/List;", "getPricePer", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getTotal", "getSubtotal", "getProductDate", "()Ljava/time/LocalDate;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningOrderProduct;Ljava/util/List;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/time/LocalDate;)Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningOrderItem;", "equals", "", "other", "hashCode", "", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningOrderItem {

    @Nullable
    private final List<String> guestIds;

    @Nullable
    private final String id;

    @Nullable
    private final PlanningOrderProduct planningProduct;

    @Nullable
    private final Float pricePer;

    @Nullable
    private final LocalDate productDate;

    @Nullable
    private final Float subtotal;

    @Nullable
    private final Float total;

    public PlanningOrderItem(@Nullable String str, @Nullable PlanningOrderProduct planningOrderProduct, @Nullable List<String> list, @Nullable Float f, @Nullable Float f2, @Nullable Float f3, @Nullable LocalDate localDate) {
        this.id = str;
        this.planningProduct = planningOrderProduct;
        this.guestIds = list;
        this.pricePer = f;
        this.total = f2;
        this.subtotal = f3;
        this.productDate = localDate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlanningOrderItem copy$default(PlanningOrderItem planningOrderItem, String str, PlanningOrderProduct planningOrderProduct, List list, Float f, Float f2, Float f3, LocalDate localDate, int i, Object obj) {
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
            f2 = planningOrderItem.total;
        }
        if ((i & 32) != 0) {
            f3 = planningOrderItem.subtotal;
        }
        if ((i & 64) != 0) {
            localDate = planningOrderItem.productDate;
        }
        Float f4 = f3;
        LocalDate localDate2 = localDate;
        Float f5 = f2;
        List list2 = list;
        return planningOrderItem.copy(str, planningOrderProduct, list2, f, f5, f4, localDate2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PlanningOrderProduct getPlanningProduct() {
        return this.planningProduct;
    }

    @Nullable
    public final List<String> component3() {
        return this.guestIds;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Float getPricePer() {
        return this.pricePer;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Float getTotal() {
        return this.total;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Float getSubtotal() {
        return this.subtotal;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final LocalDate getProductDate() {
        return this.productDate;
    }

    @NotNull
    public final PlanningOrderItem copy(@Nullable String id, @Nullable PlanningOrderProduct planningProduct, @Nullable List<String> guestIds, @Nullable Float pricePer, @Nullable Float total, @Nullable Float subtotal, @Nullable LocalDate productDate) {
        return new PlanningOrderItem(id, planningProduct, guestIds, pricePer, total, subtotal, productDate);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlanningOrderItem)) {
            return false;
        }
        PlanningOrderItem planningOrderItem = (PlanningOrderItem) other;
        return Intrinsics.areEqual(this.id, planningOrderItem.id) && Intrinsics.areEqual(this.planningProduct, planningOrderItem.planningProduct) && Intrinsics.areEqual(this.guestIds, planningOrderItem.guestIds) && Intrinsics.areEqual(this.pricePer, planningOrderItem.pricePer) && Intrinsics.areEqual(this.total, planningOrderItem.total) && Intrinsics.areEqual(this.subtotal, planningOrderItem.subtotal) && Intrinsics.areEqual(this.productDate, planningOrderItem.productDate);
    }

    @Nullable
    public final List<String> getGuestIds() {
        return this.guestIds;
    }

    @Nullable
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final PlanningOrderProduct getPlanningProduct() {
        return this.planningProduct;
    }

    @Nullable
    public final Float getPricePer() {
        return this.pricePer;
    }

    @Nullable
    public final LocalDate getProductDate() {
        return this.productDate;
    }

    @Nullable
    public final Float getSubtotal() {
        return this.subtotal;
    }

    @Nullable
    public final Float getTotal() {
        return this.total;
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        PlanningOrderProduct planningOrderProduct = this.planningProduct;
        int iHashCode2 = (iHashCode + (planningOrderProduct == null ? 0 : planningOrderProduct.hashCode())) * 31;
        List<String> list = this.guestIds;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        Float f = this.pricePer;
        int iHashCode4 = (iHashCode3 + (f == null ? 0 : f.hashCode())) * 31;
        Float f2 = this.total;
        int iHashCode5 = (iHashCode4 + (f2 == null ? 0 : f2.hashCode())) * 31;
        Float f3 = this.subtotal;
        int iHashCode6 = (iHashCode5 + (f3 == null ? 0 : f3.hashCode())) * 31;
        LocalDate localDate = this.productDate;
        return iHashCode6 + (localDate != null ? localDate.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PlanningOrderItem(id=" + this.id + ", planningProduct=" + this.planningProduct + ", guestIds=" + this.guestIds + ", pricePer=" + this.pricePer + ", total=" + this.total + ", subtotal=" + this.subtotal + ", productDate=" + this.productDate + ")";
    }
}
