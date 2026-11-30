package com.disney.wdpro.ma.orion.services.ea.models.response;

import java.time.LocalTime;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\rJ2\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningShowTimeInfo;", "", "showStartTime", "Ljava/time/LocalTime;", "showEndTime", "showTimeDurationSeconds", "", "<init>", "(Ljava/time/LocalTime;Ljava/time/LocalTime;Ljava/lang/Integer;)V", "getShowStartTime", "()Ljava/time/LocalTime;", "getShowEndTime", "getShowTimeDurationSeconds", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "copy", "(Ljava/time/LocalTime;Ljava/time/LocalTime;Ljava/lang/Integer;)Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningShowTimeInfo;", "equals", "", "other", "hashCode", "toString", "", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningShowTimeInfo {

    @Nullable
    private final LocalTime showEndTime;

    @Nullable
    private final LocalTime showStartTime;

    @Nullable
    private final Integer showTimeDurationSeconds;

    public PlanningShowTimeInfo(@Nullable LocalTime localTime, @Nullable LocalTime localTime2, @Nullable Integer num) {
        this.showStartTime = localTime;
        this.showEndTime = localTime2;
        this.showTimeDurationSeconds = num;
    }

    public static /* synthetic */ PlanningShowTimeInfo copy$default(PlanningShowTimeInfo planningShowTimeInfo, LocalTime localTime, LocalTime localTime2, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            localTime = planningShowTimeInfo.showStartTime;
        }
        if ((i & 2) != 0) {
            localTime2 = planningShowTimeInfo.showEndTime;
        }
        if ((i & 4) != 0) {
            num = planningShowTimeInfo.showTimeDurationSeconds;
        }
        return planningShowTimeInfo.copy(localTime, localTime2, num);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LocalTime getShowStartTime() {
        return this.showStartTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LocalTime getShowEndTime() {
        return this.showEndTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getShowTimeDurationSeconds() {
        return this.showTimeDurationSeconds;
    }

    @NotNull
    public final PlanningShowTimeInfo copy(@Nullable LocalTime showStartTime, @Nullable LocalTime showEndTime, @Nullable Integer showTimeDurationSeconds) {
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
        return Intrinsics.areEqual(this.showStartTime, planningShowTimeInfo.showStartTime) && Intrinsics.areEqual(this.showEndTime, planningShowTimeInfo.showEndTime) && Intrinsics.areEqual(this.showTimeDurationSeconds, planningShowTimeInfo.showTimeDurationSeconds);
    }

    @Nullable
    public final LocalTime getShowEndTime() {
        return this.showEndTime;
    }

    @Nullable
    public final LocalTime getShowStartTime() {
        return this.showStartTime;
    }

    @Nullable
    public final Integer getShowTimeDurationSeconds() {
        return this.showTimeDurationSeconds;
    }

    public int hashCode() {
        LocalTime localTime = this.showStartTime;
        int iHashCode = (localTime == null ? 0 : localTime.hashCode()) * 31;
        LocalTime localTime2 = this.showEndTime;
        int iHashCode2 = (iHashCode + (localTime2 == null ? 0 : localTime2.hashCode())) * 31;
        Integer num = this.showTimeDurationSeconds;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PlanningShowTimeInfo(showStartTime=" + this.showStartTime + ", showEndTime=" + this.showEndTime + ", showTimeDurationSeconds=" + this.showTimeDurationSeconds + ")";
    }
}
