package com.disney.wdpro.ma.orion.domain.repositories.tipboard.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003J5\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionDiningMobileOrder;", "", "available", "", "preExistingPlan", "windowId", "", "nextAvailableTime", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionDiningNextAvailableTime;", "<init>", "(ZZLjava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionDiningNextAvailableTime;)V", "getAvailable", "()Z", "getPreExistingPlan", "getWindowId", "()Ljava/lang/String;", "getNextAvailableTime", "()Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionDiningNextAvailableTime;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionDiningMobileOrder {
    private final boolean available;

    @Nullable
    private final OrionDiningNextAvailableTime nextAvailableTime;
    private final boolean preExistingPlan;

    @Nullable
    private final String windowId;

    public OrionDiningMobileOrder(boolean z, boolean z2, @Nullable String str, @Nullable OrionDiningNextAvailableTime orionDiningNextAvailableTime) {
        this.available = z;
        this.preExistingPlan = z2;
        this.windowId = str;
        this.nextAvailableTime = orionDiningNextAvailableTime;
    }

    public static /* synthetic */ OrionDiningMobileOrder copy$default(OrionDiningMobileOrder orionDiningMobileOrder, boolean z, boolean z2, String str, OrionDiningNextAvailableTime orionDiningNextAvailableTime, int i, Object obj) {
        if ((i & 1) != 0) {
            z = orionDiningMobileOrder.available;
        }
        if ((i & 2) != 0) {
            z2 = orionDiningMobileOrder.preExistingPlan;
        }
        if ((i & 4) != 0) {
            str = orionDiningMobileOrder.windowId;
        }
        if ((i & 8) != 0) {
            orionDiningNextAvailableTime = orionDiningMobileOrder.nextAvailableTime;
        }
        return orionDiningMobileOrder.copy(z, z2, str, orionDiningNextAvailableTime);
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
    public final String getWindowId() {
        return this.windowId;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final OrionDiningNextAvailableTime getNextAvailableTime() {
        return this.nextAvailableTime;
    }

    @NotNull
    public final OrionDiningMobileOrder copy(boolean available, boolean preExistingPlan, @Nullable String windowId, @Nullable OrionDiningNextAvailableTime nextAvailableTime) {
        return new OrionDiningMobileOrder(available, preExistingPlan, windowId, nextAvailableTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionDiningMobileOrder)) {
            return false;
        }
        OrionDiningMobileOrder orionDiningMobileOrder = (OrionDiningMobileOrder) other;
        return this.available == orionDiningMobileOrder.available && this.preExistingPlan == orionDiningMobileOrder.preExistingPlan && Intrinsics.areEqual(this.windowId, orionDiningMobileOrder.windowId) && Intrinsics.areEqual(this.nextAvailableTime, orionDiningMobileOrder.nextAvailableTime);
    }

    public final boolean getAvailable() {
        return this.available;
    }

    @Nullable
    public final OrionDiningNextAvailableTime getNextAvailableTime() {
        return this.nextAvailableTime;
    }

    public final boolean getPreExistingPlan() {
        return this.preExistingPlan;
    }

    @Nullable
    public final String getWindowId() {
        return this.windowId;
    }

    public int hashCode() {
        int iHashCode = ((Boolean.hashCode(this.available) * 31) + Boolean.hashCode(this.preExistingPlan)) * 31;
        String str = this.windowId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        OrionDiningNextAvailableTime orionDiningNextAvailableTime = this.nextAvailableTime;
        return iHashCode2 + (orionDiningNextAvailableTime != null ? orionDiningNextAvailableTime.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OrionDiningMobileOrder(available=" + this.available + ", preExistingPlan=" + this.preExistingPlan + ", windowId=" + this.windowId + ", nextAvailableTime=" + this.nextAvailableTime + ")";
    }
}
