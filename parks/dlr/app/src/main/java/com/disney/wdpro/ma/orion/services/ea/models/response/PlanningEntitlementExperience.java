package com.disney.wdpro.ma.orion.services.ea.models.response;

import java.time.LocalDateTime;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0011\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0003JK\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006#"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningEntitlementExperience;", "", "experienceId", "", "startDateTime", "Ljava/time/LocalDateTime;", "endDateTime", "showTimeInfo", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningShowTimeInfo;", "guests", "", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningEntitlementGuest;", "<init>", "(Ljava/lang/String;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningShowTimeInfo;Ljava/util/List;)V", "getExperienceId", "()Ljava/lang/String;", "getStartDateTime", "()Ljava/time/LocalDateTime;", "getEndDateTime", "getShowTimeInfo", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningShowTimeInfo;", "getGuests", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningEntitlementExperience {

    @Nullable
    private final LocalDateTime endDateTime;

    @Nullable
    private final String experienceId;

    @Nullable
    private final List<PlanningEntitlementGuest> guests;

    @Nullable
    private final PlanningShowTimeInfo showTimeInfo;

    @Nullable
    private final LocalDateTime startDateTime;

    public PlanningEntitlementExperience(@Nullable String str, @Nullable LocalDateTime localDateTime, @Nullable LocalDateTime localDateTime2, @Nullable PlanningShowTimeInfo planningShowTimeInfo, @Nullable List<PlanningEntitlementGuest> list) {
        this.experienceId = str;
        this.startDateTime = localDateTime;
        this.endDateTime = localDateTime2;
        this.showTimeInfo = planningShowTimeInfo;
        this.guests = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlanningEntitlementExperience copy$default(PlanningEntitlementExperience planningEntitlementExperience, String str, LocalDateTime localDateTime, LocalDateTime localDateTime2, PlanningShowTimeInfo planningShowTimeInfo, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = planningEntitlementExperience.experienceId;
        }
        if ((i & 2) != 0) {
            localDateTime = planningEntitlementExperience.startDateTime;
        }
        if ((i & 4) != 0) {
            localDateTime2 = planningEntitlementExperience.endDateTime;
        }
        if ((i & 8) != 0) {
            planningShowTimeInfo = planningEntitlementExperience.showTimeInfo;
        }
        if ((i & 16) != 0) {
            list = planningEntitlementExperience.guests;
        }
        List list2 = list;
        LocalDateTime localDateTime3 = localDateTime2;
        return planningEntitlementExperience.copy(str, localDateTime, localDateTime3, planningShowTimeInfo, list2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getExperienceId() {
        return this.experienceId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LocalDateTime getStartDateTime() {
        return this.startDateTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final LocalDateTime getEndDateTime() {
        return this.endDateTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final PlanningShowTimeInfo getShowTimeInfo() {
        return this.showTimeInfo;
    }

    @Nullable
    public final List<PlanningEntitlementGuest> component5() {
        return this.guests;
    }

    @NotNull
    public final PlanningEntitlementExperience copy(@Nullable String experienceId, @Nullable LocalDateTime startDateTime, @Nullable LocalDateTime endDateTime, @Nullable PlanningShowTimeInfo showTimeInfo, @Nullable List<PlanningEntitlementGuest> guests) {
        return new PlanningEntitlementExperience(experienceId, startDateTime, endDateTime, showTimeInfo, guests);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlanningEntitlementExperience)) {
            return false;
        }
        PlanningEntitlementExperience planningEntitlementExperience = (PlanningEntitlementExperience) other;
        return Intrinsics.areEqual(this.experienceId, planningEntitlementExperience.experienceId) && Intrinsics.areEqual(this.startDateTime, planningEntitlementExperience.startDateTime) && Intrinsics.areEqual(this.endDateTime, planningEntitlementExperience.endDateTime) && Intrinsics.areEqual(this.showTimeInfo, planningEntitlementExperience.showTimeInfo) && Intrinsics.areEqual(this.guests, planningEntitlementExperience.guests);
    }

    @Nullable
    public final LocalDateTime getEndDateTime() {
        return this.endDateTime;
    }

    @Nullable
    public final String getExperienceId() {
        return this.experienceId;
    }

    @Nullable
    public final List<PlanningEntitlementGuest> getGuests() {
        return this.guests;
    }

    @Nullable
    public final PlanningShowTimeInfo getShowTimeInfo() {
        return this.showTimeInfo;
    }

    @Nullable
    public final LocalDateTime getStartDateTime() {
        return this.startDateTime;
    }

    public int hashCode() {
        String str = this.experienceId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        LocalDateTime localDateTime = this.startDateTime;
        int iHashCode2 = (iHashCode + (localDateTime == null ? 0 : localDateTime.hashCode())) * 31;
        LocalDateTime localDateTime2 = this.endDateTime;
        int iHashCode3 = (iHashCode2 + (localDateTime2 == null ? 0 : localDateTime2.hashCode())) * 31;
        PlanningShowTimeInfo planningShowTimeInfo = this.showTimeInfo;
        int iHashCode4 = (iHashCode3 + (planningShowTimeInfo == null ? 0 : planningShowTimeInfo.hashCode())) * 31;
        List<PlanningEntitlementGuest> list = this.guests;
        return iHashCode4 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PlanningEntitlementExperience(experienceId=" + this.experienceId + ", startDateTime=" + this.startDateTime + ", endDateTime=" + this.endDateTime + ", showTimeInfo=" + this.showTimeInfo + ", guests=" + this.guests + ")";
    }
}
