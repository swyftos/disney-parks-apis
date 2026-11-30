package com.disney.wdpro.ma.orion.services.tipboard.models;

import java.time.LocalTime;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0012J<\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u00032\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/models/DineNextAvailableReservation;", "", "available", "", "nextAvailableTime", "Ljava/time/LocalTime;", "displayNextAvailableTime", "", "preexistingPlan", "<init>", "(ZLjava/time/LocalTime;Ljava/lang/String;Ljava/lang/Boolean;)V", "getAvailable", "()Z", "getNextAvailableTime", "()Ljava/time/LocalTime;", "getDisplayNextAvailableTime", "()Ljava/lang/String;", "getPreexistingPlan", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "copy", "(ZLjava/time/LocalTime;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/disney/wdpro/ma/orion/services/tipboard/models/DineNextAvailableReservation;", "equals", "other", "hashCode", "", "toString", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DineNextAvailableReservation {
    private final boolean available;

    @Nullable
    private final String displayNextAvailableTime;

    @Nullable
    private final LocalTime nextAvailableTime;

    @Nullable
    private final Boolean preexistingPlan;

    public DineNextAvailableReservation(boolean z, @Nullable LocalTime localTime, @Nullable String str, @Nullable Boolean bool) {
        this.available = z;
        this.nextAvailableTime = localTime;
        this.displayNextAvailableTime = str;
        this.preexistingPlan = bool;
    }

    public static /* synthetic */ DineNextAvailableReservation copy$default(DineNextAvailableReservation dineNextAvailableReservation, boolean z, LocalTime localTime, String str, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            z = dineNextAvailableReservation.available;
        }
        if ((i & 2) != 0) {
            localTime = dineNextAvailableReservation.nextAvailableTime;
        }
        if ((i & 4) != 0) {
            str = dineNextAvailableReservation.displayNextAvailableTime;
        }
        if ((i & 8) != 0) {
            bool = dineNextAvailableReservation.preexistingPlan;
        }
        return dineNextAvailableReservation.copy(z, localTime, str, bool);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getAvailable() {
        return this.available;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LocalTime getNextAvailableTime() {
        return this.nextAvailableTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDisplayNextAvailableTime() {
        return this.displayNextAvailableTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getPreexistingPlan() {
        return this.preexistingPlan;
    }

    @NotNull
    public final DineNextAvailableReservation copy(boolean available, @Nullable LocalTime nextAvailableTime, @Nullable String displayNextAvailableTime, @Nullable Boolean preexistingPlan) {
        return new DineNextAvailableReservation(available, nextAvailableTime, displayNextAvailableTime, preexistingPlan);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DineNextAvailableReservation)) {
            return false;
        }
        DineNextAvailableReservation dineNextAvailableReservation = (DineNextAvailableReservation) other;
        return this.available == dineNextAvailableReservation.available && Intrinsics.areEqual(this.nextAvailableTime, dineNextAvailableReservation.nextAvailableTime) && Intrinsics.areEqual(this.displayNextAvailableTime, dineNextAvailableReservation.displayNextAvailableTime) && Intrinsics.areEqual(this.preexistingPlan, dineNextAvailableReservation.preexistingPlan);
    }

    public final boolean getAvailable() {
        return this.available;
    }

    @Nullable
    public final String getDisplayNextAvailableTime() {
        return this.displayNextAvailableTime;
    }

    @Nullable
    public final LocalTime getNextAvailableTime() {
        return this.nextAvailableTime;
    }

    @Nullable
    public final Boolean getPreexistingPlan() {
        return this.preexistingPlan;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.available) * 31;
        LocalTime localTime = this.nextAvailableTime;
        int iHashCode2 = (iHashCode + (localTime == null ? 0 : localTime.hashCode())) * 31;
        String str = this.displayNextAvailableTime;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.preexistingPlan;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DineNextAvailableReservation(available=" + this.available + ", nextAvailableTime=" + this.nextAvailableTime + ", displayNextAvailableTime=" + this.displayNextAvailableTime + ", preexistingPlan=" + this.preexistingPlan + ")";
    }
}
