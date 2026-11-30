package com.disney.wdpro.ma.orion.services.tipboard.models;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0012J<\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u00032\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/models/DineMobileOrder;", "", "available", "", "windowId", "", "nextAvailableTime", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/NextAvailableTime;", "preexistingPlan", "<init>", "(ZLjava/lang/String;Lcom/disney/wdpro/ma/orion/services/tipboard/models/NextAvailableTime;Ljava/lang/Boolean;)V", "getAvailable", "()Z", "getWindowId", "()Ljava/lang/String;", "getNextAvailableTime", "()Lcom/disney/wdpro/ma/orion/services/tipboard/models/NextAvailableTime;", "getPreexistingPlan", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "copy", "(ZLjava/lang/String;Lcom/disney/wdpro/ma/orion/services/tipboard/models/NextAvailableTime;Ljava/lang/Boolean;)Lcom/disney/wdpro/ma/orion/services/tipboard/models/DineMobileOrder;", "equals", "other", "hashCode", "", "toString", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DineMobileOrder {
    private final boolean available;

    @Nullable
    private final NextAvailableTime nextAvailableTime;

    @Nullable
    private final Boolean preexistingPlan;

    @Nullable
    private final String windowId;

    public DineMobileOrder(boolean z, @Nullable String str, @Nullable NextAvailableTime nextAvailableTime, @Nullable Boolean bool) {
        this.available = z;
        this.windowId = str;
        this.nextAvailableTime = nextAvailableTime;
        this.preexistingPlan = bool;
    }

    public static /* synthetic */ DineMobileOrder copy$default(DineMobileOrder dineMobileOrder, boolean z, String str, NextAvailableTime nextAvailableTime, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            z = dineMobileOrder.available;
        }
        if ((i & 2) != 0) {
            str = dineMobileOrder.windowId;
        }
        if ((i & 4) != 0) {
            nextAvailableTime = dineMobileOrder.nextAvailableTime;
        }
        if ((i & 8) != 0) {
            bool = dineMobileOrder.preexistingPlan;
        }
        return dineMobileOrder.copy(z, str, nextAvailableTime, bool);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getAvailable() {
        return this.available;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getWindowId() {
        return this.windowId;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final NextAvailableTime getNextAvailableTime() {
        return this.nextAvailableTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getPreexistingPlan() {
        return this.preexistingPlan;
    }

    @NotNull
    public final DineMobileOrder copy(boolean available, @Nullable String windowId, @Nullable NextAvailableTime nextAvailableTime, @Nullable Boolean preexistingPlan) {
        return new DineMobileOrder(available, windowId, nextAvailableTime, preexistingPlan);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DineMobileOrder)) {
            return false;
        }
        DineMobileOrder dineMobileOrder = (DineMobileOrder) other;
        return this.available == dineMobileOrder.available && Intrinsics.areEqual(this.windowId, dineMobileOrder.windowId) && Intrinsics.areEqual(this.nextAvailableTime, dineMobileOrder.nextAvailableTime) && Intrinsics.areEqual(this.preexistingPlan, dineMobileOrder.preexistingPlan);
    }

    public final boolean getAvailable() {
        return this.available;
    }

    @Nullable
    public final NextAvailableTime getNextAvailableTime() {
        return this.nextAvailableTime;
    }

    @Nullable
    public final Boolean getPreexistingPlan() {
        return this.preexistingPlan;
    }

    @Nullable
    public final String getWindowId() {
        return this.windowId;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.available) * 31;
        String str = this.windowId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        NextAvailableTime nextAvailableTime = this.nextAvailableTime;
        int iHashCode3 = (iHashCode2 + (nextAvailableTime == null ? 0 : nextAvailableTime.hashCode())) * 31;
        Boolean bool = this.preexistingPlan;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DineMobileOrder(available=" + this.available + ", windowId=" + this.windowId + ", nextAvailableTime=" + this.nextAvailableTime + ", preexistingPlan=" + this.preexistingPlan + ")";
    }
}
