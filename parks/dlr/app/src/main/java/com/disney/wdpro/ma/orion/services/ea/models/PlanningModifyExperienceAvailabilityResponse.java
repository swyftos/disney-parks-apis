package com.disney.wdpro.ma.orion.services.ea.models;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0007¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007HÆ\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007HÆ\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0007HÆ\u0003J]\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00072\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0007HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013¨\u0006$"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningModifyExperienceAvailabilityResponse;", "", "parkId", "", "currentExperience", "Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningModificationExperience;", "preferredExperiences", "", "availableExperiences", "closedExperiences", "orders", "Lcom/disney/wdpro/ma/orion/services/ea/models/OrderGuestDetails;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningModificationExperience;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getParkId", "()Ljava/lang/String;", "getCurrentExperience", "()Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningModificationExperience;", "getPreferredExperiences", "()Ljava/util/List;", "getAvailableExperiences", "getClosedExperiences", "getOrders", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningModifyExperienceAvailabilityResponse {

    @NotNull
    private final List<PlanningModificationExperience> availableExperiences;

    @NotNull
    private final List<PlanningModificationExperience> closedExperiences;

    @NotNull
    private final PlanningModificationExperience currentExperience;

    @NotNull
    private final List<OrderGuestDetails> orders;

    @NotNull
    private final String parkId;

    @NotNull
    private final List<PlanningModificationExperience> preferredExperiences;

    public PlanningModifyExperienceAvailabilityResponse(@NotNull String str, @NotNull PlanningModificationExperience planningModificationExperience, @NotNull List<PlanningModificationExperience> list, @NotNull List<PlanningModificationExperience> list2, @NotNull List<PlanningModificationExperience> list3, @NotNull List<OrderGuestDetails> list4) {
        Intrinsics.checkNotNullParameter(str, "parkId");
        Intrinsics.checkNotNullParameter(planningModificationExperience, "currentExperience");
        Intrinsics.checkNotNullParameter(list, "preferredExperiences");
        Intrinsics.checkNotNullParameter(list2, "availableExperiences");
        Intrinsics.checkNotNullParameter(list3, "closedExperiences");
        Intrinsics.checkNotNullParameter(list4, "orders");
        this.parkId = str;
        this.currentExperience = planningModificationExperience;
        this.preferredExperiences = list;
        this.availableExperiences = list2;
        this.closedExperiences = list3;
        this.orders = list4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlanningModifyExperienceAvailabilityResponse copy$default(PlanningModifyExperienceAvailabilityResponse planningModifyExperienceAvailabilityResponse, String str, PlanningModificationExperience planningModificationExperience, List list, List list2, List list3, List list4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = planningModifyExperienceAvailabilityResponse.parkId;
        }
        if ((i & 2) != 0) {
            planningModificationExperience = planningModifyExperienceAvailabilityResponse.currentExperience;
        }
        if ((i & 4) != 0) {
            list = planningModifyExperienceAvailabilityResponse.preferredExperiences;
        }
        if ((i & 8) != 0) {
            list2 = planningModifyExperienceAvailabilityResponse.availableExperiences;
        }
        if ((i & 16) != 0) {
            list3 = planningModifyExperienceAvailabilityResponse.closedExperiences;
        }
        if ((i & 32) != 0) {
            list4 = planningModifyExperienceAvailabilityResponse.orders;
        }
        List list5 = list3;
        List list6 = list4;
        return planningModifyExperienceAvailabilityResponse.copy(str, planningModificationExperience, list, list2, list5, list6);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getParkId() {
        return this.parkId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PlanningModificationExperience getCurrentExperience() {
        return this.currentExperience;
    }

    @NotNull
    public final List<PlanningModificationExperience> component3() {
        return this.preferredExperiences;
    }

    @NotNull
    public final List<PlanningModificationExperience> component4() {
        return this.availableExperiences;
    }

    @NotNull
    public final List<PlanningModificationExperience> component5() {
        return this.closedExperiences;
    }

    @NotNull
    public final List<OrderGuestDetails> component6() {
        return this.orders;
    }

    @NotNull
    public final PlanningModifyExperienceAvailabilityResponse copy(@NotNull String parkId, @NotNull PlanningModificationExperience currentExperience, @NotNull List<PlanningModificationExperience> preferredExperiences, @NotNull List<PlanningModificationExperience> availableExperiences, @NotNull List<PlanningModificationExperience> closedExperiences, @NotNull List<OrderGuestDetails> orders) {
        Intrinsics.checkNotNullParameter(parkId, "parkId");
        Intrinsics.checkNotNullParameter(currentExperience, "currentExperience");
        Intrinsics.checkNotNullParameter(preferredExperiences, "preferredExperiences");
        Intrinsics.checkNotNullParameter(availableExperiences, "availableExperiences");
        Intrinsics.checkNotNullParameter(closedExperiences, "closedExperiences");
        Intrinsics.checkNotNullParameter(orders, "orders");
        return new PlanningModifyExperienceAvailabilityResponse(parkId, currentExperience, preferredExperiences, availableExperiences, closedExperiences, orders);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlanningModifyExperienceAvailabilityResponse)) {
            return false;
        }
        PlanningModifyExperienceAvailabilityResponse planningModifyExperienceAvailabilityResponse = (PlanningModifyExperienceAvailabilityResponse) other;
        return Intrinsics.areEqual(this.parkId, planningModifyExperienceAvailabilityResponse.parkId) && Intrinsics.areEqual(this.currentExperience, planningModifyExperienceAvailabilityResponse.currentExperience) && Intrinsics.areEqual(this.preferredExperiences, planningModifyExperienceAvailabilityResponse.preferredExperiences) && Intrinsics.areEqual(this.availableExperiences, planningModifyExperienceAvailabilityResponse.availableExperiences) && Intrinsics.areEqual(this.closedExperiences, planningModifyExperienceAvailabilityResponse.closedExperiences) && Intrinsics.areEqual(this.orders, planningModifyExperienceAvailabilityResponse.orders);
    }

    @NotNull
    public final List<PlanningModificationExperience> getAvailableExperiences() {
        return this.availableExperiences;
    }

    @NotNull
    public final List<PlanningModificationExperience> getClosedExperiences() {
        return this.closedExperiences;
    }

    @NotNull
    public final PlanningModificationExperience getCurrentExperience() {
        return this.currentExperience;
    }

    @NotNull
    public final List<OrderGuestDetails> getOrders() {
        return this.orders;
    }

    @NotNull
    public final String getParkId() {
        return this.parkId;
    }

    @NotNull
    public final List<PlanningModificationExperience> getPreferredExperiences() {
        return this.preferredExperiences;
    }

    public int hashCode() {
        return (((((((((this.parkId.hashCode() * 31) + this.currentExperience.hashCode()) * 31) + this.preferredExperiences.hashCode()) * 31) + this.availableExperiences.hashCode()) * 31) + this.closedExperiences.hashCode()) * 31) + this.orders.hashCode();
    }

    @NotNull
    public String toString() {
        return "PlanningModifyExperienceAvailabilityResponse(parkId=" + this.parkId + ", currentExperience=" + this.currentExperience + ", preferredExperiences=" + this.preferredExperiences + ", availableExperiences=" + this.availableExperiences + ", closedExperiences=" + this.closedExperiences + ", orders=" + this.orders + ")";
    }
}
