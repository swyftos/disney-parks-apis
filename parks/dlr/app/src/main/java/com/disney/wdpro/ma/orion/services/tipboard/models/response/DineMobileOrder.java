package com.disney.wdpro.ma.orion.services.tipboard.models.response;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ>\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u00032\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u0012\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/DineMobileOrder;", "", "available", "", "windowId", "", "nextAvailableTime", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/NextAvailableTime;", "preexistingPlan", "<init>", "(Ljava/lang/Boolean;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/NextAvailableTime;Ljava/lang/Boolean;)V", "getAvailable", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getWindowId", "()Ljava/lang/String;", "getNextAvailableTime", "()Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/NextAvailableTime;", "getPreexistingPlan", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Boolean;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/NextAvailableTime;Ljava/lang/Boolean;)Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/DineMobileOrder;", "equals", "other", "hashCode", "", "toString", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DineMobileOrder {

    @Nullable
    private final Boolean available;

    @Nullable
    private final NextAvailableTime nextAvailableTime;

    @Nullable
    private final Boolean preexistingPlan;

    @Nullable
    private final String windowId;

    public DineMobileOrder(@Nullable Boolean bool, @Nullable String str, @Nullable NextAvailableTime nextAvailableTime, @Nullable Boolean bool2) {
        this.available = bool;
        this.windowId = str;
        this.nextAvailableTime = nextAvailableTime;
        this.preexistingPlan = bool2;
    }

    public static /* synthetic */ DineMobileOrder copy$default(DineMobileOrder dineMobileOrder, Boolean bool, String str, NextAvailableTime nextAvailableTime, Boolean bool2, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = dineMobileOrder.available;
        }
        if ((i & 2) != 0) {
            str = dineMobileOrder.windowId;
        }
        if ((i & 4) != 0) {
            nextAvailableTime = dineMobileOrder.nextAvailableTime;
        }
        if ((i & 8) != 0) {
            bool2 = dineMobileOrder.preexistingPlan;
        }
        return dineMobileOrder.copy(bool, str, nextAvailableTime, bool2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getAvailable() {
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
    public final DineMobileOrder copy(@Nullable Boolean available, @Nullable String windowId, @Nullable NextAvailableTime nextAvailableTime, @Nullable Boolean preexistingPlan) {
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
        return Intrinsics.areEqual(this.available, dineMobileOrder.available) && Intrinsics.areEqual(this.windowId, dineMobileOrder.windowId) && Intrinsics.areEqual(this.nextAvailableTime, dineMobileOrder.nextAvailableTime) && Intrinsics.areEqual(this.preexistingPlan, dineMobileOrder.preexistingPlan);
    }

    @Nullable
    public final Boolean getAvailable() {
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
        Boolean bool = this.available;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.windowId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        NextAvailableTime nextAvailableTime = this.nextAvailableTime;
        int iHashCode3 = (iHashCode2 + (nextAvailableTime == null ? 0 : nextAvailableTime.hashCode())) * 31;
        Boolean bool2 = this.preexistingPlan;
        return iHashCode3 + (bool2 != null ? bool2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DineMobileOrder(available=" + this.available + ", windowId=" + this.windowId + ", nextAvailableTime=" + this.nextAvailableTime + ", preexistingPlan=" + this.preexistingPlan + ")";
    }
}
