package com.disney.wdpro.facility.model;

import android.annotation.SuppressLint;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010 \u001a\u00020!H\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\"\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\""}, d2 = {"Lcom/disney/wdpro/facility/model/FacilityInfo;", "", "<init>", "()V", com.disney.wdpro.facilityui.fragments.detail.n.FACILITY_PARAM, "Lcom/disney/wdpro/facility/model/Facility;", "getFacility", "()Lcom/disney/wdpro/facility/model/Facility;", "setFacility", "(Lcom/disney/wdpro/facility/model/Facility;)V", "schedules", "", "Lcom/disney/wdpro/facility/model/Schedule;", "getSchedules", "()Ljava/util/List;", "setSchedules", "(Ljava/util/List;)V", "waitTimeInfo", "Lcom/disney/wdpro/facility/model/WaitTimeInfo;", "getWaitTimeInfo", "()Lcom/disney/wdpro/facility/model/WaitTimeInfo;", "setWaitTimeInfo", "(Lcom/disney/wdpro/facility/model/WaitTimeInfo;)V", "operatingStatus", "Lcom/disney/wdpro/facility/model/OperatingStatus;", "getOperatingStatus", "()Lcom/disney/wdpro/facility/model/OperatingStatus;", "setOperatingStatus", "(Lcom/disney/wdpro/facility/model/OperatingStatus;)V", "equals", "", "other", "hashCode", "", "facility-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SuppressLint({"VisibleForTests"})
public final class FacilityInfo {

    @Nullable
    private Facility facility;

    @Nullable
    private OperatingStatus operatingStatus;

    @Nullable
    private List<Schedule> schedules;

    @Nullable
    private WaitTimeInfo waitTimeInfo;

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FacilityInfo)) {
            return false;
        }
        Facility facility = this.facility;
        String id = facility != null ? facility.getId() : null;
        Facility facility2 = ((FacilityInfo) other).facility;
        return Intrinsics.areEqual(id, facility2 != null ? facility2.getId() : null);
    }

    @Nullable
    public final Facility getFacility() {
        return this.facility;
    }

    @Nullable
    public final OperatingStatus getOperatingStatus() {
        return this.operatingStatus;
    }

    @Nullable
    public final List<Schedule> getSchedules() {
        return this.schedules;
    }

    @Nullable
    public final WaitTimeInfo getWaitTimeInfo() {
        return this.waitTimeInfo;
    }

    public int hashCode() {
        String id;
        Facility facility = this.facility;
        if (facility == null || (id = facility.getId()) == null) {
            return 0;
        }
        return id.hashCode();
    }

    public final void setFacility(@Nullable Facility facility) {
        this.facility = facility;
    }

    public final void setOperatingStatus(@Nullable OperatingStatus operatingStatus) {
        this.operatingStatus = operatingStatus;
    }

    public final void setSchedules(@Nullable List<Schedule> list) {
        this.schedules = list;
    }

    public final void setWaitTimeInfo(@Nullable WaitTimeInfo waitTimeInfo) {
        this.waitTimeInfo = waitTimeInfo;
    }
}
