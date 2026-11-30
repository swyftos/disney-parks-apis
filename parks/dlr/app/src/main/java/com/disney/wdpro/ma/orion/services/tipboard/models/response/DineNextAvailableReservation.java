package com.disney.wdpro.ma.orion.services.tipboard.models.response;

import java.time.LocalTime;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ>\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u00032\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0007HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u0012\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/DineNextAvailableReservation;", "", "available", "", "nextAvailableTime", "Ljava/time/LocalTime;", "displayNextAvailableTime", "", "preexistingPlan", "<init>", "(Ljava/lang/Boolean;Ljava/time/LocalTime;Ljava/lang/String;Ljava/lang/Boolean;)V", "getAvailable", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getNextAvailableTime", "()Ljava/time/LocalTime;", "getDisplayNextAvailableTime", "()Ljava/lang/String;", "getPreexistingPlan", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Boolean;Ljava/time/LocalTime;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/DineNextAvailableReservation;", "equals", "other", "hashCode", "", "toString", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DineNextAvailableReservation {

    @Nullable
    private final Boolean available;

    @Nullable
    private final String displayNextAvailableTime;

    @Nullable
    private final LocalTime nextAvailableTime;

    @Nullable
    private final Boolean preexistingPlan;

    public DineNextAvailableReservation(@Nullable Boolean bool, @Nullable LocalTime localTime, @Nullable String str, @Nullable Boolean bool2) {
        this.available = bool;
        this.nextAvailableTime = localTime;
        this.displayNextAvailableTime = str;
        this.preexistingPlan = bool2;
    }

    public static /* synthetic */ DineNextAvailableReservation copy$default(DineNextAvailableReservation dineNextAvailableReservation, Boolean bool, LocalTime localTime, String str, Boolean bool2, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = dineNextAvailableReservation.available;
        }
        if ((i & 2) != 0) {
            localTime = dineNextAvailableReservation.nextAvailableTime;
        }
        if ((i & 4) != 0) {
            str = dineNextAvailableReservation.displayNextAvailableTime;
        }
        if ((i & 8) != 0) {
            bool2 = dineNextAvailableReservation.preexistingPlan;
        }
        return dineNextAvailableReservation.copy(bool, localTime, str, bool2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getAvailable() {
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
    public final DineNextAvailableReservation copy(@Nullable Boolean available, @Nullable LocalTime nextAvailableTime, @Nullable String displayNextAvailableTime, @Nullable Boolean preexistingPlan) {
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
        return Intrinsics.areEqual(this.available, dineNextAvailableReservation.available) && Intrinsics.areEqual(this.nextAvailableTime, dineNextAvailableReservation.nextAvailableTime) && Intrinsics.areEqual(this.displayNextAvailableTime, dineNextAvailableReservation.displayNextAvailableTime) && Intrinsics.areEqual(this.preexistingPlan, dineNextAvailableReservation.preexistingPlan);
    }

    @Nullable
    public final Boolean getAvailable() {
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
        Boolean bool = this.available;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        LocalTime localTime = this.nextAvailableTime;
        int iHashCode2 = (iHashCode + (localTime == null ? 0 : localTime.hashCode())) * 31;
        String str = this.displayNextAvailableTime;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool2 = this.preexistingPlan;
        return iHashCode3 + (bool2 != null ? bool2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DineNextAvailableReservation(available=" + this.available + ", nextAvailableTime=" + this.nextAvailableTime + ", displayNextAvailableTime=" + this.displayNextAvailableTime + ", preexistingPlan=" + this.preexistingPlan + ")";
    }
}
