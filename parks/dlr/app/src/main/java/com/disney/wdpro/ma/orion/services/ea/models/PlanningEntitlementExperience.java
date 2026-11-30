package com.disney.wdpro.ma.orion.services.ea.models;

import java.time.LocalDateTime;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003JC\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006#"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningEntitlementExperience;", "", "experienceId", "", "startDateTime", "Ljava/time/LocalDateTime;", "endDateTime", "showTimeInfo", "Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningShowTimeInfo;", "guests", "", "Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningEntitlementGuest;", "<init>", "(Ljava/lang/String;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningShowTimeInfo;Ljava/util/List;)V", "getExperienceId", "()Ljava/lang/String;", "getStartDateTime", "()Ljava/time/LocalDateTime;", "getEndDateTime", "getShowTimeInfo", "()Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningShowTimeInfo;", "getGuests", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningEntitlementExperience {

    @NotNull
    private final LocalDateTime endDateTime;

    @NotNull
    private final String experienceId;

    @NotNull
    private final List<PlanningEntitlementGuest> guests;

    @Nullable
    private final PlanningShowTimeInfo showTimeInfo;

    @NotNull
    private final LocalDateTime startDateTime;

    public PlanningEntitlementExperience(@NotNull String str, @NotNull LocalDateTime localDateTime, @NotNull LocalDateTime localDateTime2, @Nullable PlanningShowTimeInfo planningShowTimeInfo, @NotNull List<PlanningEntitlementGuest> list) {
        Intrinsics.checkNotNullParameter(str, "experienceId");
        Intrinsics.checkNotNullParameter(localDateTime, "startDateTime");
        Intrinsics.checkNotNullParameter(localDateTime2, "endDateTime");
        Intrinsics.checkNotNullParameter(list, "guests");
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

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getExperienceId() {
        return this.experienceId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LocalDateTime getStartDateTime() {
        return this.startDateTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final LocalDateTime getEndDateTime() {
        return this.endDateTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final PlanningShowTimeInfo getShowTimeInfo() {
        return this.showTimeInfo;
    }

    @NotNull
    public final List<PlanningEntitlementGuest> component5() {
        return this.guests;
    }

    @NotNull
    public final PlanningEntitlementExperience copy(@NotNull String experienceId, @NotNull LocalDateTime startDateTime, @NotNull LocalDateTime endDateTime, @Nullable PlanningShowTimeInfo showTimeInfo, @NotNull List<PlanningEntitlementGuest> guests) {
        Intrinsics.checkNotNullParameter(experienceId, "experienceId");
        Intrinsics.checkNotNullParameter(startDateTime, "startDateTime");
        Intrinsics.checkNotNullParameter(endDateTime, "endDateTime");
        Intrinsics.checkNotNullParameter(guests, "guests");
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

    @NotNull
    public final LocalDateTime getEndDateTime() {
        return this.endDateTime;
    }

    @NotNull
    public final String getExperienceId() {
        return this.experienceId;
    }

    @NotNull
    public final List<PlanningEntitlementGuest> getGuests() {
        return this.guests;
    }

    @Nullable
    public final PlanningShowTimeInfo getShowTimeInfo() {
        return this.showTimeInfo;
    }

    @NotNull
    public final LocalDateTime getStartDateTime() {
        return this.startDateTime;
    }

    public int hashCode() {
        int iHashCode = ((((this.experienceId.hashCode() * 31) + this.startDateTime.hashCode()) * 31) + this.endDateTime.hashCode()) * 31;
        PlanningShowTimeInfo planningShowTimeInfo = this.showTimeInfo;
        return ((iHashCode + (planningShowTimeInfo == null ? 0 : planningShowTimeInfo.hashCode())) * 31) + this.guests.hashCode();
    }

    @NotNull
    public String toString() {
        return "PlanningEntitlementExperience(experienceId=" + this.experienceId + ", startDateTime=" + this.startDateTime + ", endDateTime=" + this.endDateTime + ", showTimeInfo=" + this.showTimeInfo + ", guests=" + this.guests + ")";
    }
}
