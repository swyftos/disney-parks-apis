package com.disney.wdpro.ma.orion.services.ea.models;

import java.time.LocalDate;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J7\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningModifyExperienceAvailabilityRequest;", "", "date", "Ljava/time/LocalDate;", "guestIds", "", "", "parkId", "experienceId", "<init>", "(Ljava/time/LocalDate;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getDate", "()Ljava/time/LocalDate;", "getGuestIds", "()Ljava/util/List;", "getParkId", "()Ljava/lang/String;", "getExperienceId", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningModifyExperienceAvailabilityRequest {

    @NotNull
    private final LocalDate date;

    @NotNull
    private final String experienceId;

    @NotNull
    private final List<String> guestIds;

    @NotNull
    private final String parkId;

    public PlanningModifyExperienceAvailabilityRequest(@NotNull LocalDate localDate, @NotNull List<String> list, @NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(localDate, "date");
        Intrinsics.checkNotNullParameter(list, "guestIds");
        Intrinsics.checkNotNullParameter(str, "parkId");
        Intrinsics.checkNotNullParameter(str2, "experienceId");
        this.date = localDate;
        this.guestIds = list;
        this.parkId = str;
        this.experienceId = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlanningModifyExperienceAvailabilityRequest copy$default(PlanningModifyExperienceAvailabilityRequest planningModifyExperienceAvailabilityRequest, LocalDate localDate, List list, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            localDate = planningModifyExperienceAvailabilityRequest.date;
        }
        if ((i & 2) != 0) {
            list = planningModifyExperienceAvailabilityRequest.guestIds;
        }
        if ((i & 4) != 0) {
            str = planningModifyExperienceAvailabilityRequest.parkId;
        }
        if ((i & 8) != 0) {
            str2 = planningModifyExperienceAvailabilityRequest.experienceId;
        }
        return planningModifyExperienceAvailabilityRequest.copy(localDate, list, str, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LocalDate getDate() {
        return this.date;
    }

    @NotNull
    public final List<String> component2() {
        return this.guestIds;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getParkId() {
        return this.parkId;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getExperienceId() {
        return this.experienceId;
    }

    @NotNull
    public final PlanningModifyExperienceAvailabilityRequest copy(@NotNull LocalDate date, @NotNull List<String> guestIds, @NotNull String parkId, @NotNull String experienceId) {
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(guestIds, "guestIds");
        Intrinsics.checkNotNullParameter(parkId, "parkId");
        Intrinsics.checkNotNullParameter(experienceId, "experienceId");
        return new PlanningModifyExperienceAvailabilityRequest(date, guestIds, parkId, experienceId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlanningModifyExperienceAvailabilityRequest)) {
            return false;
        }
        PlanningModifyExperienceAvailabilityRequest planningModifyExperienceAvailabilityRequest = (PlanningModifyExperienceAvailabilityRequest) other;
        return Intrinsics.areEqual(this.date, planningModifyExperienceAvailabilityRequest.date) && Intrinsics.areEqual(this.guestIds, planningModifyExperienceAvailabilityRequest.guestIds) && Intrinsics.areEqual(this.parkId, planningModifyExperienceAvailabilityRequest.parkId) && Intrinsics.areEqual(this.experienceId, planningModifyExperienceAvailabilityRequest.experienceId);
    }

    @NotNull
    public final LocalDate getDate() {
        return this.date;
    }

    @NotNull
    public final String getExperienceId() {
        return this.experienceId;
    }

    @NotNull
    public final List<String> getGuestIds() {
        return this.guestIds;
    }

    @NotNull
    public final String getParkId() {
        return this.parkId;
    }

    public int hashCode() {
        return (((((this.date.hashCode() * 31) + this.guestIds.hashCode()) * 31) + this.parkId.hashCode()) * 31) + this.experienceId.hashCode();
    }

    @NotNull
    public String toString() {
        return "PlanningModifyExperienceAvailabilityRequest(date=" + this.date + ", guestIds=" + this.guestIds + ", parkId=" + this.parkId + ", experienceId=" + this.experienceId + ")";
    }
}
