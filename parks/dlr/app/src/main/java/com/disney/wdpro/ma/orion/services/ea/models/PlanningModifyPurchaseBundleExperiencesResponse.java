package com.disney.wdpro.ma.orion.services.ea.models;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u0003HÆ\u0003J3\u0010\u0013\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningModifyPurchaseBundleExperiencesResponse;", "", "eligibleRuleSortHierarchy", "", "", "maxSelections", "", "tiers", "Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningTierExperienceGroup;", "<init>", "(Ljava/util/List;ILjava/util/List;)V", "getEligibleRuleSortHierarchy", "()Ljava/util/List;", "getMaxSelections", "()I", "getTiers", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningModifyPurchaseBundleExperiencesResponse {

    @NotNull
    private final List<String> eligibleRuleSortHierarchy;
    private final int maxSelections;

    @NotNull
    private final List<PlanningTierExperienceGroup> tiers;

    public PlanningModifyPurchaseBundleExperiencesResponse(@NotNull List<String> list, int i, @NotNull List<PlanningTierExperienceGroup> list2) {
        Intrinsics.checkNotNullParameter(list, "eligibleRuleSortHierarchy");
        Intrinsics.checkNotNullParameter(list2, "tiers");
        this.eligibleRuleSortHierarchy = list;
        this.maxSelections = i;
        this.tiers = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlanningModifyPurchaseBundleExperiencesResponse copy$default(PlanningModifyPurchaseBundleExperiencesResponse planningModifyPurchaseBundleExperiencesResponse, List list, int i, List list2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = planningModifyPurchaseBundleExperiencesResponse.eligibleRuleSortHierarchy;
        }
        if ((i2 & 2) != 0) {
            i = planningModifyPurchaseBundleExperiencesResponse.maxSelections;
        }
        if ((i2 & 4) != 0) {
            list2 = planningModifyPurchaseBundleExperiencesResponse.tiers;
        }
        return planningModifyPurchaseBundleExperiencesResponse.copy(list, i, list2);
    }

    @NotNull
    public final List<String> component1() {
        return this.eligibleRuleSortHierarchy;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getMaxSelections() {
        return this.maxSelections;
    }

    @NotNull
    public final List<PlanningTierExperienceGroup> component3() {
        return this.tiers;
    }

    @NotNull
    public final PlanningModifyPurchaseBundleExperiencesResponse copy(@NotNull List<String> eligibleRuleSortHierarchy, int maxSelections, @NotNull List<PlanningTierExperienceGroup> tiers) {
        Intrinsics.checkNotNullParameter(eligibleRuleSortHierarchy, "eligibleRuleSortHierarchy");
        Intrinsics.checkNotNullParameter(tiers, "tiers");
        return new PlanningModifyPurchaseBundleExperiencesResponse(eligibleRuleSortHierarchy, maxSelections, tiers);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlanningModifyPurchaseBundleExperiencesResponse)) {
            return false;
        }
        PlanningModifyPurchaseBundleExperiencesResponse planningModifyPurchaseBundleExperiencesResponse = (PlanningModifyPurchaseBundleExperiencesResponse) other;
        return Intrinsics.areEqual(this.eligibleRuleSortHierarchy, planningModifyPurchaseBundleExperiencesResponse.eligibleRuleSortHierarchy) && this.maxSelections == planningModifyPurchaseBundleExperiencesResponse.maxSelections && Intrinsics.areEqual(this.tiers, planningModifyPurchaseBundleExperiencesResponse.tiers);
    }

    @NotNull
    public final List<String> getEligibleRuleSortHierarchy() {
        return this.eligibleRuleSortHierarchy;
    }

    public final int getMaxSelections() {
        return this.maxSelections;
    }

    @NotNull
    public final List<PlanningTierExperienceGroup> getTiers() {
        return this.tiers;
    }

    public int hashCode() {
        return (((this.eligibleRuleSortHierarchy.hashCode() * 31) + Integer.hashCode(this.maxSelections)) * 31) + this.tiers.hashCode();
    }

    @NotNull
    public String toString() {
        return "PlanningModifyPurchaseBundleExperiencesResponse(eligibleRuleSortHierarchy=" + this.eligibleRuleSortHierarchy + ", maxSelections=" + this.maxSelections + ", tiers=" + this.tiers + ")";
    }
}
