package com.disney.wdpro.dinecheckin.walkup.list.model;

import com.disney.wdpro.dinecheckin.services.checkin.model.WalkUpSettings;
import com.disney.wdpro.facility.model.WaitTimeStatus;
import com.google.common.base.p;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ro.x;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J<\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010 \u001a\u00020\f2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010$\u001a\u0004\b%\u0010\u0012R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010&\u001a\u0004\b'\u0010\u0014R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010(\u001a\u0004\b)\u0010\u0016R\u0013\u0010,\u001a\u0004\u0018\u00010\u001c8F¢\u0006\u0006\u001a\u0004\b*\u0010+¨\u0006-"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/list/model/WalkUpLocation;", "", "Lro/x;", "finderItem", "", "distanceInMeters", "Lcom/disney/wdpro/facility/model/WaitTimeStatus;", "waitTimeStatus", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/WalkUpSettings;", "effectiveWalkUpSettings", "<init>", "(Lro/x;FLcom/disney/wdpro/facility/model/WaitTimeStatus;Lcom/disney/wdpro/dinecheckin/services/checkin/model/WalkUpSettings;)V", "", "isAvailable", "()Z", "component1", "()Lro/x;", "component2", "()F", "component3", "()Lcom/disney/wdpro/facility/model/WaitTimeStatus;", "component4", "()Lcom/disney/wdpro/dinecheckin/services/checkin/model/WalkUpSettings;", "copy", "(Lro/x;FLcom/disney/wdpro/facility/model/WaitTimeStatus;Lcom/disney/wdpro/dinecheckin/services/checkin/model/WalkUpSettings;)Lcom/disney/wdpro/dinecheckin/walkup/list/model/WalkUpLocation;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lro/x;", "getFinderItem", "F", "getDistanceInMeters", "Lcom/disney/wdpro/facility/model/WaitTimeStatus;", "getWaitTimeStatus", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/WalkUpSettings;", "getEffectiveWalkUpSettings", "getWaitTimeInMinutes", "()Ljava/lang/Integer;", "waitTimeInMinutes", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class WalkUpLocation {
    public static final int $stable = 8;
    private final float distanceInMeters;

    @Nullable
    private final WalkUpSettings effectiveWalkUpSettings;

    @NotNull
    private final x finderItem;

    @Nullable
    private final WaitTimeStatus waitTimeStatus;

    public WalkUpLocation(@NotNull x xVar, float f, @Nullable WaitTimeStatus waitTimeStatus, @Nullable WalkUpSettings walkUpSettings) {
        Intrinsics.checkNotNullParameter(xVar, "finderItem");
        this.finderItem = xVar;
        this.distanceInMeters = f;
        this.waitTimeStatus = waitTimeStatus;
        this.effectiveWalkUpSettings = walkUpSettings;
    }

    public static /* synthetic */ WalkUpLocation copy$default(WalkUpLocation walkUpLocation, x xVar, float f, WaitTimeStatus waitTimeStatus, WalkUpSettings walkUpSettings, int i, Object obj) {
        if ((i & 1) != 0) {
            xVar = walkUpLocation.finderItem;
        }
        if ((i & 2) != 0) {
            f = walkUpLocation.distanceInMeters;
        }
        if ((i & 4) != 0) {
            waitTimeStatus = walkUpLocation.waitTimeStatus;
        }
        if ((i & 8) != 0) {
            walkUpSettings = walkUpLocation.effectiveWalkUpSettings;
        }
        return walkUpLocation.copy(xVar, f, waitTimeStatus, walkUpSettings);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final x getFinderItem() {
        return this.finderItem;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getDistanceInMeters() {
        return this.distanceInMeters;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final WaitTimeStatus getWaitTimeStatus() {
        return this.waitTimeStatus;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final WalkUpSettings getEffectiveWalkUpSettings() {
        return this.effectiveWalkUpSettings;
    }

    @NotNull
    public final WalkUpLocation copy(@NotNull x finderItem, float distanceInMeters, @Nullable WaitTimeStatus waitTimeStatus, @Nullable WalkUpSettings effectiveWalkUpSettings) {
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        return new WalkUpLocation(finderItem, distanceInMeters, waitTimeStatus, effectiveWalkUpSettings);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WalkUpLocation)) {
            return false;
        }
        WalkUpLocation walkUpLocation = (WalkUpLocation) other;
        return Intrinsics.areEqual(this.finderItem, walkUpLocation.finderItem) && Float.compare(this.distanceInMeters, walkUpLocation.distanceInMeters) == 0 && Intrinsics.areEqual(this.waitTimeStatus, walkUpLocation.waitTimeStatus) && Intrinsics.areEqual(this.effectiveWalkUpSettings, walkUpLocation.effectiveWalkUpSettings);
    }

    public final float getDistanceInMeters() {
        return this.distanceInMeters;
    }

    @Nullable
    public final WalkUpSettings getEffectiveWalkUpSettings() {
        return this.effectiveWalkUpSettings;
    }

    @NotNull
    public final x getFinderItem() {
        return this.finderItem;
    }

    @Nullable
    public final Integer getWaitTimeInMinutes() {
        p waitMinutes;
        WaitTimeStatus waitTimeStatus = this.waitTimeStatus;
        if (waitTimeStatus == null || (waitMinutes = waitTimeStatus.getWaitMinutes()) == null) {
            return null;
        }
        return (Integer) waitMinutes.c();
    }

    @Nullable
    public final WaitTimeStatus getWaitTimeStatus() {
        return this.waitTimeStatus;
    }

    public int hashCode() {
        int iHashCode = ((this.finderItem.hashCode() * 31) + Float.hashCode(this.distanceInMeters)) * 31;
        WaitTimeStatus waitTimeStatus = this.waitTimeStatus;
        int iHashCode2 = (iHashCode + (waitTimeStatus == null ? 0 : waitTimeStatus.hashCode())) * 31;
        WalkUpSettings walkUpSettings = this.effectiveWalkUpSettings;
        return iHashCode2 + (walkUpSettings != null ? walkUpSettings.hashCode() : 0);
    }

    public final boolean isAvailable() {
        WaitTimeStatus waitTimeStatus = this.waitTimeStatus;
        return waitTimeStatus != null && waitTimeStatus.getWaitMinutes().d();
    }

    @NotNull
    public String toString() {
        return "WalkUpLocation(finderItem=" + this.finderItem + ", distanceInMeters=" + this.distanceInMeters + ", waitTimeStatus=" + this.waitTimeStatus + ", effectiveWalkUpSettings=" + this.effectiveWalkUpSettings + ")";
    }

    public /* synthetic */ WalkUpLocation(x xVar, float f, WaitTimeStatus waitTimeStatus, WalkUpSettings walkUpSettings, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(xVar, f, waitTimeStatus, (i & 8) != 0 ? null : walkUpSettings);
    }
}
