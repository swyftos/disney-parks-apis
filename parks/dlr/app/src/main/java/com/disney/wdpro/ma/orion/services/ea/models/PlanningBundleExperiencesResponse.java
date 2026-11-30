package com.disney.wdpro.ma.orion.services.ea.models;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003\u0012\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\b0\u0003HÆ\u0003J\u0017\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0003JK\u0010\u0019\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00032\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u001f\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningBundleExperiencesResponse;", "", "eligibleRuleSortHierarchy", "", "", "maxSelections", "", "tiers", "Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningTierExperienceGroup;", "guestSelectionLimits", "", "Lcom/disney/wdpro/ma/orion/services/ea/models/GuestSelectionLimit;", "<init>", "(Ljava/util/List;ILjava/util/List;Ljava/util/Map;)V", "getEligibleRuleSortHierarchy", "()Ljava/util/List;", "getMaxSelections", "()I", "getTiers", "getGuestSelectionLimits", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningBundleExperiencesResponse {

    @NotNull
    private final List<String> eligibleRuleSortHierarchy;

    @Nullable
    private final Map<String, GuestSelectionLimit> guestSelectionLimits;
    private final int maxSelections;

    @NotNull
    private final List<PlanningTierExperienceGroup> tiers;

    public PlanningBundleExperiencesResponse(@NotNull List<String> list, int i, @NotNull List<PlanningTierExperienceGroup> list2, @Nullable Map<String, GuestSelectionLimit> map) {
        Intrinsics.checkNotNullParameter(list, "eligibleRuleSortHierarchy");
        Intrinsics.checkNotNullParameter(list2, "tiers");
        this.eligibleRuleSortHierarchy = list;
        this.maxSelections = i;
        this.tiers = list2;
        this.guestSelectionLimits = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlanningBundleExperiencesResponse copy$default(PlanningBundleExperiencesResponse planningBundleExperiencesResponse, List list, int i, List list2, Map map, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = planningBundleExperiencesResponse.eligibleRuleSortHierarchy;
        }
        if ((i2 & 2) != 0) {
            i = planningBundleExperiencesResponse.maxSelections;
        }
        if ((i2 & 4) != 0) {
            list2 = planningBundleExperiencesResponse.tiers;
        }
        if ((i2 & 8) != 0) {
            map = planningBundleExperiencesResponse.guestSelectionLimits;
        }
        return planningBundleExperiencesResponse.copy(list, i, list2, map);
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

    @Nullable
    public final Map<String, GuestSelectionLimit> component4() {
        return this.guestSelectionLimits;
    }

    @NotNull
    public final PlanningBundleExperiencesResponse copy(@NotNull List<String> eligibleRuleSortHierarchy, int maxSelections, @NotNull List<PlanningTierExperienceGroup> tiers, @Nullable Map<String, GuestSelectionLimit> guestSelectionLimits) {
        Intrinsics.checkNotNullParameter(eligibleRuleSortHierarchy, "eligibleRuleSortHierarchy");
        Intrinsics.checkNotNullParameter(tiers, "tiers");
        return new PlanningBundleExperiencesResponse(eligibleRuleSortHierarchy, maxSelections, tiers, guestSelectionLimits);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlanningBundleExperiencesResponse)) {
            return false;
        }
        PlanningBundleExperiencesResponse planningBundleExperiencesResponse = (PlanningBundleExperiencesResponse) other;
        return Intrinsics.areEqual(this.eligibleRuleSortHierarchy, planningBundleExperiencesResponse.eligibleRuleSortHierarchy) && this.maxSelections == planningBundleExperiencesResponse.maxSelections && Intrinsics.areEqual(this.tiers, planningBundleExperiencesResponse.tiers) && Intrinsics.areEqual(this.guestSelectionLimits, planningBundleExperiencesResponse.guestSelectionLimits);
    }

    @NotNull
    public final List<String> getEligibleRuleSortHierarchy() {
        return this.eligibleRuleSortHierarchy;
    }

    @Nullable
    public final Map<String, GuestSelectionLimit> getGuestSelectionLimits() {
        return this.guestSelectionLimits;
    }

    public final int getMaxSelections() {
        return this.maxSelections;
    }

    @NotNull
    public final List<PlanningTierExperienceGroup> getTiers() {
        return this.tiers;
    }

    public int hashCode() {
        int iHashCode = ((((this.eligibleRuleSortHierarchy.hashCode() * 31) + Integer.hashCode(this.maxSelections)) * 31) + this.tiers.hashCode()) * 31;
        Map<String, GuestSelectionLimit> map = this.guestSelectionLimits;
        return iHashCode + (map == null ? 0 : map.hashCode());
    }

    @NotNull
    public String toString() {
        return "PlanningBundleExperiencesResponse(eligibleRuleSortHierarchy=" + this.eligibleRuleSortHierarchy + ", maxSelections=" + this.maxSelections + ", tiers=" + this.tiers + ", guestSelectionLimits=" + this.guestSelectionLimits + ")";
    }
}
