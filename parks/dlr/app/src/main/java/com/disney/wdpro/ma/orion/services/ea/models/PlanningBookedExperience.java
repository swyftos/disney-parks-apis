package com.disney.wdpro.ma.orion.services.ea.models;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningBookedExperience;", "", "facilityId", "", "guestIds", "", "redemptionStartTime", "redemptionEndTime", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getFacilityId", "()Ljava/lang/String;", "getGuestIds", "()Ljava/util/List;", "getRedemptionStartTime", "getRedemptionEndTime", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningBookedExperience {

    @NotNull
    private final String facilityId;

    @NotNull
    private final List<String> guestIds;

    @Nullable
    private final String redemptionEndTime;

    @NotNull
    private final String redemptionStartTime;

    public PlanningBookedExperience(@NotNull String str, @NotNull List<String> list, @NotNull String str2, @Nullable String str3) {
        Intrinsics.checkNotNullParameter(str, "facilityId");
        Intrinsics.checkNotNullParameter(list, "guestIds");
        Intrinsics.checkNotNullParameter(str2, "redemptionStartTime");
        this.facilityId = str;
        this.guestIds = list;
        this.redemptionStartTime = str2;
        this.redemptionEndTime = str3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlanningBookedExperience copy$default(PlanningBookedExperience planningBookedExperience, String str, List list, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = planningBookedExperience.facilityId;
        }
        if ((i & 2) != 0) {
            list = planningBookedExperience.guestIds;
        }
        if ((i & 4) != 0) {
            str2 = planningBookedExperience.redemptionStartTime;
        }
        if ((i & 8) != 0) {
            str3 = planningBookedExperience.redemptionEndTime;
        }
        return planningBookedExperience.copy(str, list, str2, str3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFacilityId() {
        return this.facilityId;
    }

    @NotNull
    public final List<String> component2() {
        return this.guestIds;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRedemptionStartTime() {
        return this.redemptionStartTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRedemptionEndTime() {
        return this.redemptionEndTime;
    }

    @NotNull
    public final PlanningBookedExperience copy(@NotNull String facilityId, @NotNull List<String> guestIds, @NotNull String redemptionStartTime, @Nullable String redemptionEndTime) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(guestIds, "guestIds");
        Intrinsics.checkNotNullParameter(redemptionStartTime, "redemptionStartTime");
        return new PlanningBookedExperience(facilityId, guestIds, redemptionStartTime, redemptionEndTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlanningBookedExperience)) {
            return false;
        }
        PlanningBookedExperience planningBookedExperience = (PlanningBookedExperience) other;
        return Intrinsics.areEqual(this.facilityId, planningBookedExperience.facilityId) && Intrinsics.areEqual(this.guestIds, planningBookedExperience.guestIds) && Intrinsics.areEqual(this.redemptionStartTime, planningBookedExperience.redemptionStartTime) && Intrinsics.areEqual(this.redemptionEndTime, planningBookedExperience.redemptionEndTime);
    }

    @NotNull
    public final String getFacilityId() {
        return this.facilityId;
    }

    @NotNull
    public final List<String> getGuestIds() {
        return this.guestIds;
    }

    @Nullable
    public final String getRedemptionEndTime() {
        return this.redemptionEndTime;
    }

    @NotNull
    public final String getRedemptionStartTime() {
        return this.redemptionStartTime;
    }

    public int hashCode() {
        int iHashCode = ((((this.facilityId.hashCode() * 31) + this.guestIds.hashCode()) * 31) + this.redemptionStartTime.hashCode()) * 31;
        String str = this.redemptionEndTime;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "PlanningBookedExperience(facilityId=" + this.facilityId + ", guestIds=" + this.guestIds + ", redemptionStartTime=" + this.redemptionStartTime + ", redemptionEndTime=" + this.redemptionEndTime + ")";
    }
}
