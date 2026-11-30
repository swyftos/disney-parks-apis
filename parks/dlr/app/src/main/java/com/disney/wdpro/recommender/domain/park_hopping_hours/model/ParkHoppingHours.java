package com.disney.wdpro.recommender.domain.park_hopping_hours.model;

import com.disney.wdpro.facility.model.Schedule;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/recommender/domain/park_hopping_hours/model/ParkHoppingHours;", "", "facilityId", "", "hours", "Lcom/disney/wdpro/facility/model/Schedule;", "minimumPlanningWindow", "", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/facility/model/Schedule;I)V", "getFacilityId", "()Ljava/lang/String;", "getHours", "()Lcom/disney/wdpro/facility/model/Schedule;", "getMinimumPlanningWindow", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ParkHoppingHours {
    public static final int $stable = 8;

    @NotNull
    private final String facilityId;

    @NotNull
    private final Schedule hours;
    private final int minimumPlanningWindow;

    public ParkHoppingHours(@NotNull String str, @NotNull Schedule schedule, int i) {
        Intrinsics.checkNotNullParameter(str, "facilityId");
        Intrinsics.checkNotNullParameter(schedule, "hours");
        this.facilityId = str;
        this.hours = schedule;
        this.minimumPlanningWindow = i;
    }

    public static /* synthetic */ ParkHoppingHours copy$default(ParkHoppingHours parkHoppingHours, String str, Schedule schedule, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = parkHoppingHours.facilityId;
        }
        if ((i2 & 2) != 0) {
            schedule = parkHoppingHours.hours;
        }
        if ((i2 & 4) != 0) {
            i = parkHoppingHours.minimumPlanningWindow;
        }
        return parkHoppingHours.copy(str, schedule, i);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFacilityId() {
        return this.facilityId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Schedule getHours() {
        return this.hours;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getMinimumPlanningWindow() {
        return this.minimumPlanningWindow;
    }

    @NotNull
    public final ParkHoppingHours copy(@NotNull String facilityId, @NotNull Schedule hours, int minimumPlanningWindow) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(hours, "hours");
        return new ParkHoppingHours(facilityId, hours, minimumPlanningWindow);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ParkHoppingHours)) {
            return false;
        }
        ParkHoppingHours parkHoppingHours = (ParkHoppingHours) other;
        return Intrinsics.areEqual(this.facilityId, parkHoppingHours.facilityId) && Intrinsics.areEqual(this.hours, parkHoppingHours.hours) && this.minimumPlanningWindow == parkHoppingHours.minimumPlanningWindow;
    }

    @NotNull
    public final String getFacilityId() {
        return this.facilityId;
    }

    @NotNull
    public final Schedule getHours() {
        return this.hours;
    }

    public final int getMinimumPlanningWindow() {
        return this.minimumPlanningWindow;
    }

    public int hashCode() {
        return (((this.facilityId.hashCode() * 31) + this.hours.hashCode()) * 31) + Integer.hashCode(this.minimumPlanningWindow);
    }

    @NotNull
    public String toString() {
        return "ParkHoppingHours(facilityId=" + this.facilityId + ", hours=" + this.hours + ", minimumPlanningWindow=" + this.minimumPlanningWindow + ")";
    }
}
