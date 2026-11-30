package com.disney.wdpro.ma.orion.services.ea.models;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\u0015\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003JC\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006 "}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningTierExperienceGroup;", "", "tierCode", "", "generalTierLimit", "", "guestSelectionLimits", "", "Lcom/disney/wdpro/ma/orion/services/ea/models/GuestSelectionLimit;", "experiences", "", "Lcom/disney/wdpro/ma/orion/services/ea/models/Experience;", "<init>", "(Ljava/lang/String;ILjava/util/Map;Ljava/util/List;)V", "getTierCode", "()Ljava/lang/String;", "getGeneralTierLimit", "()I", "getGuestSelectionLimits", "()Ljava/util/Map;", "getExperiences", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningTierExperienceGroup {

    @NotNull
    private final List<Experience> experiences;
    private final int generalTierLimit;

    @NotNull
    private final Map<String, GuestSelectionLimit> guestSelectionLimits;

    @NotNull
    private final String tierCode;

    public PlanningTierExperienceGroup(@NotNull String str, int i, @NotNull Map<String, GuestSelectionLimit> map, @NotNull List<Experience> list) {
        Intrinsics.checkNotNullParameter(str, "tierCode");
        Intrinsics.checkNotNullParameter(map, "guestSelectionLimits");
        Intrinsics.checkNotNullParameter(list, "experiences");
        this.tierCode = str;
        this.generalTierLimit = i;
        this.guestSelectionLimits = map;
        this.experiences = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlanningTierExperienceGroup copy$default(PlanningTierExperienceGroup planningTierExperienceGroup, String str, int i, Map map, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = planningTierExperienceGroup.tierCode;
        }
        if ((i2 & 2) != 0) {
            i = planningTierExperienceGroup.generalTierLimit;
        }
        if ((i2 & 4) != 0) {
            map = planningTierExperienceGroup.guestSelectionLimits;
        }
        if ((i2 & 8) != 0) {
            list = planningTierExperienceGroup.experiences;
        }
        return planningTierExperienceGroup.copy(str, i, map, list);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTierCode() {
        return this.tierCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getGeneralTierLimit() {
        return this.generalTierLimit;
    }

    @NotNull
    public final Map<String, GuestSelectionLimit> component3() {
        return this.guestSelectionLimits;
    }

    @NotNull
    public final List<Experience> component4() {
        return this.experiences;
    }

    @NotNull
    public final PlanningTierExperienceGroup copy(@NotNull String tierCode, int generalTierLimit, @NotNull Map<String, GuestSelectionLimit> guestSelectionLimits, @NotNull List<Experience> experiences) {
        Intrinsics.checkNotNullParameter(tierCode, "tierCode");
        Intrinsics.checkNotNullParameter(guestSelectionLimits, "guestSelectionLimits");
        Intrinsics.checkNotNullParameter(experiences, "experiences");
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
        return Intrinsics.areEqual(this.tierCode, planningTierExperienceGroup.tierCode) && this.generalTierLimit == planningTierExperienceGroup.generalTierLimit && Intrinsics.areEqual(this.guestSelectionLimits, planningTierExperienceGroup.guestSelectionLimits) && Intrinsics.areEqual(this.experiences, planningTierExperienceGroup.experiences);
    }

    @NotNull
    public final List<Experience> getExperiences() {
        return this.experiences;
    }

    public final int getGeneralTierLimit() {
        return this.generalTierLimit;
    }

    @NotNull
    public final Map<String, GuestSelectionLimit> getGuestSelectionLimits() {
        return this.guestSelectionLimits;
    }

    @NotNull
    public final String getTierCode() {
        return this.tierCode;
    }

    public int hashCode() {
        return (((((this.tierCode.hashCode() * 31) + Integer.hashCode(this.generalTierLimit)) * 31) + this.guestSelectionLimits.hashCode()) * 31) + this.experiences.hashCode();
    }

    @NotNull
    public String toString() {
        return "PlanningTierExperienceGroup(tierCode=" + this.tierCode + ", generalTierLimit=" + this.generalTierLimit + ", guestSelectionLimits=" + this.guestSelectionLimits + ", experiences=" + this.experiences + ")";
    }
}
