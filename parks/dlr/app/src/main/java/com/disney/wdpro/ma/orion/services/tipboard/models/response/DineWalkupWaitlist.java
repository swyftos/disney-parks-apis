package com.disney.wdpro.ma.orion.services.tipboard.models.response;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ2\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\u000f\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/DineWalkupWaitlist;", "", "available", "", "waitTime", "", "preexistingPlan", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;)V", "getAvailable", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getWaitTime", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getPreexistingPlan", "component1", "component2", "component3", "copy", "(Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;)Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/DineWalkupWaitlist;", "equals", "other", "hashCode", "toString", "", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DineWalkupWaitlist {

    @Nullable
    private final Boolean available;

    @Nullable
    private final Boolean preexistingPlan;

    @Nullable
    private final Integer waitTime;

    public DineWalkupWaitlist(@Nullable Boolean bool, @Nullable Integer num, @Nullable Boolean bool2) {
        this.available = bool;
        this.waitTime = num;
        this.preexistingPlan = bool2;
    }

    public static /* synthetic */ DineWalkupWaitlist copy$default(DineWalkupWaitlist dineWalkupWaitlist, Boolean bool, Integer num, Boolean bool2, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = dineWalkupWaitlist.available;
        }
        if ((i & 2) != 0) {
            num = dineWalkupWaitlist.waitTime;
        }
        if ((i & 4) != 0) {
            bool2 = dineWalkupWaitlist.preexistingPlan;
        }
        return dineWalkupWaitlist.copy(bool, num, bool2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getAvailable() {
        return this.available;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getWaitTime() {
        return this.waitTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getPreexistingPlan() {
        return this.preexistingPlan;
    }

    @NotNull
    public final DineWalkupWaitlist copy(@Nullable Boolean available, @Nullable Integer waitTime, @Nullable Boolean preexistingPlan) {
        return new DineWalkupWaitlist(available, waitTime, preexistingPlan);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DineWalkupWaitlist)) {
            return false;
        }
        DineWalkupWaitlist dineWalkupWaitlist = (DineWalkupWaitlist) other;
        return Intrinsics.areEqual(this.available, dineWalkupWaitlist.available) && Intrinsics.areEqual(this.waitTime, dineWalkupWaitlist.waitTime) && Intrinsics.areEqual(this.preexistingPlan, dineWalkupWaitlist.preexistingPlan);
    }

    @Nullable
    public final Boolean getAvailable() {
        return this.available;
    }

    @Nullable
    public final Boolean getPreexistingPlan() {
        return this.preexistingPlan;
    }

    @Nullable
    public final Integer getWaitTime() {
        return this.waitTime;
    }

    public int hashCode() {
        Boolean bool = this.available;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Integer num = this.waitTime;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool2 = this.preexistingPlan;
        return iHashCode2 + (bool2 != null ? bool2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DineWalkupWaitlist(available=" + this.available + ", waitTime=" + this.waitTime + ", preexistingPlan=" + this.preexistingPlan + ")";
    }
}
