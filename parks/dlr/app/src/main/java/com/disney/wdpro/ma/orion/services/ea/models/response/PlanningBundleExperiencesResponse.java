package com.disney.wdpro.ma.orion.services.ea.models.response;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003\u0012\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0011\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0011\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003HÆ\u0003J\u0017\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0003JV\u0010\u001a\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00032\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010\u001bJ\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\u0006HÖ\u0001J\t\u0010 \u001a\u00020\u0004HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u001f\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006!"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningBundleExperiencesResponse;", "", "eligibleRuleSortHierarchy", "", "", "maxSelections", "", "tiers", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningTierExperienceGroup;", "guestSelectionLimits", "", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/GuestSelectionLimit;", "<init>", "(Ljava/util/List;Ljava/lang/Integer;Ljava/util/List;Ljava/util/Map;)V", "getEligibleRuleSortHierarchy", "()Ljava/util/List;", "getMaxSelections", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getTiers", "getGuestSelectionLimits", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "copy", "(Ljava/util/List;Ljava/lang/Integer;Ljava/util/List;Ljava/util/Map;)Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningBundleExperiencesResponse;", "equals", "", "other", "hashCode", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningBundleExperiencesResponse {

    @Nullable
    private final List<String> eligibleRuleSortHierarchy;

    @Nullable
    private final Map<String, GuestSelectionLimit> guestSelectionLimits;

    @Nullable
    private final Integer maxSelections;

    @Nullable
    private final List<PlanningTierExperienceGroup> tiers;

    public PlanningBundleExperiencesResponse(@Nullable List<String> list, @Nullable Integer num, @Nullable List<PlanningTierExperienceGroup> list2, @Nullable Map<String, GuestSelectionLimit> map) {
        this.eligibleRuleSortHierarchy = list;
        this.maxSelections = num;
        this.tiers = list2;
        this.guestSelectionLimits = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlanningBundleExperiencesResponse copy$default(PlanningBundleExperiencesResponse planningBundleExperiencesResponse, List list, Integer num, List list2, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            list = planningBundleExperiencesResponse.eligibleRuleSortHierarchy;
        }
        if ((i & 2) != 0) {
            num = planningBundleExperiencesResponse.maxSelections;
        }
        if ((i & 4) != 0) {
            list2 = planningBundleExperiencesResponse.tiers;
        }
        if ((i & 8) != 0) {
            map = planningBundleExperiencesResponse.guestSelectionLimits;
        }
        return planningBundleExperiencesResponse.copy(list, num, list2, map);
    }

    @Nullable
    public final List<String> component1() {
        return this.eligibleRuleSortHierarchy;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getMaxSelections() {
        return this.maxSelections;
    }

    @Nullable
    public final List<PlanningTierExperienceGroup> component3() {
        return this.tiers;
    }

    @Nullable
    public final Map<String, GuestSelectionLimit> component4() {
        return this.guestSelectionLimits;
    }

    @NotNull
    public final PlanningBundleExperiencesResponse copy(@Nullable List<String> eligibleRuleSortHierarchy, @Nullable Integer maxSelections, @Nullable List<PlanningTierExperienceGroup> tiers, @Nullable Map<String, GuestSelectionLimit> guestSelectionLimits) {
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
        return Intrinsics.areEqual(this.eligibleRuleSortHierarchy, planningBundleExperiencesResponse.eligibleRuleSortHierarchy) && Intrinsics.areEqual(this.maxSelections, planningBundleExperiencesResponse.maxSelections) && Intrinsics.areEqual(this.tiers, planningBundleExperiencesResponse.tiers) && Intrinsics.areEqual(this.guestSelectionLimits, planningBundleExperiencesResponse.guestSelectionLimits);
    }

    @Nullable
    public final List<String> getEligibleRuleSortHierarchy() {
        return this.eligibleRuleSortHierarchy;
    }

    @Nullable
    public final Map<String, GuestSelectionLimit> getGuestSelectionLimits() {
        return this.guestSelectionLimits;
    }

    @Nullable
    public final Integer getMaxSelections() {
        return this.maxSelections;
    }

    @Nullable
    public final List<PlanningTierExperienceGroup> getTiers() {
        return this.tiers;
    }

    public int hashCode() {
        List<String> list = this.eligibleRuleSortHierarchy;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Integer num = this.maxSelections;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        List<PlanningTierExperienceGroup> list2 = this.tiers;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Map<String, GuestSelectionLimit> map = this.guestSelectionLimits;
        return iHashCode3 + (map != null ? map.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PlanningBundleExperiencesResponse(eligibleRuleSortHierarchy=" + this.eligibleRuleSortHierarchy + ", maxSelections=" + this.maxSelections + ", tiers=" + this.tiers + ", guestSelectionLimits=" + this.guestSelectionLimits + ")";
    }
}
