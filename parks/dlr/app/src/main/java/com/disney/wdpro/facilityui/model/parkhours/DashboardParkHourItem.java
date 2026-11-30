package com.disney.wdpro.facilityui.model.parkhours;

import com.disney.wdpro.facility.model.Schedule;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.disney.wdpro.facilityui.model.parkhours.b, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0017\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u0019\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u001a\u0010\u000eR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u001b\u0010\u000eR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/facilityui/model/parkhours/b;", "", "", "facilityId", "parkName", "", "image", "openHours", "extraMagicHours", "Lcom/disney/wdpro/facility/model/Schedule$ScheduleType;", "extraMagicHoursType", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/facility/model/Schedule$ScheduleType;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "c", "f", "I", "d", "e", "a", "Lcom/disney/wdpro/facility/model/Schedule$ScheduleType;", "b", "()Lcom/disney/wdpro/facility/model/Schedule$ScheduleType;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DashboardParkHourItem {

    @Nullable
    private final String extraMagicHours;

    @Nullable
    private final Schedule.ScheduleType extraMagicHoursType;

    @NotNull
    private final String facilityId;
    private final int image;

    @NotNull
    private final String openHours;

    @NotNull
    private final String parkName;

    public DashboardParkHourItem(@NotNull String str, @NotNull String str2, int i, @NotNull String str3, @Nullable String str4, @Nullable Schedule.ScheduleType scheduleType) {
        Intrinsics.checkNotNullParameter(str, "facilityId");
        Intrinsics.checkNotNullParameter(str2, "parkName");
        Intrinsics.checkNotNullParameter(str3, "openHours");
        this.facilityId = str;
        this.parkName = str2;
        this.image = i;
        this.openHours = str3;
        this.extraMagicHours = str4;
        this.extraMagicHoursType = scheduleType;
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getExtraMagicHours() {
        return this.extraMagicHours;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final Schedule.ScheduleType getExtraMagicHoursType() {
        return this.extraMagicHoursType;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getFacilityId() {
        return this.facilityId;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getImage() {
        return this.image;
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getOpenHours() {
        return this.openHours;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DashboardParkHourItem)) {
            return false;
        }
        DashboardParkHourItem dashboardParkHourItem = (DashboardParkHourItem) other;
        return Intrinsics.areEqual(this.facilityId, dashboardParkHourItem.facilityId) && Intrinsics.areEqual(this.parkName, dashboardParkHourItem.parkName) && this.image == dashboardParkHourItem.image && Intrinsics.areEqual(this.openHours, dashboardParkHourItem.openHours) && Intrinsics.areEqual(this.extraMagicHours, dashboardParkHourItem.extraMagicHours) && this.extraMagicHoursType == dashboardParkHourItem.extraMagicHoursType;
    }

    @NotNull
    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getParkName() {
        return this.parkName;
    }

    public int hashCode() {
        int iHashCode = ((((((this.facilityId.hashCode() * 31) + this.parkName.hashCode()) * 31) + Integer.hashCode(this.image)) * 31) + this.openHours.hashCode()) * 31;
        String str = this.extraMagicHours;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Schedule.ScheduleType scheduleType = this.extraMagicHoursType;
        return iHashCode2 + (scheduleType != null ? scheduleType.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DashboardParkHourItem(facilityId=" + this.facilityId + ", parkName=" + this.parkName + ", image=" + this.image + ", openHours=" + this.openHours + ", extraMagicHours=" + this.extraMagicHours + ", extraMagicHoursType=" + this.extraMagicHoursType + ")";
    }
}
