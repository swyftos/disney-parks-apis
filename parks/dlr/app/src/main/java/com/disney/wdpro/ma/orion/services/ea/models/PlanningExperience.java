package com.disney.wdpro.ma.orion.services.ea.models;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningExperience;", "", "available", "", "facilityId", "", "parkId", "<init>", "(ZLjava/lang/String;Ljava/lang/String;)V", "getAvailable", "()Z", "getFacilityId", "()Ljava/lang/String;", "getParkId", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningExperience {
    private final boolean available;

    @NotNull
    private final String facilityId;

    @NotNull
    private final String parkId;

    public PlanningExperience(boolean z, @NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "facilityId");
        Intrinsics.checkNotNullParameter(str2, "parkId");
        this.available = z;
        this.facilityId = str;
        this.parkId = str2;
    }

    public static /* synthetic */ PlanningExperience copy$default(PlanningExperience planningExperience, boolean z, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = planningExperience.available;
        }
        if ((i & 2) != 0) {
            str = planningExperience.facilityId;
        }
        if ((i & 4) != 0) {
            str2 = planningExperience.parkId;
        }
        return planningExperience.copy(z, str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getAvailable() {
        return this.available;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFacilityId() {
        return this.facilityId;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getParkId() {
        return this.parkId;
    }

    @NotNull
    public final PlanningExperience copy(boolean available, @NotNull String facilityId, @NotNull String parkId) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(parkId, "parkId");
        return new PlanningExperience(available, facilityId, parkId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlanningExperience)) {
            return false;
        }
        PlanningExperience planningExperience = (PlanningExperience) other;
        return this.available == planningExperience.available && Intrinsics.areEqual(this.facilityId, planningExperience.facilityId) && Intrinsics.areEqual(this.parkId, planningExperience.parkId);
    }

    public final boolean getAvailable() {
        return this.available;
    }

    @NotNull
    public final String getFacilityId() {
        return this.facilityId;
    }

    @NotNull
    public final String getParkId() {
        return this.parkId;
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.available) * 31) + this.facilityId.hashCode()) * 31) + this.parkId.hashCode();
    }

    @NotNull
    public String toString() {
        return "PlanningExperience(available=" + this.available + ", facilityId=" + this.facilityId + ", parkId=" + this.parkId + ")";
    }
}
