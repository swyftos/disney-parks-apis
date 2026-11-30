package com.disney.wdpro.ma.orion.domain.repositories.tipboard.model;

import java.time.LocalTime;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\tHÆ\u0003JA\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u00032\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionDiningReservation;", "", "available", "", "preExistingPlan", "nextAvailableTime", "", "displayNextAvailableTime", "origNextAvailableTime", "Ljava/time/LocalTime;", "<init>", "(ZZLjava/lang/String;Ljava/lang/String;Ljava/time/LocalTime;)V", "getAvailable", "()Z", "getPreExistingPlan", "getNextAvailableTime", "()Ljava/lang/String;", "getDisplayNextAvailableTime", "getOrigNextAvailableTime", "()Ljava/time/LocalTime;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionDiningReservation {
    private final boolean available;

    @Nullable
    private final String displayNextAvailableTime;

    @Nullable
    private final String nextAvailableTime;

    @Nullable
    private final LocalTime origNextAvailableTime;
    private final boolean preExistingPlan;

    public OrionDiningReservation(boolean z, boolean z2, @Nullable String str, @Nullable String str2, @Nullable LocalTime localTime) {
        this.available = z;
        this.preExistingPlan = z2;
        this.nextAvailableTime = str;
        this.displayNextAvailableTime = str2;
        this.origNextAvailableTime = localTime;
    }

    public static /* synthetic */ OrionDiningReservation copy$default(OrionDiningReservation orionDiningReservation, boolean z, boolean z2, String str, String str2, LocalTime localTime, int i, Object obj) {
        if ((i & 1) != 0) {
            z = orionDiningReservation.available;
        }
        if ((i & 2) != 0) {
            z2 = orionDiningReservation.preExistingPlan;
        }
        if ((i & 4) != 0) {
            str = orionDiningReservation.nextAvailableTime;
        }
        if ((i & 8) != 0) {
            str2 = orionDiningReservation.displayNextAvailableTime;
        }
        if ((i & 16) != 0) {
            localTime = orionDiningReservation.origNextAvailableTime;
        }
        LocalTime localTime2 = localTime;
        String str3 = str;
        return orionDiningReservation.copy(z, z2, str3, str2, localTime2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getAvailable() {
        return this.available;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getPreExistingPlan() {
        return this.preExistingPlan;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getNextAvailableTime() {
        return this.nextAvailableTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDisplayNextAvailableTime() {
        return this.displayNextAvailableTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final LocalTime getOrigNextAvailableTime() {
        return this.origNextAvailableTime;
    }

    @NotNull
    public final OrionDiningReservation copy(boolean available, boolean preExistingPlan, @Nullable String nextAvailableTime, @Nullable String displayNextAvailableTime, @Nullable LocalTime origNextAvailableTime) {
        return new OrionDiningReservation(available, preExistingPlan, nextAvailableTime, displayNextAvailableTime, origNextAvailableTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionDiningReservation)) {
            return false;
        }
        OrionDiningReservation orionDiningReservation = (OrionDiningReservation) other;
        return this.available == orionDiningReservation.available && this.preExistingPlan == orionDiningReservation.preExistingPlan && Intrinsics.areEqual(this.nextAvailableTime, orionDiningReservation.nextAvailableTime) && Intrinsics.areEqual(this.displayNextAvailableTime, orionDiningReservation.displayNextAvailableTime) && Intrinsics.areEqual(this.origNextAvailableTime, orionDiningReservation.origNextAvailableTime);
    }

    public final boolean getAvailable() {
        return this.available;
    }

    @Nullable
    public final String getDisplayNextAvailableTime() {
        return this.displayNextAvailableTime;
    }

    @Nullable
    public final String getNextAvailableTime() {
        return this.nextAvailableTime;
    }

    @Nullable
    public final LocalTime getOrigNextAvailableTime() {
        return this.origNextAvailableTime;
    }

    public final boolean getPreExistingPlan() {
        return this.preExistingPlan;
    }

    public int hashCode() {
        int iHashCode = ((Boolean.hashCode(this.available) * 31) + Boolean.hashCode(this.preExistingPlan)) * 31;
        String str = this.nextAvailableTime;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.displayNextAvailableTime;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        LocalTime localTime = this.origNextAvailableTime;
        return iHashCode3 + (localTime != null ? localTime.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OrionDiningReservation(available=" + this.available + ", preExistingPlan=" + this.preExistingPlan + ", nextAvailableTime=" + this.nextAvailableTime + ", displayNextAvailableTime=" + this.displayNextAvailableTime + ", origNextAvailableTime=" + this.origNextAvailableTime + ")";
    }
}
