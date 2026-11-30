package com.disney.wdpro.ma.orion.services.ea.models.response;

import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningExperienceGuestsRequest;", "", "date", "Ljava/time/LocalDate;", "parkId", "", "facilityId", "<init>", "(Ljava/time/LocalDate;Ljava/lang/String;Ljava/lang/String;)V", "getDate", "()Ljava/time/LocalDate;", "getParkId", "()Ljava/lang/String;", "getFacilityId", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningExperienceGuestsRequest {

    @Nullable
    private final LocalDate date;

    @Nullable
    private final String facilityId;

    @Nullable
    private final String parkId;

    public PlanningExperienceGuestsRequest(@Nullable LocalDate localDate, @Nullable String str, @Nullable String str2) {
        this.date = localDate;
        this.parkId = str;
        this.facilityId = str2;
    }

    public static /* synthetic */ PlanningExperienceGuestsRequest copy$default(PlanningExperienceGuestsRequest planningExperienceGuestsRequest, LocalDate localDate, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            localDate = planningExperienceGuestsRequest.date;
        }
        if ((i & 2) != 0) {
            str = planningExperienceGuestsRequest.parkId;
        }
        if ((i & 4) != 0) {
            str2 = planningExperienceGuestsRequest.facilityId;
        }
        return planningExperienceGuestsRequest.copy(localDate, str, str2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LocalDate getDate() {
        return this.date;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getParkId() {
        return this.parkId;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFacilityId() {
        return this.facilityId;
    }

    @NotNull
    public final PlanningExperienceGuestsRequest copy(@Nullable LocalDate date, @Nullable String parkId, @Nullable String facilityId) {
        return new PlanningExperienceGuestsRequest(date, parkId, facilityId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlanningExperienceGuestsRequest)) {
            return false;
        }
        PlanningExperienceGuestsRequest planningExperienceGuestsRequest = (PlanningExperienceGuestsRequest) other;
        return Intrinsics.areEqual(this.date, planningExperienceGuestsRequest.date) && Intrinsics.areEqual(this.parkId, planningExperienceGuestsRequest.parkId) && Intrinsics.areEqual(this.facilityId, planningExperienceGuestsRequest.facilityId);
    }

    @Nullable
    public final LocalDate getDate() {
        return this.date;
    }

    @Nullable
    public final String getFacilityId() {
        return this.facilityId;
    }

    @Nullable
    public final String getParkId() {
        return this.parkId;
    }

    public int hashCode() {
        LocalDate localDate = this.date;
        int iHashCode = (localDate == null ? 0 : localDate.hashCode()) * 31;
        String str = this.parkId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.facilityId;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PlanningExperienceGuestsRequest(date=" + this.date + ", parkId=" + this.parkId + ", facilityId=" + this.facilityId + ")";
    }
}
