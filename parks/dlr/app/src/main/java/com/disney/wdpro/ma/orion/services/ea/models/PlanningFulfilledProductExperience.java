package com.disney.wdpro.ma.orion.services.ea.models;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningFulfilledProductExperience;", "", "facilityId", "", "startDateTime", "endDateTime", "showTimeInfo", "Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningShowTimeInfo;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningShowTimeInfo;)V", "getFacilityId", "()Ljava/lang/String;", "getStartDateTime", "getEndDateTime", "getShowTimeInfo", "()Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningShowTimeInfo;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningFulfilledProductExperience {

    @NotNull
    private final String endDateTime;

    @NotNull
    private final String facilityId;

    @Nullable
    private final PlanningShowTimeInfo showTimeInfo;

    @NotNull
    private final String startDateTime;

    public PlanningFulfilledProductExperience(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable PlanningShowTimeInfo planningShowTimeInfo) {
        Intrinsics.checkNotNullParameter(str, "facilityId");
        Intrinsics.checkNotNullParameter(str2, "startDateTime");
        Intrinsics.checkNotNullParameter(str3, "endDateTime");
        this.facilityId = str;
        this.startDateTime = str2;
        this.endDateTime = str3;
        this.showTimeInfo = planningShowTimeInfo;
    }

    public static /* synthetic */ PlanningFulfilledProductExperience copy$default(PlanningFulfilledProductExperience planningFulfilledProductExperience, String str, String str2, String str3, PlanningShowTimeInfo planningShowTimeInfo, int i, Object obj) {
        if ((i & 1) != 0) {
            str = planningFulfilledProductExperience.facilityId;
        }
        if ((i & 2) != 0) {
            str2 = planningFulfilledProductExperience.startDateTime;
        }
        if ((i & 4) != 0) {
            str3 = planningFulfilledProductExperience.endDateTime;
        }
        if ((i & 8) != 0) {
            planningShowTimeInfo = planningFulfilledProductExperience.showTimeInfo;
        }
        return planningFulfilledProductExperience.copy(str, str2, str3, planningShowTimeInfo);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFacilityId() {
        return this.facilityId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStartDateTime() {
        return this.startDateTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getEndDateTime() {
        return this.endDateTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final PlanningShowTimeInfo getShowTimeInfo() {
        return this.showTimeInfo;
    }

    @NotNull
    public final PlanningFulfilledProductExperience copy(@NotNull String facilityId, @NotNull String startDateTime, @NotNull String endDateTime, @Nullable PlanningShowTimeInfo showTimeInfo) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(startDateTime, "startDateTime");
        Intrinsics.checkNotNullParameter(endDateTime, "endDateTime");
        return new PlanningFulfilledProductExperience(facilityId, startDateTime, endDateTime, showTimeInfo);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlanningFulfilledProductExperience)) {
            return false;
        }
        PlanningFulfilledProductExperience planningFulfilledProductExperience = (PlanningFulfilledProductExperience) other;
        return Intrinsics.areEqual(this.facilityId, planningFulfilledProductExperience.facilityId) && Intrinsics.areEqual(this.startDateTime, planningFulfilledProductExperience.startDateTime) && Intrinsics.areEqual(this.endDateTime, planningFulfilledProductExperience.endDateTime) && Intrinsics.areEqual(this.showTimeInfo, planningFulfilledProductExperience.showTimeInfo);
    }

    @NotNull
    public final String getEndDateTime() {
        return this.endDateTime;
    }

    @NotNull
    public final String getFacilityId() {
        return this.facilityId;
    }

    @Nullable
    public final PlanningShowTimeInfo getShowTimeInfo() {
        return this.showTimeInfo;
    }

    @NotNull
    public final String getStartDateTime() {
        return this.startDateTime;
    }

    public int hashCode() {
        int iHashCode = ((((this.facilityId.hashCode() * 31) + this.startDateTime.hashCode()) * 31) + this.endDateTime.hashCode()) * 31;
        PlanningShowTimeInfo planningShowTimeInfo = this.showTimeInfo;
        return iHashCode + (planningShowTimeInfo == null ? 0 : planningShowTimeInfo.hashCode());
    }

    @NotNull
    public String toString() {
        return "PlanningFulfilledProductExperience(facilityId=" + this.facilityId + ", startDateTime=" + this.startDateTime + ", endDateTime=" + this.endDateTime + ", showTimeInfo=" + this.showTimeInfo + ")";
    }
}
