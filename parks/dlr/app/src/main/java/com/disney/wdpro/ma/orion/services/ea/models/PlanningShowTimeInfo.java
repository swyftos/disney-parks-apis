package com.disney.wdpro.ma.orion.services.ea.models;

import java.time.LocalTime;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningShowTimeInfo;", "", "showStartTime", "Ljava/time/LocalTime;", "showEndTime", "showTimeDurationSeconds", "", "<init>", "(Ljava/time/LocalTime;Ljava/time/LocalTime;I)V", "getShowStartTime", "()Ljava/time/LocalTime;", "getShowEndTime", "getShowTimeDurationSeconds", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningShowTimeInfo {

    @NotNull
    private final LocalTime showEndTime;

    @NotNull
    private final LocalTime showStartTime;
    private final int showTimeDurationSeconds;

    public PlanningShowTimeInfo(@NotNull LocalTime localTime, @NotNull LocalTime localTime2, int i) {
        Intrinsics.checkNotNullParameter(localTime, "showStartTime");
        Intrinsics.checkNotNullParameter(localTime2, "showEndTime");
        this.showStartTime = localTime;
        this.showEndTime = localTime2;
        this.showTimeDurationSeconds = i;
    }

    public static /* synthetic */ PlanningShowTimeInfo copy$default(PlanningShowTimeInfo planningShowTimeInfo, LocalTime localTime, LocalTime localTime2, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            localTime = planningShowTimeInfo.showStartTime;
        }
        if ((i2 & 2) != 0) {
            localTime2 = planningShowTimeInfo.showEndTime;
        }
        if ((i2 & 4) != 0) {
            i = planningShowTimeInfo.showTimeDurationSeconds;
        }
        return planningShowTimeInfo.copy(localTime, localTime2, i);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LocalTime getShowStartTime() {
        return this.showStartTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LocalTime getShowEndTime() {
        return this.showEndTime;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getShowTimeDurationSeconds() {
        return this.showTimeDurationSeconds;
    }

    @NotNull
    public final PlanningShowTimeInfo copy(@NotNull LocalTime showStartTime, @NotNull LocalTime showEndTime, int showTimeDurationSeconds) {
        Intrinsics.checkNotNullParameter(showStartTime, "showStartTime");
        Intrinsics.checkNotNullParameter(showEndTime, "showEndTime");
        return new PlanningShowTimeInfo(showStartTime, showEndTime, showTimeDurationSeconds);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlanningShowTimeInfo)) {
            return false;
        }
        PlanningShowTimeInfo planningShowTimeInfo = (PlanningShowTimeInfo) other;
        return Intrinsics.areEqual(this.showStartTime, planningShowTimeInfo.showStartTime) && Intrinsics.areEqual(this.showEndTime, planningShowTimeInfo.showEndTime) && this.showTimeDurationSeconds == planningShowTimeInfo.showTimeDurationSeconds;
    }

    @NotNull
    public final LocalTime getShowEndTime() {
        return this.showEndTime;
    }

    @NotNull
    public final LocalTime getShowStartTime() {
        return this.showStartTime;
    }

    public final int getShowTimeDurationSeconds() {
        return this.showTimeDurationSeconds;
    }

    public int hashCode() {
        return (((this.showStartTime.hashCode() * 31) + this.showEndTime.hashCode()) * 31) + Integer.hashCode(this.showTimeDurationSeconds);
    }

    @NotNull
    public String toString() {
        return "PlanningShowTimeInfo(showStartTime=" + this.showStartTime + ", showEndTime=" + this.showEndTime + ", showTimeDurationSeconds=" + this.showTimeDurationSeconds + ")";
    }
}
