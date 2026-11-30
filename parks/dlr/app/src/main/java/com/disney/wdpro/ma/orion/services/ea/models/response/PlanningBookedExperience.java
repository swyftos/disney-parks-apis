package com.disney.wdpro.ma.orion.services.ea.models.response;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J?\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningBookedExperience;", "", "facilityId", "", "guestIds", "", "redemptionStartTime", "redemptionEndTime", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getFacilityId", "()Ljava/lang/String;", "getGuestIds", "()Ljava/util/List;", "getRedemptionStartTime", "getRedemptionEndTime", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningBookedExperience {

    @Nullable
    private final String facilityId;

    @Nullable
    private final List<String> guestIds;

    @Nullable
    private final String redemptionEndTime;

    @Nullable
    private final String redemptionStartTime;

    public PlanningBookedExperience(@Nullable String str, @Nullable List<String> list, @Nullable String str2, @Nullable String str3) {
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

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFacilityId() {
        return this.facilityId;
    }

    @Nullable
    public final List<String> component2() {
        return this.guestIds;
    }

    @Nullable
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
    public final PlanningBookedExperience copy(@Nullable String facilityId, @Nullable List<String> guestIds, @Nullable String redemptionStartTime, @Nullable String redemptionEndTime) {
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

    @Nullable
    public final String getFacilityId() {
        return this.facilityId;
    }

    @Nullable
    public final List<String> getGuestIds() {
        return this.guestIds;
    }

    @Nullable
    public final String getRedemptionEndTime() {
        return this.redemptionEndTime;
    }

    @Nullable
    public final String getRedemptionStartTime() {
        return this.redemptionStartTime;
    }

    public int hashCode() {
        String str = this.facilityId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.guestIds;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.redemptionStartTime;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.redemptionEndTime;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PlanningBookedExperience(facilityId=" + this.facilityId + ", guestIds=" + this.guestIds + ", redemptionStartTime=" + this.redemptionStartTime + ", redemptionEndTime=" + this.redemptionEndTime + ")";
    }
}
