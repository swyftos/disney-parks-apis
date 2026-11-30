package com.disney.wdpro.ma.orion.services.ea.models.response;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0017\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J\u0011\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0003JP\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\u0005HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u001f\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006\""}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningTierExperienceGroup;", "", "tierCode", "", "generalTierLimit", "", "guestSelectionLimits", "", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/GuestSelectionLimit;", "experiences", "", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/Experience;", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/util/Map;Ljava/util/List;)V", "getTierCode", "()Ljava/lang/String;", "getGeneralTierLimit", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getGuestSelectionLimits", "()Ljava/util/Map;", "getExperiences", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/util/Map;Ljava/util/List;)Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningTierExperienceGroup;", "equals", "", "other", "hashCode", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningTierExperienceGroup {

    @Nullable
    private final List<Experience> experiences;

    @Nullable
    private final Integer generalTierLimit;

    @Nullable
    private final Map<String, GuestSelectionLimit> guestSelectionLimits;

    @Nullable
    private final String tierCode;

    public PlanningTierExperienceGroup(@Nullable String str, @Nullable Integer num, @Nullable Map<String, GuestSelectionLimit> map, @Nullable List<Experience> list) {
        this.tierCode = str;
        this.generalTierLimit = num;
        this.guestSelectionLimits = map;
        this.experiences = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlanningTierExperienceGroup copy$default(PlanningTierExperienceGroup planningTierExperienceGroup, String str, Integer num, Map map, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = planningTierExperienceGroup.tierCode;
        }
        if ((i & 2) != 0) {
            num = planningTierExperienceGroup.generalTierLimit;
        }
        if ((i & 4) != 0) {
            map = planningTierExperienceGroup.guestSelectionLimits;
        }
        if ((i & 8) != 0) {
            list = planningTierExperienceGroup.experiences;
        }
        return planningTierExperienceGroup.copy(str, num, map, list);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTierCode() {
        return this.tierCode;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getGeneralTierLimit() {
        return this.generalTierLimit;
    }

    @Nullable
    public final Map<String, GuestSelectionLimit> component3() {
        return this.guestSelectionLimits;
    }

    @Nullable
    public final List<Experience> component4() {
        return this.experiences;
    }

    @NotNull
    public final PlanningTierExperienceGroup copy(@Nullable String tierCode, @Nullable Integer generalTierLimit, @Nullable Map<String, GuestSelectionLimit> guestSelectionLimits, @Nullable List<Experience> experiences) {
        return new PlanningTierExperienceGroup(tierCode, generalTierLimit, guestSelectionLimits, experiences);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlanningTierExperienceGroup)) {
            return false;
        }
        PlanningTierExperienceGroup planningTierExperienceGroup = (PlanningTierExperienceGroup) other;
        return Intrinsics.areEqual(this.tierCode, planningTierExperienceGroup.tierCode) && Intrinsics.areEqual(this.generalTierLimit, planningTierExperienceGroup.generalTierLimit) && Intrinsics.areEqual(this.guestSelectionLimits, planningTierExperienceGroup.guestSelectionLimits) && Intrinsics.areEqual(this.experiences, planningTierExperienceGroup.experiences);
    }

    @Nullable
    public final List<Experience> getExperiences() {
        return this.experiences;
    }

    @Nullable
    public final Integer getGeneralTierLimit() {
        return this.generalTierLimit;
    }

    @Nullable
    public final Map<String, GuestSelectionLimit> getGuestSelectionLimits() {
        return this.guestSelectionLimits;
    }

    @Nullable
    public final String getTierCode() {
        return this.tierCode;
    }

    public int hashCode() {
        String str = this.tierCode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.generalTierLimit;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Map<String, GuestSelectionLimit> map = this.guestSelectionLimits;
        int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        List<Experience> list = this.experiences;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PlanningTierExperienceGroup(tierCode=" + this.tierCode + ", generalTierLimit=" + this.generalTierLimit + ", guestSelectionLimits=" + this.guestSelectionLimits + ", experiences=" + this.experiences + ")";
    }
}
