package com.disney.wdpro.ma.orion.services.ea.models.response;

import java.time.LocalDate;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningOriginalItemDetails;", "", "orderItem", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningOrderItem;", "date", "Ljava/time/LocalDate;", "bookedExperiences", "", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningBookedExperience;", "<init>", "(Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningOrderItem;Ljava/time/LocalDate;Ljava/util/List;)V", "getOrderItem", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningOrderItem;", "getDate", "()Ljava/time/LocalDate;", "getBookedExperiences", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningOriginalItemDetails {

    @Nullable
    private final List<PlanningBookedExperience> bookedExperiences;

    @Nullable
    private final LocalDate date;

    @Nullable
    private final PlanningOrderItem orderItem;

    public PlanningOriginalItemDetails(@Nullable PlanningOrderItem planningOrderItem, @Nullable LocalDate localDate, @Nullable List<PlanningBookedExperience> list) {
        this.orderItem = planningOrderItem;
        this.date = localDate;
        this.bookedExperiences = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlanningOriginalItemDetails copy$default(PlanningOriginalItemDetails planningOriginalItemDetails, PlanningOrderItem planningOrderItem, LocalDate localDate, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            planningOrderItem = planningOriginalItemDetails.orderItem;
        }
        if ((i & 2) != 0) {
            localDate = planningOriginalItemDetails.date;
        }
        if ((i & 4) != 0) {
            list = planningOriginalItemDetails.bookedExperiences;
        }
        return planningOriginalItemDetails.copy(planningOrderItem, localDate, list);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PlanningOrderItem getOrderItem() {
        return this.orderItem;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LocalDate getDate() {
        return this.date;
    }

    @Nullable
    public final List<PlanningBookedExperience> component3() {
        return this.bookedExperiences;
    }

    @NotNull
    public final PlanningOriginalItemDetails copy(@Nullable PlanningOrderItem orderItem, @Nullable LocalDate date, @Nullable List<PlanningBookedExperience> bookedExperiences) {
        return new PlanningOriginalItemDetails(orderItem, date, bookedExperiences);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlanningOriginalItemDetails)) {
            return false;
        }
        PlanningOriginalItemDetails planningOriginalItemDetails = (PlanningOriginalItemDetails) other;
        return Intrinsics.areEqual(this.orderItem, planningOriginalItemDetails.orderItem) && Intrinsics.areEqual(this.date, planningOriginalItemDetails.date) && Intrinsics.areEqual(this.bookedExperiences, planningOriginalItemDetails.bookedExperiences);
    }

    @Nullable
    public final List<PlanningBookedExperience> getBookedExperiences() {
        return this.bookedExperiences;
    }

    @Nullable
    public final LocalDate getDate() {
        return this.date;
    }

    @Nullable
    public final PlanningOrderItem getOrderItem() {
        return this.orderItem;
    }

    public int hashCode() {
        PlanningOrderItem planningOrderItem = this.orderItem;
        int iHashCode = (planningOrderItem == null ? 0 : planningOrderItem.hashCode()) * 31;
        LocalDate localDate = this.date;
        int iHashCode2 = (iHashCode + (localDate == null ? 0 : localDate.hashCode())) * 31;
        List<PlanningBookedExperience> list = this.bookedExperiences;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PlanningOriginalItemDetails(orderItem=" + this.orderItem + ", date=" + this.date + ", bookedExperiences=" + this.bookedExperiences + ")";
    }
}
